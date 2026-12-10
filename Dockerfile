# 第一阶段：使用腾讯云镜像源的 Maven 和 JDK 17 来打包
FROM mirror.ccs.tencentyun.com/library/maven:3.8.4-openjdk-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# 第二阶段：使用腾讯云镜像源的 JDK 17 运行 jar 包
FROM mirror.ccs.tencentyun.com/library/openjdk:17-jdk-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]