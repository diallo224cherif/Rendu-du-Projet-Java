package fr.esgi.models;

public class Product implements Purchasable {

    private String id;
    private Double price;
    private Category category;

    public Product(String id, double price, Category category) {
        this.id = id;
        this.price = price;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public Double getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }

    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                '}';
    }
}
