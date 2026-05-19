# Use Java 17 base image
FROM eclipse-temurin

# Set working directory
WORKDIR /app

# Copy jar file
COPY target/redis-0.0.1-SNAPSHOT.jar app.jar

#Expose
EXPOSE 9091

# Run application
ENTRYPOINT [ "java","-jar","app.jar" ]