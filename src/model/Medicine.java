
package model;

public class Medicine extends Product {
    private String medicineId;
    private double price;
    private int quantity;
    private String expiryDate;

    public Medicine(String medicineId, String name,
                    String company, double price,
                    int quantity, String expiryDate) {

        super(name, company);
        this.medicineId = medicineId;
        this.price = price;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public String getMedicineId() {
        return medicineId;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public void displayDetails() {
        System.out.println("Medicine ID: " + medicineId);
        System.out.println("Name: " + getName());
        System.out.println("Company: " + getCompany());
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Expiry Date: " + expiryDate);
    }
}
