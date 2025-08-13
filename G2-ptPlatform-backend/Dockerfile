# 使用官方的 OpenJDK 基础镜像
FROM openjdk:17

# 设置工作目录
WORKDIR /app

# 将打包好的 JAR 文件复制到容器中
COPY target/*.jar app.jar

# 暴露应用程序的端口
EXPOSE 8088

# 启动应用程序
CMD ["java", "-jar", "app.jar"]
