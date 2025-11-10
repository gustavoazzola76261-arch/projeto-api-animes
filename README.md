# 🚀 API REST - Catálogo de Animes

## 📝 Descrição do Projeto
Esta é uma **API REST** desenvolvida com **Spring Boot** para gerenciar um catálogo de animes.  
A aplicação realiza operações básicas de leitura de dados (GET) a partir de um arquivo **JSON** e exibe os resultados tanto em formato JSON quanto em uma página **HTML** visual com cards ilustrativos.

---

## 🛠 Tecnologias Utilizadas
- Java 21
- Spring Boot 4.0.0-RC1
- Spring Web
- Jackson (para manipulação de JSON)
- Maven (gerenciamento de dependências)

---

##  Estrutura do Projeto

```
projeto-api-animes/
├── pom.xml
├── README.md
├── src/
│   └── main/
│       ├── java/
│       │   └── br/com/fecaf/
│       │       ├── App.java
│       │       ├── model/
│       │       │   └── Anime.java
│       │       └── controller/
│       │           └── AnimeController.java
│       └── resources/
│           ├── data/
│           │   └── animes.json
│           └── static/
│               ├── index.html
│               ├── anime.html
│               └── imagens/
│                   └── ... (demais imagens dos animes)

```

---

##  Endpoints 
Listar todos os animes

GET /api/v1/animes
Retorna a lista completa de animes em formato JSON.

Listar anime por ID

GET /api/v1/animes/{id}
Retorna as informações de um anime específico com base no seu id.

---

##  Exemplo de Resposta JSON
{
```
"id": 1,
"titulo": "Naruto",
"genero": "Ação",
"episodios": 220,
"avaliacao": 8.7,
"anoLancamento": 2002,
"estudio": "Pierrot",
"status": "Finalizado",
"imagemUrl": "https://upload.wikimedia.org/wikipedia/en/9/94/NarutoCoverTankobon1.jpg"
}
```

---

## ▶️ Execução do Projeto

1. Clonar o repositório
   git clone https://github.com/seuusuario/projeto-api-animes.git

2. Entrar na pasta do projeto
   cd projeto-api-animes

3. Compilar e executar
   mvn spring-boot:run


O servidor será iniciado em:

http://localhost:8080


---

## Testes de API
Você pode testar os endpoints utilizando:

Postman

Insomnia

cURL


Exemplo com cURL:

curl http://localhost:8080/api/v1/animes

curl http://localhost:8080/api/v1/animes/1

---

## Página Visual

O arquivo index.html exibe todos os animes em formato de cards com imagens.
Para acessá-la, basta abrir no navegador:

http://localhost:8080/index.html

---

## 👨‍💻 Autor

Gustavo de Carvalho Azzola

Projeto desenvolvido como atividade acadêmica da disciplina de Programação Orientada a Objetos (POO) — Faculdade UniFECAF.

---