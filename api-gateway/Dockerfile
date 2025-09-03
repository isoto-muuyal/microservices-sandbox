# Step 1 select the java version, this one is minimal jdk for java 17
FROM openjdk:17-jdk-slim
#find the jar file and save it in variable jar_file
ARG JAR_FILE=target/*.jar
#copy the jar file into the container
COPY ${JAR_FILE} app.jar
#start the app
ENTRYPOINT ["java", "-jar", "/app.jar"]