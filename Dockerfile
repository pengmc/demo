FROM swr.cn-east-2.myhuaweicloud.com/library/eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
