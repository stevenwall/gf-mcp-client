This project is an MCP Client for the https://github.com/stevenwall/gfrestaurants MCP Server.  It currently is using Google Gemini as the LLM.

Run this MCP Client as a Spring Boot Application.  It runs on port 8080.

It requires an environment variable named `GEMINI_API_KEY`.  The API key will need to be created in Google's AI Studio: https://aistudio.google.com/app/api-keys

There is an endpoint http://localhost/ai that will run the question that is specified.