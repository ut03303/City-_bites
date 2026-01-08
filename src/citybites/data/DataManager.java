package citybites.data;

import citybites.model.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final List<User> users = new ArrayList<>();
    private static final List<FoodItem> foodItems = new ArrayList<>();
    private static final List<Order> orders = new ArrayList<>();
    
    static {
        // Default admin account
        users.add(new User("admin", "admin123", true));
        // Default customer account
        users.add(new User("customer", "customer123", false));
        // Sample food items with image paths
        // Note: You can place food images in an "images" folder in the project root
        // Supported formats: JPG, JPEG, PNG, GIF, BMP
        foodItems.add(new FoodItem("Burger", 8.99, "images/burger.jpg"));
        foodItems.add(new FoodItem("Pizza", 12.99, "images/pizza.jpg"));
        foodItems.add(new FoodItem("Pasta", 10.99, "images/pasta.jpg"));
        foodItems.add(new FoodItem("Salad", 7.99, "images/salad.jpg"));
    
    }
    
    /**
     * Registers a new user in the system.
     * Checks if username already exists, creates new User object with specified role,
     * adds to users list, and returns true on success or false if username exists.
     * @param username
     * @param password
     * @param isAdmin
     * @return 
     */
    public static boolean registerUser(String username, String password, boolean isAdmin) {
        if (findUser(username) != null) {
            return false; // Username already exists
        }
        users.add(new User(username, password, isAdmin));
        return true;
    }
    
    /**
     * Authenticates a user by checking username and password.
     * Finds user by username, validates password, and returns User object if valid,
     * otherwise returns null for invalid credentials.
     * @param username
     * @param password
     * @return 
     */
    public static User authenticateUser(String username, String password) {
        User user = findUser(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
    
    private static User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }
    
    public static List<FoodItem> getFoodItems() {
        return new ArrayList<>(foodItems);
    }
    
    public static void addFoodItem(FoodItem item) {
        foodItems.add(item);
    }
    
    public static boolean removeFoodItem(int index) {
        if (index >= 0 && index < foodItems.size()) {
            foodItems.remove(index);
            return true;
        }
        return false;
    }
    
    public static FoodItem getFoodItem(int index) {
        if (index >= 0 && index < foodItems.size()) {
            return foodItems.get(index);
        }
        return null;
    }
    
    public static void updateFoodItem(int index, FoodItem item) {
        if (index >= 0 && index < foodItems.size()) {
            foodItems.set(index, item);
        }
    }
    
    /**
     * Adds a new customer order to the orders list.
     * Order contains customer username, food items, quantities, and total amount.
     * @param order
     */
    public static void addOrder(Order order) {
        orders.add(order);
    }
    
    /**
     * Retrieves all customer orders from the system.
     * Returns a copy of the orders list to prevent external modification.
     * @return 
     */
    public static List<Order> getOrders() {
        return new ArrayList<>(orders);
    }
    
    /**
     * Clears all orders from the system.
     * Permanently deletes all customer orders. Use with caution.
     */
    public static void clearAllOrders() {
        orders.clear();
    }
    
    /**
     * Returns the total number of orders currently in the system.
     * @return 
     */
    public static int getOrderCount() {
        return orders.size();
    }
}

