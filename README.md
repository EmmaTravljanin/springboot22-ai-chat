# AI-Integrerad Spring Boot Service

En middleware-tjänst som fungerar som en bro mellan slutanvändare och en Large Language Model (LLM) via OpenRouter.
Applikationen stödjer olika personligheter och har ett inbyggt minne per session.

## Så här startar du projektet lokalt

### 1. Skaffa en API-nyckel från OpenRouter (gratis)
- Gå till [openrouter.ai](https://openrouter.ai/)
- Skapa ett konto
- Skapa en API-nyckel på [openrouter.ai/keys](https://openrouter.ai/keys)
- Kopiera nyckeln

### 2. Sätt nyckeln som miljövariabel

**I IntelliJ IDEA (rekommenderas):**
- Öppna Run → Edit Configurations
- Välj din Spring Boot-körning
- Klicka på "Modify options" → bocka i "Environment variables"
- Skriv in: `OPENAI_API_KEY=din-nyckel-här`
- Klicka OK och starta applikationen

**Alternativt i terminal (Windows):**
```bash
set OPENAI_API_KEY=din-nyckel-här
./mvnw spring-boot:run
3. Starta applikationen
bash
./mvnw spring-boot:run
Applikationen startar på http://localhost:8080