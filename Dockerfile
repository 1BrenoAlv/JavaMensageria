FROM eclipse-temurin:21-jre
WORKDIR /aplicacao
COPY target/java-mensageria-1.0-SNAPSHOT.jar aplicacao.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "aplicacao.jar"]
