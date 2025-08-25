public class Admin {

    private static final String adminUsername = "ADMFarzad";
    private static final String adminPassword = "123";

    private doctorlist docList;  // Using your original name
    private ServiceList serviceList;
    private PharmacistList pharmacistList;

    public Admin(doctorlist docList, ServiceList serviceList,PharmacistList pharmacistList) {
        this.docList = docList;
        this.serviceList = serviceList;
        this.pharmacistList=pharmacistList;
    }

    // Check admin credentials
    public boolean checkCredentials(String username, String password) {
        return adminUsername.equals(username) && adminPassword.equals(password);
    }

    // Add a new doctor
    public void addDoctor(Doctor doctor) {
        docList.addDoctor(doctor);  // Add doctor to the doctor list
    }

    // Remove an existing doctor by ID
    public void removeDoctor(String doctorID) {
        docList.removeDoctorByID(doctorID);  // Remove doctor by ID
    }

    // Add a service
    public void addService(ServicesProvided service) {
        // Extract name and price from the ServicesProvided object and pass to addService method
        serviceList.addService(service.getServiceName(), service.getPrice());
    }
    public void removePharmacist(String pharmacistId){pharmacistList.removePharmacistByID(pharmacistId); }

    // Get the list of doctors
    public doctorlist getDoctorList() {
        return docList;
    }
}
