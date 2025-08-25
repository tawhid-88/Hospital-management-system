import java.util.LinkedList;

public class PatientList {
    private static LinkedList<Patient> patientList = new LinkedList<>();

    // Constructor to initialize 10 patients with random information
    public PatientList() {
        patientList.add(new Patient("farzad","PATfarzad" ,"123", 28, "123 Maple St", "Female", "123-456-7890"));
        patientList.add(new Patient("Bob Smith","PATbob", "123456", 35, "456 Oak St", "Male", "234-567-8901"));
        patientList.add(new Patient("Catherine Brown", "PATcat","123456", 40, "789 Pine St", "Female", "345-678-9012"));
        patientList.add(new Patient("David Wilson","PATdavid", "123456", 30, "321 Birch St", "Male", "456-789-0123"));
        patientList.add(new Patient("Emma White", "PATemma","123456", 24, "654 Cedar St", "Female", "567-890-1234"));
        patientList.add(new Patient("Frank Thomas", "PATfrank","123456", 45, "987 Ash St", "Male", "678-901-2345"));
        patientList.add(new Patient("Grace Lee", "PATgrace","123456", 29, "123 Elm St", "Female", "789-012-3456"));
        patientList.add(new Patient("Henry Martin", "PATHenry","123456", 33, "456 Walnut St", "Male", "890-123-4567"));
        patientList.add(new Patient("Isabella Clark", "PATIsabelle","123456", 27, "789 Willow St", "Female", "901-234-5678"));
        patientList.add(new Patient("Jack Lewis", "PATJack","123456", 38, "321 Poplar St", "Male", "012-345-6789"));
    }
    public PatientList(LinkedList<Patient> patients) {
        this.patientList = patients != null ? patients : new LinkedList<>();
    }
    // Getter method for patient list
    public LinkedList<Patient> getPatientList() {
        return patientList;
    }

    // Method to add a patient to the list
    public void addPatient(Patient patient) {
        patientList.add(patient);
    }
}
