## Flow of Learning top to bottom

### Since, we are learning about hibernate, entity, and JpaRepository, where our implemented methods resides 
### is the main element.
```xml
<!-- ===========================================================
STEP 1 : Add Spring Data JPA
=========================================================== -->

<!-- Provides:
     - JPA (Jakarta Persistence) API
         -> Gives annotations like:
            @Entity
            @Id
            @Column
            @Table
            etc.

     - Hibernate
         -> Default implementation of the JPA specification.

     - EntityManager
         -> Manages Entity objects at runtime.
            • Persist
            • Find
            • Update
            • Remove
            • Maintain the Persistence Context

     - Spring Data JPA
         -> Creates JpaRepository implementations at runtime.
         -> Provides built-in CRUD methods.
         -> Supports Query Derivation.
         -> Supports @Query (JPQL & Native SQL).
-->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

        <!-- ===========================================================
        STEP 2 : Add MySQL JDBC Driver
        =========================================================== -->

        <!-- Enables Java (Hibernate/JPA) to communicate with MySQL.    
             Spring Boot reads datasource properties from
             application.properties and uses this JDBC driver
             to establish database connections.
        -->
<dependency>
<groupId>com.mysql</groupId>
<artifactId>mysql-connector-j</artifactId>
<scope>runtime</scope>
</dependency>
```