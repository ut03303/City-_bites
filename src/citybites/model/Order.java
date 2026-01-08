package citybites.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String customerUsername;
    private final List<OrderItem> items;
    private double totalAmount;
    
    public Order(String customerUsername) {
        this.customerUsername = customerUsername;
        this.items = new ArrayList<>();
        this.totalAmount = 0.0;
    }
    
    public void addItem(FoodItem foodItem, int quantity) {
        items.add(new OrderItem(foodItem, quantity));
        totalAmount += foodItem.getPrice() * quantity;
    }
    
    public String getCustomerUsername() {
        return customerUsername;
    }
    
    public List<OrderItem> getItems() {
        return items;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public static class OrderItem {
        private final FoodItem foodItem;
        private final int quantity;
        
        public OrderItem(FoodItem foodItem, int quantity) {
            this.foodItem = foodItem;
            this.quantity = quantity;
        }
        
        public FoodItem getFoodItem() {
            return foodItem;
        }
        
        public int getQuantity() {
            return quantity;
        }
    }
}

