import java.io.Serializable;
import java.util.LinkedList;

public class Doctor implements Serializable {
    private String name;
    private String specialization;
    private String password;
    private LinkedList<String> schedule;
    private double consultationFee;
    private String availability;

    private String doctorID;
    private LinkedList<Patient> patients;  // List of patients assigned to this doctor

    public Doctor(String name, String specialization, String password, double consultationFee, String availability, String doctorID) {
        this.name = name;
        this.specialization = specialization;
        this.password = password;
        this.schedule = new LinkedList<>();
        this.consultationFee = consultationFee;
        this.availability = availability;
        this.doctorID = doctorID;
        this.patients = new LinkedList<>();
    }

    // Getter and setter methods for all attributes
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }
    public void updatePatientList() {
        // This method will update the patient list and notify the UI to refresh.
    }


    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LinkedList<String> getSchedule() {
        return schedule;
    }

    public void setSchedule(LinkedList<String> schedule) {
        this.schedule = schedule;
    }

    public void addSchedule(String scheduleEntry) {
        this.schedule.add(scheduleEntry);
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public String getDoctorID() {
        return doctorID;
    }

    public void setDoctorID(String doctorID) {
        this.doctorID = doctorID;
    }

    public LinkedList<Patient> getPatients() {
        return patients;
    }

    public void setPatients(LinkedList<Patient> patients) {
        this.patients = patients;
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    // Methods to update patient records directly
    public void addMedicineToPatient(Patient patient, String medicine) {
        patient.addAssignedMedicine(medicine);
    }

    public void addSymptomToPatient(Patient patient, String symptom) {
        patient.addSymptom(symptom);
    }

    public void addFollowUpVisitDateToPatient(Patient patient, String followUpDate) {
        patient.addFollowUpVisitDate(followUpDate);
    }
}
