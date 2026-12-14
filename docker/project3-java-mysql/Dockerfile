# Giai đoạn 1: dùng Maven build ra file jar
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /src
COPY pom.xml .
RUN mvn -q dependency:go-offline
COPY src ./src
RUN mvn -q package -DskipTests

# Giai đoạn 2: image cuối chỉ có JRE + jar nên nhẹ
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /src/target/app.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
