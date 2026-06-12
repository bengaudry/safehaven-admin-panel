# Safehaven Admin Panel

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

- [GET] `/products/{id}` : Returns the details of a specific insurance product
- [PATCH] `/products/{id}` : Edit the details of a specific insurance product
- [DELETE] `/products/{id}` : Delete a specific insurance product

- [GET] `/products/{id}/covers` : Returns the covers of a specific insurance product
- [POST] `/products/{id}/covers` : Creates a new cover for a specific insurance product

- [GET] `/covers/{id}` : Returns the details of a specific cover
- [PATCH] `/covers/{id}` : Edit the details of a specific cover
- [DELETE] `/covers/{id}` : Deletes a specific cover
