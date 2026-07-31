# demo-universite — University MCP Server

A small Spring Boot application that exposes "university" operations as **MCP (Model Context Protocol) tools** over stdio, using Spring AI's MCP Server Starter.

It's meant to be used together with the companion client project: **[University-mcp-client](https://github.com/ayajanati/University-MCP-Client.git)**.

## Tools exposed

| Tool | Description |
|---|---|
| `get_semester_modules` | Returns the list of the semester's modules |
| `add_student` | Adds a student to an in-memory list by name |
| `list_students` | Returns the list of all registered students |

## Tech stack

- Java 17
- Spring Boot 3.4.5
- Spring AI MCP Server Starter (stdio transport)
- Maven

## Build

\`\`\`bash
./mvnw clean package
\`\`\`

This produces `target/demo-universite-1.0.0.jar`.

## Using it with the client project

1. Build this project to produce the jar.
2. In `demo-universite-client`, edit `src/main/resources/mcp-servers.json` and point `args` at the built jar's path.
3. Run the client project — it spawns this server as a subprocess and talks to it via MCP.

## Notes

- Logs are written to `./logs/university-mcp-server.log` (git-ignored).
- `spring.main.web-application-type=none` — no HTTP server, MCP over stdio only.
