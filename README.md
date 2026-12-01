### Run the build

```bash
./mvnw clean install
```

### Run the application

```bash
./mvnw spring-boot:run
```

### Inspect mcp tools and resources

```bash
npx @modelcontextprotocol/inspector http://localhost:8080/mcp
```

### List the tools using curl command

```bash
curl -sS -X POST "http://localhost:8080/mcp" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json, text/event-stream" \
  -d '{
    "jsonrpc": "2.0",
    "id": "66E634C0-A5C5-4142-B0B5-F5E9483FECFC",
    "method": "tools/list",
    "params": {}
  }'
```

### Call a tool

```bash
curl -sS -X POST "http://localhost:8080/mcp" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json, text/event-stream" \
  -d '{
    "jsonrpc": "2.0",
    "id": "0C27A938-8957-4B25-B3C5-76B854B6CE8B",
    "method": "tools/call",
    "params": {
      "name": "getTicketInfo",
      "arguments": {
        "ticketId": "12abc"
      }
    }
  }'
```

### Get the resource info

```bash
curl -sS -X POST "http://localhost:8080/mcp" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json, text/event-stream" \
  -d '{
    "jsonrpc": "2.0",
    "id": "CF5BF609-2E14-48B7-BAC2-F7FE7398FD2F",
    "method": "resources/list",
    "params": {}
  }'
```

```bash
curl -sS -X POST "http://localhost:8080/mcp" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json, text/event-stream" \
  -d '{
    "jsonrpc": "2.0",
    "id": "3496AB90-A410-44F7-ADE5-D6CE4CE5A70E",
    "method": "resources/read",
    "params": {
      "uri": "info://runtime"
    }
  }'
```