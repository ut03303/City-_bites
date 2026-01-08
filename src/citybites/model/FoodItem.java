package citybites.model;

public class FoodItem {
    private String name;
    private double price;
    private String imagePath;
    
    public FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
        this.imagePath = null;
    }
    
    public FoodItem(String name, double price, String imagePath) {
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public String getImagePath() {
        return imagePath;
    }
    
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
    
    @Override
    public String toString() {
        return name + " - $" + String.format("%.2f", price);
    }
}


