# Gather & Graze — Cooking Website

A Java 17 / Spring Boot recipe website using Maven, Thymeleaf, Spring Data JPA and H2.

## Features
- Browse and search recipes by title or category
- Add, edit and delete recipes
- Recipe detail page with ingredients, method and cooking time
- File-based H2 database to persist recipes between restarts
- Responsive web layout
- Maven WAR packaging, ready for Tomcat deployment

## Requirements
- JDK 17+
- Maven 3.6+
- Apache Tomcat 10.1+ for external deployment

## Build
Run this in the folder containing `pom.xml`:

```bash
mvn clean package
```

The WAR will be generated at `target/cooking-website.war`.

## Run the executable WAR locally

```bash
java -jar target/cooking-website.war
```

Then visit `http://localhost:8080`.

## Deploy to Tomcat
Copy `target/cooking-website.war` into Tomcat's `webapps/` directory and start Tomcat 10.1 or later.

## H2 console (development)
Visit `http://localhost:8080/h2-console`.
- JDBC URL: `jdbc:h2:file:./data/cookingdb`
- Username: `sa`
- Password: leave blank

## Structure

```text
cooking-website/
├── pom.xml
└── src/main/
    ├── java/com/example/cooking/
    │   ├── CookingWebsiteApplication.java
    │   ├── Recipe.java
    │   ├── RecipeController.java
    │   └── RecipeRepository.java
    └── resources/
        ├── application.properties
        ├── static/css/style.css
        └── templates/
            ├── index.html
            ├── recipe-details.html
            └── recipe-form.html
```
