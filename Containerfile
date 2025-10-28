FROM ghcr.io/graalvm/graalvm-community:latest AS runtime

WORKDIR /app

COPY build/libs/*.jar /app

RUN rm -f *-plain.jar
RUN mv layered-demo-*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]