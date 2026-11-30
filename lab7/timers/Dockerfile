# этап сборки: нужен JDK
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /src
COPY TimerConsole.java .
RUN javac -encoding utf-8 -d /out TimerConsole.java

# итоговый образ: только JRE и скомпилированные классы
FROM eclipse-temurin:21-jre-alpine
RUN adduser -D app && mkdir /data && chown app /data
COPY --from=build /out /app
USER app
ENTRYPOINT ["java", "-Dstdout.encoding=UTF-8", "-cp", "/app", "TimerConsole", "/data/timers.log"]
