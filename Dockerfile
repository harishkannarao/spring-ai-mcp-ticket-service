FROM public.ecr.aws/docker/library/eclipse-temurin:25-jre-alpine

# Install basic debugging packages
RUN apk update
RUN apk upgrade
RUN apk add --no-cache curl
RUN apk add --no-cache jq

# Set default values for environment variables
ENV SERVER_PORT="80"

# Copy application
COPY ["spring-ai-mcp-ticket-service-0.0.1-SNAPSHOT.jar", "/var/application/spring-ai-mcp-ticket-service.jar"]

# Change to working directory
WORKDIR /var/application/

# Expose Ports
EXPOSE $SERVER_PORT

# Run application
CMD ["sh", "-c", "java -XX:MaxRAMPercentage=75.0 -XX:+PrintFlagsFinal -jar /var/application/spring-ai-mcp-ticket-service.jar"]