import java.util.LinkedList;

public class Pharmacy {
    private static LinkedList<Medicine> medicinesList = new LinkedList<>();


    // Constructor
    public Pharmacy(LinkedList<Medicine> medicines) {

        medicinesList.add(new Medicine("Fexo",20.00,20,"Allergy"));

    }
    public void MedicineList(LinkedList<Medicine> medicines) {
        this.medicinesList = medicines != null ? medicines : new LinkedList<>();
    }
    // Getter method for patient list

    // Method to add a patient to the list
    public void addMedicine(Medicine medicine) {
        medicinesList.add(medicine);
    }

    public LinkedList<Medicine> getMedicines() {
        return medicinesList;
    }
}
