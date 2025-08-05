# Getting Maven image as alias
FROM maven:3.9.3 as build
WORKDIR /app
# variable
ARG CONTAINER_PORT
# Copy pom file inside app folder
COPY pom.xml /app
RUN mvn dependency:resolve
# Copy everything inside app folder
COPY . /app
RUN mvn clean
RUN mvn package -DskipTests -X

# Getting JAVA JDK
FROM openjdk:20
COPY --from=build /app/target/*.jar app.jar
EXPOSE ${CONTAINER_PORT}
CMD ["java", "-jar", "app.jar"]