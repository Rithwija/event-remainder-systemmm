FROM eclipse-temurin:17

WORKDIR /app

ENV RUNNING_IN_DOCKER=true

COPY target/event-reminder-systemmm-1.0-SNAPSHOT-jar-with-dependencies.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]