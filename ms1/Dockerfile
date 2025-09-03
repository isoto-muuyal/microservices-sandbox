#select java
FROM openjdk:17-jdk-slim
#find file
ARG JAR_FILE=target/*.jar
#copy file
COPY ${JAR_FILE} app.jar
#start app
ENTRYPOINT ["java", "-jar", "app.jar"]