# BancoAPI - Sistema Bancário (Spring Boot)

Projeto pronto para abrir no IntelliJ IDEA e executar sem configurar banco externo.
Usamos H2 (in-memory) por padrão para rodar "out-of-the-box". Se quiser usar MySQL,
edite `src/main/resources/application.properties`.

Como usar:
1. Extraia o ZIP.
2. No IntelliJ: *Open* -> selecione a pasta `BancoAPI` (contendo pom.xml).
3. Aguarde o Maven baixar dependências.
4. Rode a classe `br.com.banco.BancoApplication` c
5. API base: http://localhost:8080/api/contas

Rotas (exemplos):
- POST /api/contas                 -> criar conta (JSON { "titular": "...", "numeroConta": "..." })
- GET  /api/contas                 -> listar contas
- PUT  /api/contas/{id}            -> atualizar titular/numero
- DELETE /api/contas/{id}          -> excluir conta
- PUT  /api/contas/{id}/depositar/{valor}
- PUT  /api/contas/{id}/sacar/{valor}
- PUT  /api/contas/transferir/{idOrigem}/{idDestino}/{valor}

O projeto inclui um handler global para exceções e um `data.sql` com dados iniciais.
