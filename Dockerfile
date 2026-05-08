FROM eclipse-temurin:21-alpine

WORKDIR /APP

COPY /target/cyber-store-net.jar app.jar

EXPOSE 8020

ENTRYPOINT ["java", "-jar", "app.jar"]