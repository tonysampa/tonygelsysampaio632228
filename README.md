# Music API

Projeto Spring Boot em MVC com artistas, albuns, autenticacao JWT, MinIO e requisitos senior.

## Requisitos
- Java 17
- Postgresql
- MinIO

## Configuracao
Edite `src/main/resources/application.yml` com suas credenciais:
- `spring.datasource.*`
- `app.jwt.secret`
- `app.cors.allowed-origins`
- `app.minio.*`
#### Criação do Container Minio
``` 
sudo docker run -d   
    -p 9000:9000   
    -p 9001:9001   
    --name minio-server   
    -e "MINIO_ROOT_USER=minioadmin"   
    -e "MINIO_ROOT_PASSWORD=minioadmin" quay.io/minio/minio server /data --console-address ":9001" 
```

## Rodar
```bash
./mvnw spring-boot:run
```

## Swagger
- `http://localhost:8080/swagger-ui.html`

## Auth
- Usuario seed: `admin`
- Senha: `admin123`

## Endpoints
- `POST /api/v1/auth/login`
- `POST /api/v1/auth/refresh`
- `GET/POST/PUT /api/v1/artists`
- `GET/POST/PUT /api/v1/albums`
- `POST /api/v1/albums/{id}/covers`
- `GET /api/v1/albums/{id}/covers`
- `GET /api/v1/regionais`
- `POST /api/v1/regionais/sync`
- `GET /actuator/health/liveness`
- `GET /actuator/health/readiness`

## WebSocket
- Endpoint: `/ws`
- Topico: `/topic/albums`

