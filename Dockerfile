# Stage 1: Build backend using Maven
FROM maven:3.9.5-amazoncorretto-17 AS build
WORKDIR /app

# Copy pom.xml and download dependencies
COPY server/pom.xml ./pom.xml
RUN mvn dependency:go-offline

# Copy source code and build jar
COPY server/src ./src
RUN mvn package -DskipTests

# Stage 2: Runtime
FROM amazoncorretto:17
WORKDIR /app
EXPOSE 8080

# Copy built jar
COPY --from=build /app/target/evenodd-1.0.0.jar evenodd-app.jar

# Run Spring Boot app
ENTRYPOINT ["java", "-jar", "evenodd-app.jar"]
