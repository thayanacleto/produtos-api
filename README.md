# Produtos API

REST API para gerenciamento de produtos, desenvolvida com Java e Spring Boot.

## Tecnologias
- Java 25
- Spring Boot 3.5.16
- Spring Data JPA
- PostgreSQL
- Maven

## Funcionalidades
- Cadastrar produto
- Listar produtos
- Atualizar produto
- Deletar produto

## Como rodar

### Pré-requisitos
- Java 17+
- PostgreSQL
- Maven

### Configuração
1. Crie um banco de dados chamado `produtos_db` no PostgreSQL
2. Configure as credenciais no `application.properties`
3. Execute:

```bash
./mvnw spring-boot:run
```

## Endpoints

| Método | URL | Descrição |
|--------|-----|-----------|
| GET | /produtos | Lista todos os produtos |
| POST | /produtos | Cadastra um produto |
| PUT | /produtos/{id} | Atualiza um produto |
| DELETE | /produtos/{id} | Remove um produto |

## Autora
Thaynara Anacleto — [GitHub](https://github.com/thayanacleto)
