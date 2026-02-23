# PostApp

A REST API for creating posts and comments. Built with Java and Spring Boot.

## What it does

Create posts, update them, delete them.
Add comments to posts, delete them too.
Everything saves to a MySQL database.

## Tech

- Java, Spring Boot
- Spring Data JPA
- MySQL
- Tested with Postman

## Run it locally

Need Java and MySQL installed.
```
git clone https://github.com/sumitroy38/postapp.git
```

Create a MySQL database called postapp, set these environment variables:
```
DB_USER=your_username
DB_PASSWORD=your_password
```

Then run:
```
./mvnw spring-boot:run
```
Runs on localhost:8080

## Endpoints

POST   /posts                        → create a post
GET    /posts                        → get all posts
GET    /posts/{id}                   → get one post
PUT    /posts/{id}                   → update a post
DELETE /posts/{id}                   → delete a post

POST   /posts/{postId}/comments      → add a comment
GET    /posts/{postId}/comments      → get all comments
DELETE /posts/{postId}/comments/{id} → delete a comment