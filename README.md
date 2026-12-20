### Java Version

Java version 25

### Additional tools needed

- node / npx: latest version
- Docker Engine / Podman / Colima: latest version
- Docker Cli: latest version

### Run the build
Run the unit and integration tests

```bash
./mvnw clean install
```

### Run only the unit tests

```bash
./mvnw clean install -DskipITs
```

### Generate html report for unit tests

```bash
./mvnw surefire-report:report-only
```

### Run only the integration tests

```bash
./mvnw clean install -DskipTests
```

### Generate html report for integration tests

```bash
./mvnw surefire-report:failsafe-report-only
```

### Compile the project

```bash
./mvnw clean install -DskipTests -DskipITs
```

### Run the application

```bash
./mvnw spring-boot:run
```

#### Create a docker image

```bash
./mvnw clean install -DskipTests -DskipITs

docker build --pull -t com.harishkannarao/spring-ai-mcp-ticket-service:latest -f Dockerfile target
```

#### Run using docker

```bash
docker run --rm -it --name spring-ai-mcp-ticket-service -p '8080:80' com.harishkannarao/spring-ai-mcp-ticket-service:latest
```

### Inspect mcp tools and resources

```bash
npx @modelcontextprotocol/inspector --protocol-era modern --server-url http://localhost:8080/mcp --transport http 
```

### List the tools using curl command

```bash
curl -sS -X POST "http://localhost:8080/mcp" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json, text/event-stream" \
  -H "Mcp-Protocol-Version: 2026-07-28" \
  -H "Mcp-Method: tools/list" \
  -d '{
    "jsonrpc": "2.0",
    "id": "66E634C0-A5C5-4142-B0B5-F5E9483FECFC",
    "method": "tools/list",
    "params": {
      "_meta": {
        "io.modelcontextprotocol/protocolVersion": "2026-07-28",
        "io.modelcontextprotocol/clientInfo": {
          "name": "curl-client",
          "version": "1.0.0"
        },
        "io.modelcontextprotocol/clientCapabilities": {}
      }
    }
  }'
```

### Call a tool

```bash
curl -sS -X POST "http://localhost:8080/mcp" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json, text/event-stream" \
  -H "Mcp-Protocol-Version: 2026-07-28" \
  -H "Mcp-Method: tools/call" \
  -H "Mcp-Name: getTicketInfo" \
  -d '{
    "jsonrpc": "2.0",
    "id": "0C27A938-8957-4B25-B3C5-76B854B6CE8B",
    "method": "tools/call",
    "params": {
      "name": "getTicketInfo",
      "arguments": {
        "ticketId": "12abc"
      },
      "_meta": {
        "io.modelcontextprotocol/protocolVersion": "2026-07-28",
        "io.modelcontextprotocol/clientInfo": {
          "name": "curl-client",
          "version": "1.0.0"
        },
        "io.modelcontextprotocol/clientCapabilities": {}
      }
    }
  }'
```

### Get the resource list

```bash
curl -sS -X POST "http://localhost:8080/mcp" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json, text/event-stream" \
  -H "Mcp-Protocol-Version: 2026-07-28" \
  -H "Mcp-Method: resources/list" \
  -d '{
    "jsonrpc": "2.0",
    "id": "CF5BF609-2E14-48B7-BAC2-F7FE7398FD2F",
    "method": "resources/list",
    "params": {
      "_meta": {
        "io.modelcontextprotocol/protocolVersion": "2026-07-28",
        "io.modelcontextprotocol/clientInfo": {
          "name": "curl-client",
          "version": "1.0.0"
        },
        "io.modelcontextprotocol/clientCapabilities": {}
      }
    }
  }'
```

### Get the resource info

```bash
curl -sS -X POST "http://localhost:8080/mcp" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json, text/event-stream" \
  -H "Mcp-Protocol-Version: 2026-07-28" \
  -H "Mcp-Method: resources/read" \
  -H "Mcp-Name: info://runtime" \
  -d '{
    "jsonrpc": "2.0",
    "id": "3496AB90-A410-44F7-ADE5-D6CE4CE5A70E",
    "method": "resources/read",
    "params": {
      "uri": "info://runtime",
      "_meta": {
        "io.modelcontextprotocol/protocolVersion": "2026-07-28",
        "io.modelcontextprotocol/clientInfo": {
          "name": "curl-client",
          "version": "1.0.0"
        },
        "io.modelcontextprotocol/clientCapabilities": {}
      }
    }
  }'
```