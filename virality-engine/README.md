# Virality Engine

A Spring Boot backend project that simulates a social media virality engine.

## Features

- User management
- Post creation
- Like system
- Viral score calculation
- Trending posts API
- PostgreSQL database integration
- REST APIs
- Swagger API documentation

## Tech Stack

- Java
- Spring Boot
- PostgreSQL
- Hibernate / JPA
- Maven

## API Endpoints

### Users
- POST /users
- GET /users

### Posts
- POST /posts/user/{userId}
- GET /posts
- GET /posts/{id}
- PATCH /posts/{id}/like
- DELETE /posts/{id}
- GET /posts/trending

## Viral Score Formula

viralScore = likes * 0.5