FROM eclipse-temurin:21-jdk-noble AS builder
WORKDIR /src
COPY src/ ./src/
RUN mkdir -p /out/classes \
 && javac -encoding UTF-8 -d /out/classes src/*.java \
 && jar --create --file /out/udpserver.jar --main-class Main -C /out/classes .

FROM eclipse-temurin:21-jre-noble AS runtime
WORKDIR /app
COPY --from=builder /out/udpserver.jar /app/udpserver.jar
EXPOSE 9987/udp
ENTRYPOINT ["java", "-jar", "/app/udpserver.jar"]
