FROM eclipse-temurin:17

WORKDIR /app

COPY target/event-reminder-systemmm-1.0-SNAPSHOT.jar app.jar

ENTRYPOINT ["java","-cp","app.jar","com.rithwija.Executer"]