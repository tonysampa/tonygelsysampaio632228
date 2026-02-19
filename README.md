## GOVERNO DO ESTADO DE MATO GROSSO
## Secretaria de Estado de Planejamento e Gestão - SEPLAG

### Projeto do Seletivo 2026 - Seplag - backend

Candidato: 16572 - TONY GELSY SAMPAIO \
> [!NOTE]
> Não concluído totalmente, com possibilidade de evolução.

PROJETO PRÁTICO\
IMPLEMENTAÇÃO BACK END JAVA SÊNIOR \
Neste projeto o(a) candidato(a) deverá implementar uma API REST que disponibilize dados sobre artistas e álbuns, conforme os exemplos:
> - Serj Tankian - “Harakiri”, “Black Blooms”, “The Rough Dog”
> - Mike Shinoda - “The Rising Tied”, “Post Traumatic”, “Post Traumatic EP”, “Where’d You Go”
> - Michel Teló - “Bem Sertanejo”, “Bem Sertanejo - O Show (Ao Vivo)”, “Bem Sertanejo - (1ª Temporada) - EP”
> - Guns N’ Roses - “Use Your Illusion I”, “Use Your Illusion II”, “Greatest Hits”

### O candidato deverá propor a estrutura de dados de cada tabela de forma coerente e documentar decisões e arquitetura no README.md.
### Pré-requisitos:
>- [x] a) Leia todo o documento antes de iniciar.
>- [x] b) Java (Spring Boot ou Quarkus).
#### Requisitos Gerais:
>- [x] a) Segurança: bloquear acesso ao endpoint a partir de domínios fora do domínio do serviço.
>       app: \
        cors: \
        allowed-origins: "\*"
>- [ ] b) Autenticação JWT com expiração a cada 5 minutos e possibilidade de renovação.
>- [x] c) Implementar POST, PUT, GET.
>- [x] d) Paginação na consulta dos álbuns.
>- [x] e) Expor quais álbuns são/tem cantores e/ou bandas (consultas parametrizadas).
>- [x] f) Consultas por nome do artista com ordenação alfabética (asc/desc).
>- [x] g) Upload de uma ou mais imagens de capa do álbum.
>- [x] h) Armazenamento das imagens no MinIO (API S3).
>- [x] i) Recuperação por links pré-assinados com expiração de 30 minutos.
>- [x] j) Versionar endpoints.
>  - Um exemplo \
     @RestController \
     @RequestMapping("/api/v{n}/albums") \
     @CrossOrigin(origins = "\*", allowedHeaders = "\*") \
     public class AlbumController { \ 
>- [x] k) Flyway Migrations para criar e popular tabelas. 
>- [x] l) Documentar endpoints com OpenAPI/Swagger.
### Requisitos apenas para Sênior:
>- [x] a) Health Checks e Liveness/Readiness.
>- [x] b) Testes unitários.
>- [x] c) WebSocket para notificar o front a cada novo álbum cadastrado.
>- [x] d) Rate limit: até 10 requisições por minuto por usuário.
>- [x] e) Endpoint de regionais (https://integrador-argus-api.geia.vip/v1/regionais):
>- i) Importar a lista para tabela interna;
>- ii) Adicionar atributo “ativo” (regional (id integer, nome varchar(200), ativo boolean));
>- iii) Sincronizar com menor complexidade:
>    - 1) Novo no endpoint → inserir;
>    - 2) Ausente no endpoint → inativar;
>    - 3) Atributo alterado → inativar antigo e criar novo registro.

## Music API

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

