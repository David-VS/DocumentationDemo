package be.ehb.demo;


import java.math.BigDecimal;
import java.util.UUID;

public class Product {

    private UUID productID;
    private double prijs;
    private String name, description;

    public Product(double prijs, String name, String description) {
        this.productID = UUID.randomUUID();
        this.prijs = prijs;
        this.name = name;
        this.description = description;
    }

    public UUID getProductID() {
        return productID;
    }

    public void setProductID(UUID productID) {
        this.productID = productID;
    }

    public double getPrijs() {
        return prijs;
    }

    public void setPrijs(double prijs) {
        this.prijs = prijs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productID=" + productID +
                ", prijs=" + prijs +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
