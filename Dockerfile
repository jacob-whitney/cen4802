# ---- Stage 1: Build & Test ----
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy only the POM first to leverage Docker layer caching for dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Now copy the source and run the full build (this executes JUnit tests too)
COPY src ./src
RUN mvn clean package -B

# ---- Stage 2: Run ----
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Create a non-root user and the log directory it can write to
RUN addgroup -S app && adduser -S app -G app \
    && mkdir -p /app/log \
    && chown -R app:app /app

# Copy only the built jar from the build stage
COPY --from=build /app/target/fib-app-1.9.0.jar app.jar
COPY --from=build /app/target/lib ./lib

# Copy the JProfiler install (build context must contain this dir — see note below)
COPY jprofiler16 jprofiler16

# Make the log directory a volume so logs persist / can be inspected outside the container
VOLUME ["/app/log"]

# JProfiler's default remote profiling port
EXPOSE 8849

USER app

ENTRYPOINT ["java", \
  "-agentpath:jprofiler16/bin/linux_musl-x64/libjprofilerti.so=port=8849,nowait,address=0.0.0.0", \
  "-cp", "app.jar:lib/*", "com.fib.Main"]