FROM selenium/standalone-chrome:latest
COPY target/test-runner.jar runner.jar
ENTRYPOINT ["java","-jar","/runner.jar"]
