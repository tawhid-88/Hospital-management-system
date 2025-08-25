import java.io.*;
import java.util.LinkedList;

public class PullDataFromFile {
    // Directory path for saving data; update this with your desired path
    private static final String DIRECTORY_PATH = "C:\\\\progrmming files of intellij JAva\\\\hospital management with filter\\\\hosp manage improved 69.0\\\\src"; // Add your desired file path here

    // Filenames for each data type
    private static final String DOCTOR_FILE = "doctors.dat";
    private static final String SERVICE_FILE = "services.dat";
    private static final String PATIENT_FILE = "patients.dat";
    private static final String MEDICINE_FILE = "medicines.dat";
    private static final String PHARMACIST_FILE = "pharmacists.dat";
    private static final String CENTRE_FILE = "centres.dat";

    // Save and load methods for each data type

    // Doctors
    public static void saveDoctors(LinkedList<Doctor> doctors) {
        saveData(doctors, DOCTOR_FILE);
    }

    public static LinkedList<Doctor> loadDoctors() {
        return loadData(DOCTOR_FILE);
    }

    // Services
    public static void saveServices(LinkedList<ServicesProvided> services) {
        saveData(services, SERVICE_FILE);
    }

    public static LinkedList<ServicesProvided> loadServices() {
        return loadData(SERVICE_FILE);
    }

    // Patients
    public static void savePatients(LinkedList<Patient> patients) {
        saveData(patients, PATIENT_FILE);
    }

    public static LinkedList<Patient> loadPatients() {
        return loadData(PATIENT_FILE);
    }

    // Medicines
    public static void saveMedicines(LinkedList<Medicine> medicines) {
        saveData(medicines, MEDICINE_FILE);
    }

    public static LinkedList<Medicine> loadMedicines() {
        return loadData(MEDICINE_FILE);
    }

    // Pharmacists
    public static void savePharmacists(LinkedList<Pharmacist> pharmacists) {
        saveData(pharmacists, PHARMACIST_FILE);
    }

    public static LinkedList<Pharmacist> loadPharmacists() {
        return loadData(PHARMACIST_FILE);
    }
    public static void saveCentres(LinkedList<Centre> centres) {
        saveData(centres, CENTRE_FILE);
    }

    public static LinkedList<Centre> loadCentres() {
        return loadData(CENTRE_FILE);
    }

    // Generic methods to handle save and load operations

    /**
     * Generic method to save a LinkedList of any data type to a file.
     * @param data The LinkedList data to save.
     * @param fileName The filename to save the data to.
     */
    private static <T> void saveData(LinkedList<T> data, String fileName) {
        File directory = new File(DIRECTORY_PATH);
        if (!directory.exists()) {
            directory.mkdirs(); // Create directory if it doesn't exist
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File(directory, fileName)))) {
            oos.writeObject(data);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error saving data to " + fileName);
        }
    }

    /**
     * Generic method to load a LinkedList of any data type from a file.
     * @param fileName The filename to load the data from.
     * @return The LinkedList of data loaded from the file, or an empty list if the file doesn't exist or an error occurs.
     */
    @SuppressWarnings("unchecked")
    private static <T> LinkedList<T> loadData(String fileName) {
        File file = new File(DIRECTORY_PATH, fileName);
        if (!file.exists()) {
            return new LinkedList<>(); // Return an empty list if the file doesn't exist
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (LinkedList<T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println("Error loading data from " + fileName);
            return new LinkedList<>();
        }
    }
}
