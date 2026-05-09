FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# 빌드된 JAR 복사
COPY build/libs/*.jar app.jar

# 프로파일 설정
ENV SPRING_PROFILES_ACTIVE=docker

EXPOSE 808  0

ENTRYPOINT ["java", "-jar", "app.jar"]
