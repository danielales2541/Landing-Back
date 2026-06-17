# Etapa 1: Compilación
# Etapa 1: Compilación (Usamos una imagen con Maven y Java 17 actualizado)
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución (Cambiamos la imagen muerta por la de Eclipse Temurin oficial)
FROM maven:3.9.6-eclipse-temurin-17
WORKDIR /app
COPY pom.xml .
COPY src ./src
EXPOSE 8080
# Este comando mantiene a Spring Boot escuchando cambios y corriendo mediante Maven
CMD ["mvn", "spring-boot:run"]