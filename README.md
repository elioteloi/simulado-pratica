# API de reservas de salas

API REST para cadastro de salas e gerenciamento de reservas, protegida com HTTP Basic.

## Executar

1. Inicie o PostgreSQL: `docker compose up -d`.
2. Execute a aplicação com Maven: `mvn spring-boot:run`.

O banco é criado automaticamente por duas migrations Flyway. A aplicação usa `ddl-auto=validate`, portanto o Hibernate não altera o schema.

Credenciais: `avaliador` / `senai123`. A rota pública é `GET /status`; todas as demais requerem Basic Auth.

Principais rotas: `POST/GET /salas`, `GET /salas/{id}`, `POST/GET /reservas`, `GET/PUT /reservas/{id}` e `PATCH /reservas/{id}/cancelamento`.
# simulado-pratica
# simulado-pratica
# simulado-pratica
