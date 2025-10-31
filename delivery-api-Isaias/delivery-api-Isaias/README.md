# delivery-api-Isaias

Projeto de exemplo para a disciplina — Delivery Tech API  
Desenvolvedor: Isaías

## Tecnologias
- Java 21
- Spring Boot 3.4.11
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Como executar
1. Ter JDK 21 instalado.
2. Na raiz do projeto, execute:
   ```
   mvn spring-boot:run
   ```
3. Endpoints:
   - GET /health
   - GET /info
   - REST endpoints para clientes, restaurantes, produtos e pedidos.

H2 Console: http://localhost:8080/h2-console  
JDBC URL: jdbc:h2:mem:deliverydb
