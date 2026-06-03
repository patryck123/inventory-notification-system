# 📊 Inventory Notification System

Sistema de controle de estoque com alertas automáticos de baixo estoque via mensageria assíncrona.

## 📋 Sobre o Projeto

Backend para gerenciar o estoque de produtos de forma inteligente. Quando um produto atinge o nível mínimo de estoque, uma mensagem é enviada automaticamente via **RabbitMQ** para alertar o responsável. O sistema usa **Redis** como cache para otimizar as consultas mais frequentes.

## ✨ Funcionalidades

- ✅ Cadastrar produtos com estoque mínimo
- ✅ Entrada e saída de estoque
- ✅ Alerta automático quando estoque fica abaixo do mínimo (RabbitMQ)
- ✅ Cache de consultas com Redis (TTL configurável)
- ✅ Histórico de movimentações
- ✅ Relatório de produtos com estoque baixo
- ✅ Listagem de produtos com paginação

## 🔗 Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/inventory` | Listar produtos |
| GET | `/api/inventory/{id}` | Buscar produto |
| POST | `/api/inventory` | Cadastrar produto |
| PUT | `/api/inventory/{id}` | Atualizar produto |
| POST | `/api/inventory/{id}/add` | Adicionar ao estoque |
| POST | `/api/inventory/{id}/remove` | Retirar do estoque |
| GET | `/api/inventory/low-stock` | Produtos com estoque baixo |

## 🛠️ Tecnologias

- Java 17
- Spring Boot 3.2
- Spring AMQP (RabbitMQ)
- Spring Data Redis
- MySQL
- Docker & Docker Compose
- Lombok

## ▶️ Como Executar

```bash
# Sobe MySQL, RabbitMQ e Redis
docker-compose up -d
./mvnw spring-boot:run
```

Painel RabbitMQ: `http://localhost:15672` (guest/guest)
