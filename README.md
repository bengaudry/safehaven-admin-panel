# Safehaven Admin Panel

AUTHOR : Ben GAUDRY

## Overview

Safehaven admin panel is an interface / api to handle insurance products and their related covers.

## Prerequisites

- **Java 17** or higher
- **Maven**
- **Node.js**
- **pnpm**


## Installation

Only the frontend needs installation, that can be done with : 
```bash
cd frontend
pnpm install
```


## Run the application

First start the backend with :
```bash
cd backend
mvn spring-boot:run
```

It will be accessible at `http://localhost:8080`.


Then in another terminal, if you want to access the web interface, start the frontend with :
```bash
cd frontend
pnpm dev
```

It will be accessible at `http://localhost:5173`.


## Testing

To run tests for the backend, run the following commands : 

```bash
cd backend
mvn test
```


## Technologies
### Backend

- Java 17
- Maven
- Spring Boot
- H2 database

### Frontend

- React
- React Router v7
- TailwindCSS
- Axios
- Zod
- ShadcnUI



## Backend routes

- [GET] `/products` : Returns the list of all insurance products with their status (active/inactive).
- [POST] `/products` : Create a new insurance product
```json
{
    "name": "string | required | non-empty",
    "description": "string | optional",
    "type": "LIFE | HOME | TRAVEL | AUTO",
    "basePremium": "number > 0"
}
```

- [GET] `/products/{id}` : Returns the details of a specific insurance product
- [PATCH] `/products/{id}` : Edit the details of a specific insurance product.
```json
{
    "name": "string | non-empty | optional",
    "description": "string | optional",
    "type": "LIFE | HOME | TRAVEL | AUTO | optional",
    "basePremium": "number > 0 | optional"
}
```
- [DELETE] `/products/{id}` : Delete a specific insurance product

- [GET] `/products/{id}/covers` : Returns the covers of a specific insurance product
- [POST] `/products/{id}/covers` : Creates a new cover for a specific insurance product
```json
{
    "name": "string | required | non-empty",
    "description": "string | optional", 
    "coverType": "string | required | non-empty",
    "coverageLimit": "number > 0"
}
```

- [GET] `/covers/{id}` : Returns the details of a specific cover
- [PATCH] `/covers/{id}` : Edit the details of a specific cover
```json
{
    "name": "string | non-empty | optional",
    "description": "string | optional",
    "coverType": "string | non-empty | optional",
    "coverageLimit": "number > 0 | optional"
}
```
- [DELETE] `/covers/{id}` : Deletes a specific cover
