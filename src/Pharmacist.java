import java.io.Serializable;

public class Pharmacist implements Serializable {
    private String name;
    private String id;
    private String password;

    // Constructor
    public Pharmacist(String name, String id, String password) {
        this.name = name;
        this.id = id;
        this.password = password;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for id
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Getter and Setter for password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Overriding toString() to display Pharmacist details
    @Override
    public String toString() {
        return "Pharmacist [Name=" + name + ", ID=" + id + "]";
    }
}
