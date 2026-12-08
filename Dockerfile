FROM eclipse-temurin:25
LABEL authors="anthonyluong"

WORKDIR /app
COPY build/libs/AniSocial-*-all.jar /app/AniSocial.jar
CMD ["java", "-jar", "/app/AniSocial.jar"]