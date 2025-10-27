FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/bank-account-app-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]