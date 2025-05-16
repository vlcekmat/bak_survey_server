# Use a base image with JDK 17
FROM openjdk:17-jdk-slim

# Set the working directory
WORKDIR /app

# Copy the Gradle build output (JAR file) to the container
COPY build/libs/*.jar app.jar
COPY keycloak/truststores/rootCA.pem ./keycloak/truststores/rootCA.pem

RUN keytool -importcert -trustcacerts -alias mkcert-local \
    -file keycloak/truststores/rootCA.pem \
    -keystore $JAVA_HOME/lib/security/cacerts \
    -storepass changeit -noprompt

# Expose the application port
EXPOSE 8082

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]