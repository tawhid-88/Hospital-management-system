import java.io.Serializable;

public class Medicine implements Serializable {
    private String name;
    private double price;
    private double power;
    private String purpose;


    // Constructor
    public Medicine(String name, double price, double power, String purpose) {
        this.name = name;
        this.price = price;
        this.power = power;
        this.purpose=purpose;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Setter for price
    public void setPrice(double price) {
        this.price = price;
    }

    public double getPower() {
        return power;
    }

    public void setPower(double power) {
        this.power = power;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }


}
