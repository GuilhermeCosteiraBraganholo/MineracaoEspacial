# Space Mining Microservices

Projeto baseado exatamente na arquitetura do slide enviado:

- Eureka Server
- Command Service
- Mining Service
- Validator Service
- RabbitMQ
- Banco H2 no Mining Service

## Estrutura

- `eureka-server` - service discovery
- `command-service` - recebe `POST /command` e envia para a fila
- `mining-service` - consome da fila, salva no banco e processa
- `validator-service` - valida comandos por `POST /validate`
- `docker-compose.yml` - sobe RabbitMQ

## Requisitos

- Java 17
- Maven 3.9+
- Docker

## Subir RabbitMQ

```bash
docker compose up -d
```

Painel do RabbitMQ:
- URL: http://localhost:15672
- user: `guest`
- pass: `guest`

## Rodar os serviços

Em terminais separados:

```bash
mvn -pl eureka-server spring-boot:run
mvn -pl validator-service spring-boot:run
mvn -pl mining-service spring-boot:run
mvn -pl command-service spring-boot:run
```

## Endpoints

### Command Service

```http
POST http://localhost:8081/command
Content-Type: application/json

{
  "command": "LEFT"
}
```

### Validator Service

```http
POST http://localhost:8083/validate
Content-Type: application/json

{
  "command": "LEFT"
}
```

### Mining Service

Listar comandos processados:

```http
GET http://localhost:8082/mining/commands
```

### Eureka Dashboard

```http
GET http://localhost:8761
```

## Observação

Mantive o projeto simples, direto e fiel ao desenho enviado, sem adicionar componentes extras fora da arquitetura combinada.
