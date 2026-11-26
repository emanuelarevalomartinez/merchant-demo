# --- Etapa 1: Compilación ---
# Imagen con JDK 25 y Maven
FROM maven:3.9-eclipse-temurin-25-alpine AS build
WORKDIR /app

# Copia primero los archivos de configuración para aprovechar la caché de Docker
COPY pom.xml .
# Descarga dependencias (esto se cachea si el pom.xml no cambia)
RUN mvn dependency:go-offline -B

# Copia el código fuente y compila
COPY src ./src
RUN mvn clean package -DskipTests

# --- Etapa 2: Ejecución ---
# Imagen ligera solo con el JRE 25
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app

# Copia el JAR generado desde la etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Render inyecta la variable PORT, así que la app debe escuchar en ella
EXPOSE 8080

# Comando de arranque
ENTRYPOINT ["java", "-jar", "app.jar"]