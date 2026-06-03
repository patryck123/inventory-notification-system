# Inventory Notification System

Sistema de controle de estoque com **alertas automáticos por mensageria (RabbitMQ)** e **cache com Redis**.

## Tecnologias

- Java 17
- Spring Boot 3.2
- Spring Data JPA / Hibernate
- Spring AMQP (RabbitMQ)
- Spring Data Redis (cache)
- MySQL 8
- Maven
- Docker / Docker Compose
- Swagger / OpenAPI 3

## Funcionalidades

- CRUD de produtos com controle de estoque
- Atualização de estoque via operações ADD e REMOVE
- Alerta automático via RabbitMQ quando estoque cai abaixo do mínimo
- Cache com Redis para consultas frequentes de produtos
- Validação de dados com Bean Validation
- Tratamento centralizado de exceções

## Como Executar

### Com Docker (inicia todos os serviços automaticamente)

```bash
docker-compose up --build
```

Serviços disponíveis:
- **API:** http://localhost:8083/swagger-ui.html
- **RabbitMQ Dashboard:** http://localhost:15672 (guest/guest)
- **MySQL:** localhost:3307

## Fluxo de Notificação

1. Produto é cadastrado com `minimumStock = 10`
2. Operação `REMOVE` reduz o estoque
3. Se `quantity <= minimumStock`, o sistema publica mensagem no RabbitMQ
4. O consumer recebe e processa o alerta (log, e-mail, SMS, etc.)

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/api/inventory/products` | Cadastrar produto |
| GET | `/api/inventory/products` | Listar todos |
| GET | `/api/inventory/products/{id}` | Buscar por ID |
| GET | `/api/inventory/products/low-stock` | Produtos com estoque baixo |
| PATCH | `/api/inventory/products/{id}/stock` | Atualizar estoque |

## Estrutura

```
src/main/java/com/patryck/inventory/
├── controller/   # InventoryController
├── service/      # InventoryService
├── repository/   # ProductRepository
├── entity/       # Product
├── dto/          # ProductRequestDTO, StockUpdateDTO
├── messaging/    # RabbitMQConfig, Producer, Consumer, Message
└── exception/    # ProductNotFoundException, GlobalExceptionHandler
```

## Autor

**Patryck Martins Langsdorff** — Desenvolvedor Java Back End Junior

[![LinkedIn](https://img.shields.io/badge/LinkedIn-patryck--martins--langsdorff-blue)](https://www.linkedin.com/in/patryck-martins-langsdorff)
