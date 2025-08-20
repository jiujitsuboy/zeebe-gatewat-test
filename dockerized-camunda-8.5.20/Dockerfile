# Use a lightweight base with Java 21+
FROM eclipse-temurin:21-jre

# Set working directory
WORKDIR /usr/app

# Copy build output
COPY build/camunda-zeebe-8.5.20.jar zeebe.jar

EXPOSE 26500 9600

# Set the entrypoint script
ENTRYPOINT ["java", "-jar", "zeebe.jar"]
