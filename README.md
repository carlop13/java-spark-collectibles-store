# Collectibles API with Java & Spark

![Java](https://img.shields.io/badge/Java-11-blue?logo=java&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.8-red?logo=apache-maven&logoColor=white)
![Spark](https://img.shields.io/badge/Spark-2.9.4-green)
![License](https://img.shields.io/badge/License-MIT-yellow)

This project provides a RESTful API for a collectible items store, developed as part of the "Spark in Java Web Application Development" challenge. The API serves item data from a local JSON file, demonstrating core web application principles with the Spark micro-framework.

## ✨ Features

*   **RESTful Endpoints:** Exposes clean, intuitive endpoints to interact with item data.
*   **In-Memory Data:** Loads item data from a `json` file on startup for fast access.
*   **DTO Pattern:** Uses Data Transfer Objects to provide tailored responses for different endpoints.
*   **Maven-Managed:** All dependencies and project builds are handled by Maven.

## 🚀 Tech Stack

-   **Java 11**: The core programming language.
-   **Spark Framework**: A micro-framework for creating the web application and API routes.
-   **Maven**: For project build automation and dependency management.
-   **Gson**: A robust library for handling JSON data serialization and deserialization.

## ⚙️ Getting Started

To get a local copy up and running, follow these simple steps.

### Prerequisites

Make sure you have the following software installed on your machine:
-   [Java Development Kit (JDK) 11 or newer](https://www.oracle.com/java/technologies/javase-downloads.html)
-   [Apache Maven](https://maven.apache.org/download.cgi)
-   [Git](https://git-scm.com/downloads)

### Installation & Running

1.  **Clone the repository:**
    ```sh
    git clone https://github.com/carlop13/java-spark-collectibles-store.git
    cd java-spark-collectibles-store
    ```

2.  **Build the project:**
    This command downloads dependencies and compiles the source code.
    ```sh
    mvn clean install
    ```

3.  **Run the application:**
    This command starts the Spark server, which will be available at `http://localhost:4567`.
    ```sh
    mvn exec:java
    ```
    > **Tip:** You can also run the `main` method in the `App.java` class directly from your IDE (like IntelliJ IDEA).

##  API Documentation

Once the server is running, you can interact with the following endpoints.

---

### 1. Get List of All Items

Returns a summarized list of all available collectible items.

- **Method:** `GET`
- **Endpoint:** `/items`

**Example Request (`curl`):**
```sh
curl http://localhost:4567/items
```

**✅ Success Response (200 OK):**
```json
[
    {
        "id": "item1",
        "name": "Gorra autografiada por Peso Pluma",
        "price": "$621.34 USD"
    },
    {
        "id": "item2",
        "name": "Casco autografiado por Rosalía",
        "price": "$734.57 USD"
    }
]
```

---

### 2. Get the Description of a Specific Item

Returns the detailed description for a single item, identified by its `id`.

- **Method:** `GET`
- **Endpoint:** `/items/:id/description`

**Example Request (`curl` for `item2`):**
```sh
curl http://localhost:4567/items/item2/description
```

**✅ Success Response (200 OK):**
```json
{
    "description": "Un casco autografiado por la famosa cantante Rosalía, una verdadera MOTOMAMI!"
}
```

**❌ Error Response (404 Not Found):**
If an item with the specified `id` does not exist.
```json
{
    "error": "Item not found"
}
```