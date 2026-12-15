# L6 – Externa API:er och Java-ramverk

Detta är Martins exempelprojekt för lektion 6 i Programmering med Java, fortsättning. 
Vi behåller L5:s CRUD och lägger till en extern produktkatalog. 
Webbgränssnittet och API:t använder samma service och databas.

## Förutsättningar

- JDK 21
- Maven 3.6.3 eller senare
- Docker Desktop eller Docker Engine med Compose
- IDE, exempelvis IntelliJ IDEA
- Port 5433 och 8080 ska vara lediga
- Internetanslutning för Bootstrap CSS via CDN

## Starta PostgreSQL

Kopiera `.env` till `.env` i projektets rot. 
Docker Compose använder filen för variabelsubstitution och Spring Boot läser den via `spring.config.import`. 
Behåll `.env` utanför Git.

Från projektets rot:

```bash
docker compose up -d
```

Det startar endast databasen på `localhost:5433`. Java-applikationen körs lokalt från IDE:n eller Maven.

## Starta Spring Boot

```bash
mvn spring-boot:run
```

Öppna:

- `http://localhost:8080/games` – spelöversikt
- `http://localhost:8080/games/new` – formulär för att skapa ett spel
- `http://localhost:8080/games/1` – detaljvy för spel med ID 1
- `http://localhost:8080/games/1/edit` – formulär för att redigera spelet
- `http://localhost:8080/api/games` – exempel på samma data som JSON

Vid första starten läggs tre exempelspel in om tabellen är tom. JPA skapar/uppdaterar tabellstrukturen
med `spring.jpa.hibernate.ddl-auto=update` för att göra undervisningsexemplet enkelt att starta.
Detta är inte en rekommendation för produktionsmiljö; där bör databasschemat hanteras med kontrollerade migreringar.

## API:ets endpoints

| Metod | Adress | Lyckat svar |
| --- | --- | --- |
| GET | /api/games | 200 |
| GET | /api/games/{id} | 200 |
| POST | /api/games | 201 + Location |
| PUT | /api/games/{id} | 200 |
| DELETE | /api/games/{id} | 204 |

## Flöde för att skapa ett spel via API

1. Klienten skickar POST med JSON och Content-Type: application/json.
2. Spring binder JSON till GameRequest via @RequestBody.
3. @Valid kontrollerar Bean Validation-reglerna.
4. GameService skapar en Game-entitet och sparar via GameRepository.
5. GameResponse mappar resultatet till API:ets svar. ResponseEntity returnerar 201 och Location.

## Uppdatering och borttagning

PUT använder ID från URL och alla skrivbara fält i GameRequest. 
DELETE använder ID och returnerar 204 utan body. 
Webbgränssnittets raderingsknapp skickar POST till /games/{id}/delete och redirectar till listan. 
Båda controllers använder samma delete-metod.

## Viktiga klasser och filer

- GameForm – HTML-formulärets DTO (Data Transfer Object).
- GameRequest – API:ets skrivmodell med valideringsregler.
- GameResponse – API:ets svar, separat från JPA-entiteten.
- GamePageController – HTML, formulär och redirect.
- GameApiController – HTTP och JSON.
- GameService – gemensam applikationslogik.
- GameRepository – Spring Data JPA.
- GameApiExceptionHandler – strukturerade API-fel med ProblemDetail.
- requests.http – exempelanrop för IntelliJ HTTP Client eller motsvarande klient.

## Testa API:t

Skapa en testpost med POST och kopiera ID från svaret. 
Använd det i GET, PUT och DELETE. Kontrollera att ändringarna syns i GUI:t. 
Efter DELETE ska GET ge 404. Testa även ogiltiga fält och trasig JSON (400).

## Viktiga avgränsningar

Lokalt undervisningsdemo utan autentisering eller behörighetskontroll. 
Extern API-integration är frivillig i examinationen. Publik drift krävs inte. 
DELETE i GUI är frivilligt i examinationen. 
PostgreSQL används i demot; MongoDB är också tillåtet i de individuella projekten.

## L6 – Extern katalog
Öppna http://localhost:8080/supplier-products. Ingen ny tabell skapas. 
FakeStoreClient använder RestClient för GET /products. 
ExternalProductDto tar emot id, title, price och category. 
SupplierService förmedlar listan till SupplierPageController, som lägger den i Model. 
Thymeleaf renderar HTML. 
RestClientConfig anger basadress, anslutningstimeout (3 s) och lästimeout (5 s). 
Vid klientfel visas ett meddelande i vyn.

## Referenser
- https://fakestoreapi.com/docs
- https://docs.spring.io/spring-framework/reference/integration/rest-clients.html
- https://pokeapi.co/docs/v2
