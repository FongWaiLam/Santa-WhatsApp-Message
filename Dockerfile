#=========Build Stage=========
FROM maven:3.8-openjdk-17-slim AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests


#=========Run stage=========
FROM eclipse-temurin:17
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

# ENV JAVA_OPTS="-XX:+UseContainerSupport"
# JVM reads the container's control group (cgroup) limits and adjusts its memory allocation
#default not necessary

# EXPOSE 8080 # No effect, just documentation

#ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
ENTRYPOINT ["java", "-jar", "app.jar"]