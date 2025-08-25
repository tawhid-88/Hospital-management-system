import java.io.Serializable;
import java.util.LinkedList;

public class Patient implements Serializable {
    private String name;
    private String username;
    private String password;
    private int age;
    private String address;
    private String gender;
    private String phoneNumber;

    private LinkedList<String> assignedDoctors;      // List of assigned doctor IDs or names
    private LinkedList<String> appointments;         // List of appointment details
    private LinkedList<String> assignedMedicines;    // List of assigned medicines
    private LinkedList<String> symptoms;             // List of symptoms reported by the patient
    private LinkedList<String> followUpVisitDates;   // List of follow-up visit dates/instructions

    // Constructor
    public Patient(String name,String username, String password, int age, String address, String gender, String phoneNumber) {
        this.name = name;
        this.username=username;
        this.password = password;
        this.age = age;
        this.address = address;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.assignedDoctors = new LinkedList<>();
        this.appointments = new LinkedList<>();
        this.assignedMedicines = new LinkedList<>();
        this.symptoms = new LinkedList<>();
        this.followUpVisitDates = new LinkedList<>();
    }

    // Getters and Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public LinkedList<String> getAssignedDoctors() {
        return assignedDoctors;
    }
    public String toString() {
        return this.name; // This will display the patient's name in the JComboBox
    }

    public void setAssignedDoctors(LinkedList<String> assignedDoctors) {
        this.assignedDoctors = assignedDoctors;
    }

    public LinkedList<String> getAppointments() {
        return appointments;
    }

    public void setAppointments(LinkedList<String> appointments) {
        this.appointments = appointments;
    }

    public LinkedList<String> getAssignedMedicines() {
        return assignedMedicines;
    }

    public void setAssignedMedicines(LinkedList<String> assignedMedicines) {
        this.assignedMedicines = assignedMedicines;
    }

    public LinkedList<String> getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(LinkedList<String> symptoms) {
        this.symptoms = symptoms;
    }

    public LinkedList<String> getFollowUpVisitDates() {
        return followUpVisitDates;
    }

    public void setFollowUpVisitDates(LinkedList<String> followUpVisitDates) {
        this.followUpVisitDates = followUpVisitDates;
    }

    // Methods to add entries to lists

    public void addAssignedDoctor(String doctorId) {
        assignedDoctors.add(doctorId);
    }

    public void addAppointment(String appointmentDetails) {
        appointments.add(appointmentDetails);
    }

    public void addAssignedMedicine(String medicine) {
        assignedMedicines.add(medicine);
    }

    public void addSymptom(String symptom) {
        symptoms.add(symptom);
    }

    public void addFollowUpVisitDate(String followUpDate) {
        followUpVisitDates.add(followUpDate);
    }
}
