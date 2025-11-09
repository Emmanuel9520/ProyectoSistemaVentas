# =============================
# Etapa 1: Compilar con Maven
# =============================
FROM maven:3.9.6-eclipse-temurin-17 AS build

# Crear directorio de trabajo
WORKDIR /app

# Copiar solo el pom.xml primero (mejora el cacheo de dependencias)
COPY pom.xml ./

# Descargar dependencias del pom.xml
RUN mvn dependency:go-offline -B

# Copiar el código fuente (JSP, Servlets, etc.)
COPY src ./src

# Compilar el WAR usando el pom.xml (sin ejecutar tests)
RUN mvn clean package -DskipTests

# =============================
# Etapa 2: Ejecutar con Tomcat
# =============================
FROM tomcat:9.0-jdk17-temurin

# Establecer variable de entorno necesaria en Render
ENV PORT=8080

# Eliminar las apps por defecto de Tomcat (ROOT, docs, ejemplos)
RUN rm -rf /usr/local/tomcat/webapps/*

# Copiar el WAR generado en la etapa anterior
COPY --from=build /app/target/ProyectoSistemaVentas.war /usr/local/tomcat/webapps/ROOT.war

# Exponer el puerto 8080 para Render
EXPOSE 8080

# Iniciar Tomcat
CMD ["catalina.sh", "run"]
