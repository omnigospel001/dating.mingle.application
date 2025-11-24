FROM openjdk:21
EXPOSE 8080
ADD target/dating.mingle.jar dating.mingle.jar
ENTRYPOINT ["java", "-jar", "/dating.mingle.jar"]

