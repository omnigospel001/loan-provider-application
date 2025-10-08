FROM openjdk:21
EXPOSE 8080
ADD target/loan_provider.jar loan_provider.jar
ENTRYPOINT ["java", "-jar", "/loan_provider.jar"]