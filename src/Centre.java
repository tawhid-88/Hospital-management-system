import java.io.Serializable;

public class Centre implements Serializable {
    private String area;
    private String address;
    private String number;
    private String email;


    // Constructor


    public Centre(String area, String address, String number, String email) {
        this.area = area;
        this.address = address;
        this.number = number;
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
