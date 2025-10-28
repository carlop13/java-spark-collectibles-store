# Technical Decisions Document - Sprint 1

### 1. Data Loading Strategy
- **Decision:** The data from the `items.json` file is loaded into memory into a static list upon application startup.
- **Justification:** For this challenge, the dataset is static and small. Loading it into memory once is far more performant than reading from the file system for every incoming API request. This approach ensures low latency responses.

### 2. Route Structure
- **Decision:** Two distinct routes were implemented: `GET /items` for the list and `GET /items/:id/description` for a specific detail.
- **Justification:** This structure adheres to RESTful principles. `/items` represents the entire collection. Using a nested route like `.../description` is an explicit and clear way to request a specific piece of information about a resource, fulfilling the requirements precisely without returning unnecessary data.

### 3. Data Models (DTOs)
- **Decision:** Two separate classes were created to model the data: `Item` (matching the full JSON structure) and `ItemSummary` (containing only id, name, and price).
- **Justification:** This is a best practice known as the Data Transfer Object (DTO) pattern. It allows the API to tailor its responses to the specific needs of each endpoint. The `/items` endpoint returns only the summary data, preventing the exposure of potentially large or unnecessary fields (like a long description), which is more efficient for list views.