import java.util.LinkedList;

public class PharmacistList {
    private LinkedList<Pharmacist> pharmacists;

    public PharmacistList() {
        pharmacists = new LinkedList<>();
        pharmacists.add(new Pharmacist("farzad", "69", "123"));
    }
    public PharmacistList(LinkedList<Pharmacist> pharmacists) {
        this.pharmacists = pharmacists != null ? pharmacists : new LinkedList<>();
    }
    public LinkedList<Pharmacist> getPharmacists() {
        return pharmacists;
    }

    public boolean checkCredentials(String id, String password) {
        for (Pharmacist pharmacist : pharmacists) {
            if (pharmacist.getId().equals(id) && pharmacist.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
    public boolean pharmacistExists(String pharmacistID) {
        for (Pharmacist pharmacist : pharmacists) {
            if (pharmacist.getId().equals(pharmacistID)) {
                return true;
            }
        }
        return false;
    }
    public void removePharmacistByID(String pharmacistID) {
        pharmacists.removeIf(pharmacist -> pharmacist.getId().equals(pharmacistID));
    }
}
