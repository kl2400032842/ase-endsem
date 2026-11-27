# Build a Java 25 WAR
FROM maven:3.9.9-eclipse-temurin-25 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests

# Run the executable WAR with Java 25
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /workspace/target/student-assignment-tracker.war app.war
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.war"]
