FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY emoji-weather/target/emoji-weather-1.0.0.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
