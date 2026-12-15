# Producción de Bebidas API — Arquitectura Limpia

Tarea Semana 2 · Desarrollo de Software I (UISRAEL)

API REST en Spring Boot organizada con **Arquitectura Limpia** (Clean Architecture).

## Capas

```
com.uisrael.produccion
├── dominio            -> Entidades (POJO) y puertos (interfaces de repositorio). No depende de nada.
├── aplicacion         -> Casos de uso (IProductoUseCase / ProductoUseCaseImpl). Solo depende del dominio.
├── infraestructura    -> JPA: entidades *Jpa, JpaRepository, mapeadores MapStruct y adaptadores *RepositorioImpl.
├── presentacion       -> @RestController, DTOs Request/Response y mapeadores.
└── config             -> Declaración manual de beans (@Configuration).
```

Regla de dependencias: las capas externas dependen de las internas, nunca al revés.

## Tecnologías

Java 21 · Spring Boot 3 · Spring Data JPA · PostgreSQL · Lombok · MapStruct · Jakarta Validation

## Ejecución

1. Crear la base `produccion_bebidas` en PostgreSQL (puerto 5432).
2. Ajustar usuario/clave en `src/main/resources/application.properties`.
3. `mvn spring-boot:run` → http://localhost:8080/api/productos

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| GET | /api/productos | Listar |
| GET | /api/productos/{id} | Obtener por id |
| POST | /api/productos | Crear |
| DELETE | /api/productos/{id} | Eliminar |
