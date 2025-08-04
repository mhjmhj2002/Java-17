FROM openjdk:17-jdk-slim
VOLUME /tmp
COPY target/user-crud-app.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
