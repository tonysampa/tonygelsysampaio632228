package com.example.musicapi.controller;

import com.example.musicapi.dto.AlbumRequest;
import com.example.musicapi.dto.AlbumResponse;
import com.example.musicapi.dto.CoverResponse;
import com.example.musicapi.model.Album;
import com.example.musicapi.model.AlbumCoverImage;
import com.example.musicapi.model.ArtistType;
import com.example.musicapi.repository.AlbumCoverImageRepository;
import com.example.musicapi.service.AlbumService;
import com.example.musicapi.service.MinioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.MediaType;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/albums")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class AlbumController {
    private final AlbumService albumService;
    private final MinioService minioService;
    private final AlbumCoverImageRepository coverImageRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public AlbumController(AlbumService albumService,
                           MinioService minioService,
                           AlbumCoverImageRepository coverImageRepository,
                           SimpMessagingTemplate messagingTemplate) {
        this.albumService = albumService;
        this.minioService = minioService;
        this.coverImageRepository = coverImageRepository;
        this.messagingTemplate = messagingTemplate;
    }

    @GetMapping
    public Page<AlbumResponse> listAlbums(
        @RequestParam(value = "artistType", required = false) ArtistType artistType,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return albumService.list(artistType, pageable)
            .map(album -> new AlbumResponse(
                album.getId(),
                album.getTitle(),
                album.getArtist().getId(),
                album.getArtist().getName(),
                album.getArtist().getType(),
                album.getCreatedAt()));
    }

    @PostMapping
    public AlbumResponse create(@Valid @RequestBody AlbumRequest request) {
        Album album = albumService.create(request);
        System.out.println(request.toString());
        messagingTemplate.convertAndSend("/topic/albums", "Novo album: " + album.getTitle());
        return new AlbumResponse(
            album.getId(),
            album.getTitle(),
            album.getArtist().getId(),
            album.getArtist().getName(),
            album.getArtist().getType(),
            album.getCreatedAt());
    }

    @PutMapping("/{id}")
    public AlbumResponse update(@PathVariable Long id, @Valid @RequestBody AlbumRequest request) {
        Album album = albumService.update(id, request);
        return new AlbumResponse(
            album.getId(),
            album.getTitle(),
            album.getArtist().getId(),
            album.getArtist().getName(),
            album.getArtist().getType(),
            album.getCreatedAt());
    }

    @PostMapping(path = "/{id}/covers", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload album cover images")
    public List<CoverResponse> uploadCovers(
        @PathVariable Long id,
        @Parameter(description = "Cover image files", required = true,
            content = @Content(array = @ArraySchema(schema = @Schema(type = "string", format = "binary"))))
        @RequestPart("files") MultipartFile[] files) throws Exception {
        Album album = albumService.getById(id);
        List<String> objectKeys = minioService.uploadFiles(id, files);
        List<AlbumCoverImage> saved = new ArrayList<>();
        for (int i = 0; i < objectKeys.size(); i++) {
            MultipartFile file = files[i];
            AlbumCoverImage cover = new AlbumCoverImage();
            cover.setAlbum(album);
            cover.setObjectKey(objectKeys.get(i));
            cover.setOriginalFilename(file.getOriginalFilename());
            cover.setContentType(file.getContentType());
            cover.setSizeBytes(file.getSize());
            saved.add(cover);
        }
        coverImageRepository.saveAll(saved);
        List<CoverResponse> responses = new ArrayList<>();
        for (AlbumCoverImage cover : saved) {
            responses.add(new CoverResponse(cover.getId(), minioService.presignGetUrl(cover.getObjectKey()), cover.getOriginalFilename()));
        }
        return responses;
    }

    @GetMapping("/{id}/covers")
    public List<CoverResponse> listCovers(@PathVariable Long id) throws Exception {
        List<AlbumCoverImage> covers = coverImageRepository.findByAlbumId(id);
        List<CoverResponse> responses = new ArrayList<>();
        for (AlbumCoverImage cover : covers) {
            responses.add(new CoverResponse(cover.getId(), minioService.presignGetUrl(cover.getObjectKey()), cover.getOriginalFilename()));
        }
        return responses;
    }
}
