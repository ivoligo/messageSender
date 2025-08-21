FROM eclipse-temurin:21-jdk-alpine
LABEL authors="ivoligo"
WORKDIR /app-sender
COPY . .
RUN chmod +x ./gradlew
RUN ./gradlew build
EXPOSE 8080
ENTRYPOINT ["java"]
CMD ["-jar", "build/libs/MessageSender-0.0.1-SNAPSHOT.jar"]