package com.tienda.rafael;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static spark.Spark.*;

// Class to represent the full structure of an item from the JSON file.
class Item {
    String id;
    String name;
    String description;
    String price;
}

// Class to represent the summarized item data for the main list response.
// This is a DTO (Data Transfer Object).
class ItemSummary {
    String id;
    String name;
    String price;

    public ItemSummary(Item item) {
        this.id = item.id;
        this.name = item.name;
        this.price = item.price;
    }
}

public class App {
    // A static list to hold all item data in memory after loading.
    private static List<Item> items;

    public static void main(String[] args) {
        // Load the item data from items.json upon application startup.
        try {
            InputStream inputStream = App.class.getResourceAsStream("/items.json");
            InputStreamReader reader = new InputStreamReader(inputStream);
            Type listType = new TypeToken<List<Item>>() {}.getType();
            items = new Gson().fromJson(reader, listType);
            System.out.println(items.size() + " items loaded successfully.");
        } catch (Exception e) {
            System.err.println("Error loading items.json file: " + e.getMessage());
            return; // Stop the application if data cannot be loaded.
        }

        // Configure the server to run on port 4567.
        port(4567);

        // --- Route (Endpoint) Definitions ---

        // Route 1: Return a list of all items (name, price, and ID).
        // GET /items
        get("/items", (req, res) -> {
            res.type("application/json");

            // Convert the full list of Items into a summarized list of ItemSummary objects.
            List<ItemSummary> summaryList = items.stream()
                    .map(ItemSummary::new)
                    .collect(Collectors.toList());

            return new Gson().toJson(summaryList);
        });

        // Route 2: Given an ID, return the description of the corresponding item.
        // GET /items/:id/description
        get("/items/:id/description", (req, res) -> {
            res.type("application/json");
            String id = req.params(":id");

            // Find the first item in the list that matches the provided ID.
            Item foundItem = items.stream()
                    .filter(item -> item.id.equals(id))
                    .findFirst()
                    .orElse(null); // The result is null if no item is found.

            if (foundItem != null) {
                // If the item is found, return a JSON object with its description.
                return new Gson().toJson(Map.of("description", foundItem.description));
            } else {
                // If the item is not found, set the HTTP status to 404 (Not Found).
                res.status(404);
                return new Gson().toJson(Map.of("error", "Item not found"));
            }
        });

        System.out.println("Server started on http://localhost:4567");
    }
}