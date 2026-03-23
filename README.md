# API REST com Spring Boot

Criamos uma API REST simples em Java usando Spring Boot, a API tem 4 endpoints que representam as operações básicas de um sistema de contatos.

## O que foi feito:
O projeto foi criado direto no VSCode com a extensão Spring Initializr, com as dependências Spring Web (pra fazer a API funcionar) e Spring DevTools (pra facilitar o desenvolvimento).

Foi criada uma classe ContatosController.java com a anotação @RestController, que diz pro Spring que essa classe vai receber requisições HTTP, e dentro dela, 4 métodos foram criados, cada um com sua anotação:
  - @GetMapping → buscar dados
  - @PostMapping → criar dados
  - @PutMapping → atualizar dados
  - @DeleteMapping → deletar dados

Cada método retorna só uma mensagem de sucesso, como a atividade pediu.

O projeto foi rodado com ./mvnw spring-boot:run e ficou disponível em http://localhost:8080. As 4 requisições foram testadas no Postman, todas retornando 200 OK.

## Instruções para a atividade:

1. Instale o Spring Boot Tools (https://spring.io/tools) e crie no novo projeto Spring de
uma API REST que contenha as dependências Spring Web e Spring Boot DevTools. Na classe
principal do projeto, crie quatro métodos (serviços) para representar os endpoints
principais de uma API de Contatos (POST/GET/PUT/DELETE). Neste primeiro momento,
os serviços criados devem retornar apenas uma mensagem de sucesso ao serem
chamados corretamente.

2. No Postman, crie uma nova coleção chamada “contato” e crie quatro requisições para
validar cada uma das chamadas das APIs criadas no Spring Boot.

3. O código-fonte do projeto em Spring Boot deve ser armazenado em um repositório
no GitHub. Envie o link do repositório do GitHub pela atividade no Teams.

### Configurações do projeto no VSCODE:

Spring Initializr (VSCode → Ctrl+Shift+P → Spring Initializr: Create a Maven Project)

- Project: Maven
- Language: Java
- Spring Boot: versão estável
- Group: com.atividade03
- Artifact: contatos
- Packaging: Jar
- Java: 21
- Dependencies: Spring Web + Spring Boot DevTools

Para rodar:
./mvnw spring-boot:run

URL da API local:
http://localhost:8080
