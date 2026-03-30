FROM eclipse-temurin:21
#COPY ./target/classes /tmp
#WORKDIR /tmp
#ENTRYPOINT ["java","HelloWorld"]
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar:
ENTRYPOINT ["java","-jar","/app.jar"]