# Academia API 🏋️

API REST de Sistema de Academia com matrícula de alunos, planos e controle de status.

## 🚀 Tecnologias
- Java 17 · Spring Boot 3.2 · Spring Data JPA · H2 · Maven

## 📦 Como executar
```bash
git clone https://github.com/Baldonnnnn/academia-api.git
cd academia-api && ./mvnw spring-boot:run
```
API em `http://localhost:8083` (3 planos e 3 alunos pré-cadastrados)

## 📋 Endpoints

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/academia/planos` | Listar planos |
| GET | `/api/academia/alunos` | Listar alunos |
| GET | `/api/academia/alunos?status=ATIVO` | Filtrar por status |
| GET | `/api/academia/alunos/{id}` | Buscar aluno |
| POST | `/api/academia/alunos/{planoId}` | Matricular aluno |
| PATCH | `/api/academia/alunos/{id}/renovar/{planoId}` | Renovar matrícula |
| PATCH | `/api/academia/alunos/{id}/status` | Atualizar status |

## 📝 Exemplo — Matricular Aluno
```json
POST /api/academia/alunos/1
{
  "nome": "Carlos Lima",
  "email": "carlos@email.com",
  "telefone": "(11) 95555-5555",
  "dataNascimento": "2000-01-15"
}
```

## 🔄 Status disponíveis
`ATIVO` · `INATIVO` · `SUSPENSO`

## 💡 Conceitos demonstrados
- Cálculo automático de idade com `Period`
- Vencimento automático baseado no plano
- Relacionamento `@ManyToOne` aluno → plano
- Renovação de matrícula trocando plano
