FROM eclipse-temurin:25-jdk AS build

WORKDIR /app

COPY src ./src

RUN mkdir out && javac -d out src/*.java

FROM eclipse-temurin:25-jre

WORKDIR /app

COPY --from=build /app/out ./out

CMD ["java", "-cp", "out", "Main"]