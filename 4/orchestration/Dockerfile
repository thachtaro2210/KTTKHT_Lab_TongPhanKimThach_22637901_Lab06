# Multi-stage build for Event Orchestration Demo
FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy source files
COPY src/ src/
COPY pom.xml .

# Compile Java files
RUN mkdir -p target/classes && \
    javac -d target/classes src/main/java/com/fooddelivery/**/*.java src/main/java/com/fooddelivery/*.java 2>/dev/null || \
    javac -d target/classes \
        src/main/java/com/fooddelivery/orchestrator/OrderOrchestrator.java \
        src/main/java/com/fooddelivery/OrchestrationDemo.java

# Runtime stage
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy compiled classes from builder
COPY --from=builder /app/target/classes /app/classes

# Run the demo
CMD ["java", "-cp", "/app/classes", "com.fooddelivery.OrchestrationDemo"]
