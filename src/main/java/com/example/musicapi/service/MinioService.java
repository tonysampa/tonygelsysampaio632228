package com.example.musicapi.service;

import io.minio.*;
import io.minio.errors.*;
import io.minio.http.Method;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MinioService {
    private final MinioClient minioClient;

    @Value("${app.minio.bucket}")
    private String bucket;

    @Value("${app.minio.presign-expiration-minutes}")
    private int presignExpirationMinutes;

    public MinioService(MinioClient minioClient) {
        this.minioClient = minioClient;
    }

    @PostConstruct
    public void ensureBucket() throws Exception {
        boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucket).build());
        if (!exists) {
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucket).build());
        }
    }

    public List<String> uploadFiles(Long albumId, MultipartFile[] files) throws Exception {
        List<String> keys = new ArrayList<>();
        for (MultipartFile file : files) {
            String objectKey = "albums/" + albumId + "/" + UUID.randomUUID() + "-" + sanitizeFilename(file.getOriginalFilename());
            try (InputStream inputStream = file.getInputStream()) {
                minioClient.putObject(PutObjectArgs.builder()
                    .bucket(bucket)
                    .object(objectKey)
                    .stream(inputStream, file.getSize(), -1)
                    .contentType(file.getContentType())
                    .build());
            }
            keys.add(objectKey);
        }
        return keys;
    }

    public String presignGetUrl(String objectKey) throws Exception {
        return minioClient.getPresignedObjectUrl(
            GetPresignedObjectUrlArgs.builder()
                .bucket(bucket)
                .object(objectKey)
                .method(Method.GET)
                .expiry((int) Duration.ofMinutes(presignExpirationMinutes).getSeconds())
                .build());
    }

    private String sanitizeFilename(String name) {
        if (name == null) {
            return "file";
        }
        return name.replaceAll("[^A-Za-z0-9._-]", "_");
    }
}
