# Imagen base de Java 17
FROM openjdk:17-jdk-slim

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiar el JAR generado
COPY target/api-tablas-intermedias-0.0.1-SNAPSHOT.jar app.jar

# Exponer el puerto de tu aplicación (ajusta si no es 8080 en application.properties)
EXPOSE 8080

# Ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]
