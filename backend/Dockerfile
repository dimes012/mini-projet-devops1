# Le .jar est produit avant par Maven (mvn clean package), voir Jenkinsfile.
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app
COPY target/app.jar /app/app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
