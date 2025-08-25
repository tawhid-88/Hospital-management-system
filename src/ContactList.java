import java.util.LinkedList;

public class ContactList {
    private static LinkedList<Centre> centresList = new LinkedList<>();


    // Constructor
    public ContactList(LinkedList<Centre> centresList) {

          centresList.add(new Centre("Uttara","Uttara North,Road-12,Block-C,Uttara,Dhaka","+880 1239102111","uttara.branch@cse.healthcare"));

    }
    public void CentreList(LinkedList<Centre> centresList) {
        this.centresList = centresList != null ? centresList : new LinkedList<>();
    }
    // Getter method for patient list

    // Method to add a patient to the list
    public void addCentre(Centre centre) {
        centresList.add(centre);
    }

    public LinkedList<Centre> getCentresList() {
        return centresList;
    }
    public boolean centreExists(String centreMail) {
        for (Centre centre : centresList) {
            if (centre.getEmail().equals(centreMail)) {
                return true;
            }
        }
        return false;
    }
    public void removeCentreByMail(String centreMail) {
        centresList.removeIf(centre -> centre.getEmail().equals(centreMail));
    }
}
