# 阿里云的镜像加速镜像，不用走dockerhub国外链路
FROM registry.aliyuncs.com/library/eclipse-temurin:17-jre
WORKDIR /app
COPY target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
