FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/user-java-sqlite-1.0-SNAPSHOT-jar-with-dependencies.jar app.jar
CMD ["java", "-jar", "app.jar"]
