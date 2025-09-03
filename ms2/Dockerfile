#select java ver
FROM openjdk:17-jdk-slim
#get jar file name
ARG JAR_FILE=target/*.jar
#copy the file
COPY ${JAR_FILE} app.jar
#start the app
ENTRYPOINT ["java", "-jar", "app.jar"]