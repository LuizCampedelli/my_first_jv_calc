FROM openjdk:21-jdk-slim

WORKDIR  /app

COPY src /app/src

RUN javac -d . src/Calculadora.java

CMD ["java", "Calculadora"]