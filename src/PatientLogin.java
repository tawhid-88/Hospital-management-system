import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class PatientLogin extends JFrame {
    private PatientList patientList;
    private doctorlist docList;
    private ServiceList serviceList;
    private Patient loggedInPatient;
    private DoctorSlotStorage slotStorage;

    public PatientLogin(PatientList patientList, doctorlist docList, ServiceList serviceList, Patient loggedInPatient) {
        this.patientList = patientList;
        this.docList = docList;
        this.serviceList = serviceList;
        this.loggedInPatient = loggedInPatient;
        this.slotStorage = new DoctorSlotStorage(docList);

        setTitle("Patient Dashboard");
        setSize(1000, 900);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Background panel setup (ensure the image path is correct)
        JPanel backgroundPanel = new BackgroundPanel("C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\Patient Portal.png");
        backgroundPanel.setLayout(new GridLayout(4, 1)); // Divide into 4 horizontal sections

        // 1st Section: Empty
        JPanel emptyTopPanel = new JPanel();
        emptyTopPanel.setOpaque(false); // Make it transparent
        backgroundPanel.add(emptyTopPanel);

        // 2nd Section: Three buttons centered horizontally
        JPanel centerUpperPanel = new JPanel();
        centerUpperPanel.setOpaque(false);
        centerUpperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20)); // Adjust gaps as needed

        JButton bookAppointmentButton = createStyledButton("", "C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\BookAppointmentButton.png");
        JButton viewMedicationsButton = createStyledButton("", "C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\PrescribedMedicationButton.png");
        JButton viewDoctorsButton = createStyledButton("", "C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\AssignedDoctorsButton.png");

        centerUpperPanel.add(bookAppointmentButton);
        centerUpperPanel.add(viewMedicationsButton);
        centerUpperPanel.add(viewDoctorsButton);

        backgroundPanel.add(centerUpperPanel);

        // 3rd Section: Two buttons centered horizontally
        JPanel centerLowerPanel = new JPanel();
        centerLowerPanel.setOpaque(false);
        centerLowerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20)); // Adjust gaps as needed

        JButton bookServiceButton = createStyledButton("", "C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\BookServicesButton.png");
        JButton viewAppointmentsButton = createStyledButton("", "C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\ViewAppointmentButton.png");

        centerLowerPanel.add(bookServiceButton);
        centerLowerPanel.add(viewAppointmentsButton);

        backgroundPanel.add(centerLowerPanel);

        // 4th Section: Empty
        JPanel emptyBottomPanel = new JPanel();
        emptyBottomPanel.setOpaque(false); // Make it transparent
        backgroundPanel.add(emptyBottomPanel);

        add(backgroundPanel);
        setVisible(true);

        // Action listeners for each button
        bookAppointmentButton.addActionListener(e -> openAppointmentBookingWindow());
        viewMedicationsButton.addActionListener(e -> openMedicationsWindow());
        viewDoctorsButton.addActionListener(e -> openDoctorsWindow());
        bookServiceButton.addActionListener(e -> openServiceBookingWindow());
        viewAppointmentsButton.addActionListener(e -> openAppointmentsWindow());
    }

    /**
     * Creates a styled button with the given text and icon.
     *
     * @param text     The text to display on the button.
     * @param iconPath The path to the image icon.
     * @return A styled JButton with an icon.
     */
    private JButton createStyledButton(String text, String iconPath) {
        JButton button = new JButton(text);

        // Remove default button colors
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setOpaque(false);

        // Set font
        button.setFont(new Font("Arial", Font.BOLD, 14));

        // Load and set the icon
        if (iconPath != null && !iconPath.isEmpty()) {
            try {
                ImageIcon icon = new ImageIcon(ImageIO.read(new File(iconPath)));
                // Scale the icon to fit the button
                Image scaledImage = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
                button.setIcon(new ImageIcon(scaledImage));
                // Set icon text gap
                button.setHorizontalTextPosition(SwingConstants.CENTER);
                button.setVerticalTextPosition(SwingConstants.BOTTOM);
            } catch (IOException e) {
                System.out.println("Icon image not found at path: " + iconPath);
            }
        }

        // Ensure the button is square by setting equal width and height
        int buttonSize = 200; // Adjust size as needed
        button.setPreferredSize(new Dimension(buttonSize, buttonSize));

        return button;
    }

    private void openAppointmentBookingWindow() {
        JFrame appointmentFrame = new JFrame("Book Appointment");
        appointmentFrame.setSize(600, 400);
        appointmentFrame.setLocationRelativeTo(null);
        appointmentFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel doctorPanel = new JPanel();
        doctorPanel.setLayout(new BoxLayout(doctorPanel, BoxLayout.Y_AXIS));

        for (Doctor doctor : docList.getDoctorList()) {
            JPanel doctorBox = new JPanel();
            doctorBox.setLayout(new BoxLayout(doctorBox, BoxLayout.Y_AXIS));
            doctorBox.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

            doctorBox.add(new JLabel("Name: " + doctor.getName()));
            doctorBox.add(new JLabel("Specialization: " + doctor.getSpecialization()));
            doctorBox.add(new JLabel("Consultation Fee: $" + doctor.getConsultationFee()));
            doctorBox.add(new JLabel("Availability: " + doctor.getAvailability()));

            JComboBox<String> dayComboBox = new JComboBox<>(getAvailableDays(doctor));
            JComboBox<String> timeSlotComboBox = new JComboBox<>();
            dayComboBox.addActionListener(e -> updateAvailableTimeSlots(doctor, dayComboBox.getSelectedIndex(), timeSlotComboBox));
            doctorBox.add(new JLabel("Select Day:"));
            doctorBox.add(dayComboBox);
            doctorBox.add(new JLabel("Select Time Slot:"));
            doctorBox.add(timeSlotComboBox);

            JButton confirmButton = new JButton("Confirm Appointment");
            confirmButton.addActionListener(e -> {
                int dayIndex = dayComboBox.getSelectedIndex();
                int timeSlotIndex = timeSlotComboBox.getSelectedIndex();
                if (timeSlotIndex >= 0) {
                    String selectedSlot = (String) timeSlotComboBox.getSelectedItem();
                    makeAppointmentWithDoctor(doctor, dayComboBox.getSelectedItem().toString(), selectedSlot);
                    slotStorage.bookSlot(doctor.getDoctorID(), dayIndex, timeSlotIndex);
                    timeSlotComboBox.removeItemAt(timeSlotIndex);
                }
            });
            doctorBox.add(confirmButton);
            doctorPanel.add(doctorBox);
        }

        JScrollPane scrollPane = new JScrollPane(doctorPanel);
        appointmentFrame.add(scrollPane);
        appointmentFrame.setVisible(true);
    }

    private String[] getAvailableDays(Doctor doctor) {
        // Example: Parse "Mon-Fri 9 AM - 5 PM" and return available days (e.g., {"Mon", "Tue", ...})
        return new String[]{"Mon", "Tue", "Wed", "Thu", "Fri"}; // Example only; adjust as needed
    }

    private void updateAvailableTimeSlots(Doctor doctor, int dayIndex, JComboBox<String> timeSlotComboBox) {
        timeSlotComboBox.removeAllItems();
        String[] availableSlots = slotStorage.getAvailableSlots(doctor.getDoctorID(), dayIndex);
        for (String slot : availableSlots) {
            if (slot != null) {
                timeSlotComboBox.addItem(slot);
            }
        }
    }

    private void makeAppointmentWithDoctor(Doctor doctor, String day, String timeSlot) {
        doctor.addSchedule(day + " " + timeSlot + " - Patient: " + loggedInPatient.getName());
        doctor.addPatient(loggedInPatient);
        doctor.updatePatientList();
        loggedInPatient.addAppointment("Appointment with Dr. " + doctor.getName() + " on " + day + " at " + timeSlot);
        JOptionPane.showMessageDialog(this, "Appointment with Dr. " + doctor.getName() + " confirmed for " + day + " at " + timeSlot);
    }

    // Opens a window displaying assigned medications for the patient
    private void openMedicationsWindow() {
        JFrame medicationsFrame = new JFrame("Assigned Medications");
        medicationsFrame.setSize(400, 300);
        medicationsFrame.setLocationRelativeTo(null);
        medicationsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel medicationsPanel = new JPanel();
        medicationsPanel.setLayout(new BoxLayout(medicationsPanel, BoxLayout.Y_AXIS));

        for (String medication : loggedInPatient.getAssignedMedicines()) {
            medicationsPanel.add(new JLabel(medication));
        }

        medicationsFrame.add(medicationsPanel);
        medicationsFrame.setVisible(true);
    }

    // Opens a window displaying doctors assigned to the patient
    private void openDoctorsWindow() {
        JFrame doctorsFrame = new JFrame("Assigned Doctors");
        doctorsFrame.setSize(400, 300);
        doctorsFrame.setLocationRelativeTo(null);
        doctorsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel doctorsPanel = new JPanel();
        doctorsPanel.setLayout(new BoxLayout(doctorsPanel, BoxLayout.Y_AXIS));

        for (String doctorId : loggedInPatient.getAssignedDoctors()) {
            Doctor doctor = docList.findDoctorById(doctorId);
            if (doctor != null) {
                doctorsPanel.add(new JLabel("Name: " + doctor.getName()));
                doctorsPanel.add(new JLabel("Specialization: " + doctor.getSpecialization()));
                doctorsPanel.add(new JLabel("Consultation Fee: $" + doctor.getConsultationFee()));
                doctorsPanel.add(new JLabel("Availability: " + doctor.getAvailability()));
                doctorsPanel.add(new JLabel("Doctor ID: " + doctor.getDoctorID()));
            }
        }

        doctorsFrame.add(doctorsPanel);
        doctorsFrame.setVisible(true);
    }

    // Opens the Service Booking Window
    private void openServiceBookingWindow() {
        JFrame serviceFrame = new JFrame("Book Service");
        serviceFrame.setSize(400, 300);
        serviceFrame.setLocationRelativeTo(null);
        serviceFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel servicePanel = new JPanel();
        servicePanel.setLayout(new BoxLayout(servicePanel, BoxLayout.Y_AXIS));

        for (ServicesProvided service : serviceList.getServiceList()) {
            JPanel serviceBox = new JPanel();
            serviceBox.setLayout(new BoxLayout(serviceBox, BoxLayout.Y_AXIS));
            serviceBox.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

            serviceBox.add(new JLabel("Service: " + service.getServiceName()));
            serviceBox.add(new JLabel("Price: $" + service.getPrice()));

            JButton selectServiceButton = new JButton("Select Service");
            selectServiceButton.addActionListener(e -> {
                loggedInPatient.addAppointment("Service: " + service.getServiceName() + " - Price: $" + service.getPrice());
                JOptionPane.showMessageDialog(this, "Service booked: " + service.getServiceName());
            });

            serviceBox.add(selectServiceButton);
            servicePanel.add(serviceBox);
        }

        JScrollPane scrollPane = new JScrollPane(servicePanel);
        serviceFrame.add(scrollPane);
        serviceFrame.setVisible(true);
    }

    // Opens a window displaying upcoming appointments and booked services
    private void openAppointmentsWindow() {
        JFrame appointmentsFrame = new JFrame("Upcoming Appointments and Services");
        appointmentsFrame.setSize(400, 300);
        appointmentsFrame.setLocationRelativeTo(null);
        appointmentsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel appointmentsPanel = new JPanel();
        appointmentsPanel.setLayout(new BoxLayout(appointmentsPanel, BoxLayout.Y_AXIS));

        // Display each appointment and service in the patient's appointment list
        for (String appointment : loggedInPatient.getAppointments()) {
            appointmentsPanel.add(new JLabel(appointment));
        }

        appointmentsFrame.add(appointmentsPanel);
        appointmentsFrame.setVisible(true);
    }
}
