import java.util.LinkedList;

class doctorlist {

    private LinkedList<Doctor> doctorList = new LinkedList<>();

    public doctorlist() {
        doctorList.add(new Doctor("farzad", "Cardiology", "123456", 300.0, "Mon-Fri 9 AM - 5 PM", "D001"));
        doctorList.add(new Doctor("Dr. Emily Johnson", "Neurology", "123456", 350.0, "Mon-Wed 10 AM - 4 PM", "D002"));
        doctorList.add(new Doctor("Dr. Michael Brown", "Orthopedics", "123456", 250.0, "Tue-Thu 8 AM - 3 PM", "D003"));
        doctorList.add(new Doctor("Dr. Sarah Williams", "Pediatrics", "123456", 200.0, "Mon-Fri 9 AM - 2 PM", "D004"));
        doctorList.add(new Doctor("Dr. David Jones", "Dermatology", "123456", 400.0, "Wed-Fri 10 AM - 5 PM", "D005"));
        doctorList.add(new Doctor("Dr. Jessica Garcia", "Gastroenterology", "123456", 380.0, "Mon-Fri 9 AM - 6 PM", "D006"));
        doctorList.add(new Doctor("Dr. James Martinez", "General Surgery", "123456", 450.0, "Mon-Tue 8 AM - 4 PM", "D007"));
        doctorList.add(new Doctor("Dr. Karen Lee", "Ophthalmology", "123456", 270.0, "Thu-Fri 9 AM - 3 PM", "D008"));
        doctorList.add(new Doctor("Dr. Robert Wilson", "Psychiatry", "123456", 320.0, "Mon-Wed 8 AM - 2 PM", "D009"));
        doctorList.add(new Doctor("Dr. Patricia Taylor", "Dentistry", "123456", 180.0, "Mon-Fri 10 AM - 6 PM", "D010"));
    }
    public doctorlist(LinkedList<Doctor> doctors) {
        this.doctorList = doctors != null ? doctors : new LinkedList<>();
    }

    // Add a doctor to the list
    public void addDoctor(Doctor d) {
        doctorList.add(d);
    }

    // Remove a doctor from the list by doctor ID
    public void removeDoctorByID(String doctorID) {
        doctorList.removeIf(doctor -> doctor.getDoctorID().equals(doctorID));
    }

    // Get the full doctor list
    public LinkedList<Doctor> getDoctorList() {
        return doctorList;
    }

    // Display all doctors' details
    public void displayDoctors() {
        if (doctorList.isEmpty()) {
            System.out.println("No doctors available.");
        } else {
            for (Doctor doctor : doctorList) {
                System.out.println("Doctor ID: " + doctor.getDoctorID());
                System.out.println("Name: " + doctor.getName());
                System.out.println("Specialization: " + doctor.getSpecialization());
                System.out.println("Consultation Fee: " + doctor.getConsultationFee());
                System.out.println("Availability: " + doctor.getAvailability());
                System.out.println("Schedule: " + doctor.getSchedule());
                System.out.println("-----------------------------------------");
            }
        }
    }

    // A method to check if a doctor exists by their ID
    public boolean doctorExists(String doctorID) {
        for (Doctor doctor : doctorList) {
            if (doctor.getDoctorID().equals(doctorID)) {
                return true;
            }
        }
        return false;
    }
    public Doctor findDoctorById(String doctorID) {
        for (Doctor doctor : doctorList) {
            if (doctor.getDoctorID().equals(doctorID)) {
                return doctor;
            }
        }
        return null; // Returns null if no doctor with the given ID is found
    }

}
