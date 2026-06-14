# NutriLens

NutriLens is a production-oriented calorie and nutrition tracking MVP: an AI nutrition decision coach that logs food manually, from photos, barcodes, labels, or saved meals, then recommends what to eat next and how to plan tomorrow.

## Architecture

- `backend/`: Java 21 Spring Boot REST API with Spring Security JWT, JPA/Hibernate, PostgreSQL, Flyway seed data, DTOs, mappers, services, repositories, and controllers.
- `mobile/`: Expo React Native TypeScript app with protected auth flow, bottom tabs, reusable premium UI cards, typed API client, light/dark themes, and screens for logging, dashboards, nutrients, recommendations, insights, and profile settings.

## Backend setup

```bash
cd backend
cp .env.example .env
createdb nutrilens
mvn spring-boot:run
```

Environment variables:

| Variable | Default | Description |
| --- | --- | --- |
| `DB_URL` | `jdbc:postgresql://localhost:5432/nutrilens` | PostgreSQL JDBC URL |
| `DB_USERNAME` | `postgres` | Database user |
| `DB_PASSWORD` | `postgres` | Database password |
| `JWT_SECRET` | demo secret | HMAC signing secret; replace in production |

Flyway creates tables and seeds food items plus demo barcode products from `backend/src/main/resources/db/migration`.

## Mobile setup

```bash
cd mobile
npm install
cp .env.example .env
npx expo start
```

Set `EXPO_PUBLIC_API_URL` to the backend base URL, for example `http://localhost:8080/api`.

## API summary

- Auth: `POST /api/auth/register`, `POST /api/auth/login`
- Profile: `GET /api/profile`, `PUT /api/profile`
- Food items: `GET /api/foods/search?q=`, `POST /api/foods/custom`
- Food logs: `POST /api/food-logs`, `GET /api/food-logs?date=`, `PUT /api/food-logs/{id}`, `DELETE /api/food-logs/{id}`
- Dashboard: `GET /api/dashboard/today`, `GET /api/dashboard/date?date=`
- Nutrients: `GET /api/nutrients/daily?date=`
- Mocks: `POST /api/ai/recognize-food-photo`, `GET /api/barcode/{barcode}`, `POST /api/label-scan`
- Recommendations: `GET /api/recommendations/fix-my-day?date=`, `GET /api/recommendations/plan-tomorrow?date=`
- Insights: `GET /api/insights/weekly`
- Saved meals: `POST /api/saved-meals`, `GET /api/saved-meals`, `DELETE /api/saved-meals/{id}`

## Product safety rules

NutriLens uses confidence labels and calorie ranges for estimated photo/manual entries. It does not diagnose medical conditions or recommend extreme dieting. Rule-based feedback encourages balanced eating and warns when calories are dangerously low.

## UI description

The mobile UI uses calm dark/light surfaces, rounded dashboard cards, emerald nutrition accents, confidence badges, warning chips, progress bars, and a bottom tab layout: Today, Log, Add, Insights, Profile.

## Future improvements

- OpenAI Vision for food photo and nutrition label analysis
- USDA FoodData Central and Open Food Facts integrations
- Apple Health and Google Fit syncing
- Korean food database expansion
- Premium subscription and coached meal-plan history
- Push reminders for protein/fiber timing gaps
