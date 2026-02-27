# Step 1: Use an official JDK runtime as a parent image
FROM eclipse-temurin:17-jdk-alpine

# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the executable jar file from your target folder to the container
COPY target/*.jar app.jar

# Step 4: Expose the port the app runs on
EXPOSE 8080

# Step 5: Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]