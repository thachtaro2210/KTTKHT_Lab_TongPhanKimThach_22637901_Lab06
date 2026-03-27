# Multi-stage build for Event Choreography Demo
FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy source files
COPY src/ src/
COPY pom.xml .

# Compile all Java files
RUN mkdir -p target/classes && \
    find src -name "*.java" -exec ls {} \; && \
    javac -d target/classes src/main/java/com/fooddelivery/event/*.java \
          src/main/java/com/fooddelivery/service/*.java \
          src/main/java/com/fooddelivery/*.java

# Runtime stage
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy compiled classes from builder
COPY --from=builder /app/target/classes /app/classes

# Run the demo
CMD ["java", "-cp", "/app/classes", "com.fooddelivery.ChoreographyDemo"]
