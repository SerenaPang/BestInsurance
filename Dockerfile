FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/bestInsuranceApi-0.0.1-SNAPSHOT.war app.war
ENTRYPOINT ["java", "-jar", "app.war"]
