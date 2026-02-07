# Blogging Platform REST API

A simple RESTful API for a personal blogging platform. This project implements basic CRUD operations and search functionality. It is designed as a backend portfolio project using Spring Boot, JDBC, and PostgreSQL, fully containerized with Docker.

This project is based on the requirements defined in the **roadmap.sh** project:
https://roadmap.sh/projects/blogging-platform-api
---

## Tech Stack

* Java 21
* Spring Boot (Spring Web)
* JDBC (JdbcTemplate, no ORM)
* PostgreSQL
* Docker & Docker Compose

---

## Features

* Create a blog post
* Update a blog post
* Delete a blog post
* Get a single blog post by ID
* Get all blog posts
* Search blog posts by a term (wildcard search on title, content, or category)
* Global exception handling
* Database initialization via SQL script

---

## API Endpoints

### Create Blog Post

`POST /posts`

```json
{
  "title": "My First Blog Post",
  "content": "This is the content of my first blog post.",
  "category": "Technology",
  "tags": ["Tech", "Programming"]
}
```

Response:

* `201 Created`

---

### Update Blog Post

`PUT /posts/{id}`

```json
{
  "title": "My Updated Blog Post",
  "content": "Updated content",
  "category": "Technology",
  "tags": ["Tech"]
}
```

Response:

* `200 OK`
* `404 Not Found` if the post does not exist

---

### Delete Blog Post

`DELETE /posts/{id}`

Response:

* `204 No Content`
* `404 Not Found`

---

### Get Blog Post by ID

`GET /posts/{id}`

Response:

* `200 OK`
* `404 Not Found`

---

### Get All Blog Posts

`GET /posts`

Optional search:

`GET /posts?term=tech`

Performs a wildcard, case-insensitive search on title, content, or category.

---

## Running the Application

This project is fully containerized using **Docker** and **Docker Compose**, so you do not need to install Java, Maven, or PostgreSQL locally.

### Prerequisites

* Docker
* Docker Compose

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/BryanR1910/BloggingPlatformAPI.git
   cd BloggingPlatformAPI
   ```

2. Build and start the application using Docker Compose:

   ```bash
   docker compose up --build
   ```

   This command will:

    * Build the Spring Boot application image using the provided **Dockerfile** (multi-stage build).
    * Start a PostgreSQL 15 container.
    * Automatically configure the application to connect to PostgreSQL using environment variables.

3. Once the containers are running:

    * The API will be available at: `http://localhost:8080`
    * PostgreSQL will be available at: `http://localhost:5432`

### Stopping the Application

To stop the containers:

```bash
docker compose down
```

To stop the containers and remove database data:

```bash
docker compose down -v
```

### Notes

* The database data is persisted using a Docker volume (`postgres_data`).
* On first startup, the database schema is automatically created using `schema.sql`.
* No additional configuration is required; running `docker compose up --build` is sufficient to run the entire application.