# Spring Boot Coreservices

This is the core services backend for the Subscription Management system.

## Setup Requirements

- **Java**: Version 25
- **Database**: PostgreSQL (pgAdmin4) running on localhost:5432 with database `subscription`
- **Port**: 8000 (configured in `src/main/resources/application.properties`)

## Features

- REST APIs for login and signup.
- JWT-based authentication token generation.
- CORS enabled for frontend requests originating from `http://localhost:5173`.
- Automatic table generation and seeding of default roles and menus.
