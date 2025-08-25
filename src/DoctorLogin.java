import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

public class DoctorLogin extends JFrame {
    private Doctor doctor;
    private JComboBox<Patient> patientComboBox;
    private JTextArea patientInfoArea;

    public DoctorLogin(Doctor doctor) {
        this.doctor = doctor;

        setTitle("Doctor Dashboard");
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Create the background panel with the image path
        BackgroundPanel backgroundPanel = new BackgroundPanel("C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\DoctorPortal.png");
        backgroundPanel.setLayout(new GridLayout(4, 1));

        // Create and add the welcome message

        JPanel emptyTopPanel = new JPanel();
        emptyTopPanel.setOpaque(false); // Make it transparent
        backgroundPanel.add(emptyTopPanel);


        // Center panel with buttons
        JPanel centerUpperPanel = new JPanel();
        centerUpperPanel.setOpaque(false);
        centerUpperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JPanel centerLowerPanel = new JPanel();
        centerLowerPanel.setOpaque(false);
        centerLowerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20));

        JButton viewPatientsButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\ViewPatientsButton.png");
        JButton addMedicineButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\DoctorsAddMedicineButton.png");
        JButton addSymptomButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\AddSymptomsButton.png");
        JButton addFollowUpDateButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\AddFollowUpButton.png");
        JButton viewScheduleButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\ViewScheduleButton.png");

        centerUpperPanel.add(viewPatientsButton);
        centerUpperPanel.add(addMedicineButton);
        centerUpperPanel.add(addSymptomButton);
        centerLowerPanel.add(addFollowUpDateButton);
        centerLowerPanel.add(viewScheduleButton);

        backgroundPanel.add(centerUpperPanel);
        backgroundPanel.add(centerLowerPanel);
        JPanel emptyBottomPanel = new JPanel();
        emptyBottomPanel.setOpaque(false); // Make it transparent
        backgroundPanel.add(emptyBottomPanel);
        add(backgroundPanel);
        setVisible(true);


        // Action Listeners for each button
        viewPatientsButton.addActionListener(e -> openViewPatientsWindow());
        addMedicineButton.addActionListener(e -> openAddMedicineWindow());
        addSymptomButton.addActionListener(e -> openAddSymptomWindow());
        addFollowUpDateButton.addActionListener(e -> openAddFollowUpDateWindow());
        viewScheduleButton.addActionListener(e -> openViewScheduleWindow());
    }

    private void openViewPatientsWindow() {
        JFrame viewPatientsFrame = new JFrame("Assigned Patients");
        viewPatientsFrame.setSize(400, 400);
        viewPatientsFrame.setLocationRelativeTo(null);
        viewPatientsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel patientsPanel = new JPanel();
        patientsPanel.setLayout(new BoxLayout(patientsPanel, BoxLayout.Y_AXIS));

        JComboBox<Patient> patientComboBox = new JComboBox<>(doctor.getPatients().toArray(new Patient[0]));
        patientComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        patientsPanel.add(new JLabel("Select Patient:"));
        patientsPanel.add(patientComboBox);

        JTextArea patientDetailsArea = new JTextArea(10, 30);
        patientDetailsArea.setEditable(false);
        patientsPanel.add(new JScrollPane(patientDetailsArea));

        // Action listener to display patient details when a patient is selected
        patientComboBox.addActionListener(e -> {
            Patient selectedPatient = (Patient) patientComboBox.getSelectedItem();
            if (selectedPatient != null) {
                StringBuilder details = new StringBuilder();
                details.append("Name: ").append(selectedPatient.getName()).append("\n");
                details.append("Age: ").append(selectedPatient.getAge()).append("\n");
                details.append("Gender: ").append(selectedPatient.getGender()).append("\n");
                details.append("Phone: ").append(selectedPatient.getPhoneNumber()).append("\n");
                details.append("Address: ").append(selectedPatient.getAddress()).append("\n\n");

                // Display medications
                details.append("Medicines currently prescribed: ");
                if (selectedPatient.getAssignedMedicines().isEmpty()) {
                    details.append("none\n");
                } else {
                    for (String medicine : selectedPatient.getAssignedMedicines()) {
                        details.append(medicine).append(", ");
                    }
                    details.setLength(details.length() - 2); // Remove trailing comma and space
                    details.append("\n");
                }

                // Display symptoms
                details.append("Symptoms recorded: ");
                if (selectedPatient.getSymptoms().isEmpty()) {
                    details.append("none\n");
                } else {
                    for (String symptom : selectedPatient.getSymptoms()) {
                        details.append(symptom).append(", ");
                    }
                    details.setLength(details.length() - 2); // Remove trailing comma and space
                    details.append("\n");
                }

                patientDetailsArea.setText(details.toString());
            }
        });

        // Select the first patient to show their information by default
        if (patientComboBox.getItemCount() > 0) {
            patientComboBox.setSelectedIndex(0); // This triggers the action listener
        }

        viewPatientsFrame.add(patientsPanel);
        viewPatientsFrame.setVisible(true);
    }

    private void updatePatientInfo() {
        Patient selectedPatient = (Patient) patientComboBox.getSelectedItem();
        if (selectedPatient != null) {
            patientInfoArea.setText("Name: " + selectedPatient.getName() +
                    "\nAge: " + selectedPatient.getAge() +
                    "\nGender: " + selectedPatient.getGender() +
                    "\nPhone: " + selectedPatient.getPhoneNumber() +
                    "\nAddress: " + selectedPatient.getAddress());
        }
    }


    private void openAddSymptomWindow() {
        JFrame addSymptomFrame = new JFrame("Add Symptom to Patient");
        addSymptomFrame.setSize(400, 200);
        addSymptomFrame.setLocationRelativeTo(null);
        addSymptomFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2));
        JComboBox<Patient> patientComboBox = new JComboBox<>(doctor.getPatients().toArray(new Patient[0]));
        JTextField symptomField = new JTextField();

        panel.add(new JLabel("Select Patient:"));
        panel.add(patientComboBox);
        panel.add(new JLabel("Symptom:"));
        panel.add(symptomField);

        JButton addButton = new JButton("Add");
        panel.add(addButton);

        addButton.addActionListener(e -> {
            Patient selectedPatient = (Patient) patientComboBox.getSelectedItem();
            String symptom = symptomField.getText();
            if (selectedPatient != null && !symptom.isEmpty()) {
                doctor.addSymptomToPatient(selectedPatient, symptom);
                JOptionPane.showMessageDialog(addSymptomFrame, "Symptom added to patient.");
                selectedPatient.addSymptom(symptom);
                addSymptomFrame.dispose();
            } else {
                JOptionPane.showMessageDialog(addSymptomFrame, "Please fill in all fields.");
            }
        });

        addSymptomFrame.add(panel);
        addSymptomFrame.setVisible(true);
    }

    private void openAddFollowUpDateWindow() {
        JFrame addFollowUpDateFrame = new JFrame("Add Follow-up Visit Date");
        addFollowUpDateFrame.setSize(400, 200);
        addFollowUpDateFrame.setLocationRelativeTo(null);
        addFollowUpDateFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2));
        JComboBox<Patient> patientComboBox = new JComboBox<>(doctor.getPatients().toArray(new Patient[0]));
        JTextField followUpDateField = new JTextField();

        panel.add(new JLabel("Select Patient:"));
        panel.add(patientComboBox);
        panel.add(new JLabel("Follow-up Date:"));
        panel.add(followUpDateField);

        JButton addButton = new JButton("Add");
        panel.add(addButton);

        addButton.addActionListener(e -> {
            Patient selectedPatient = (Patient) patientComboBox.getSelectedItem();
            String followUpDate = followUpDateField.getText();
            if (selectedPatient != null && !followUpDate.isEmpty()) {
                doctor.addFollowUpVisitDateToPatient(selectedPatient, followUpDate);
                JOptionPane.showMessageDialog(addFollowUpDateFrame, "Follow-up visit date added to patient.");
                selectedPatient.addFollowUpVisitDate(followUpDate);
                addFollowUpDateFrame.dispose();
            } else {
                JOptionPane.showMessageDialog(addFollowUpDateFrame, "Please fill in all fields.");
            }
        });

        addFollowUpDateFrame.add(panel);
        addFollowUpDateFrame.setVisible(true);
    }

    // Method to open a window displaying the doctor's schedule
    private void openViewScheduleWindow() {
        JFrame scheduleFrame = new JFrame("Doctor's Schedule");
        scheduleFrame.setSize(400, 300);
        scheduleFrame.setLocationRelativeTo(null);
        scheduleFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel schedulePanel = new JPanel();
        schedulePanel.setLayout(new BoxLayout(schedulePanel, BoxLayout.Y_AXIS));

        LinkedList<String> schedule = doctor.getSchedule();

        if (schedule.isEmpty()) {
            schedulePanel.add(new JLabel("No scheduled appointments."));
        } else {
            for (String appointment : schedule) {
                schedulePanel.add(new JLabel(appointment));
            }
        }

        JScrollPane scrollPane = new JScrollPane(schedulePanel);
        scheduleFrame.add(scrollPane);
        scheduleFrame.setVisible(true);
    }
    private void openAddMedicineWindow() {
        JFrame addMedicineFrame = new JFrame("Add Medicine to Patient");
        addMedicineFrame.setSize(400, 200);
        addMedicineFrame.setLocationRelativeTo(null);
        addMedicineFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2));
        JComboBox<Patient> patientComboBox = new JComboBox<>(doctor.getPatients().toArray(new Patient[0]));
        JTextField medicineField = new JTextField();

        panel.add(new JLabel("Select Patient:"));
        panel.add(patientComboBox);
        panel.add(new JLabel("Medicine:"));
        panel.add(medicineField);

        JButton addButton = new JButton("Add");
        panel.add(addButton);

        addButton.addActionListener(e -> {
            Patient selectedPatient = (Patient) patientComboBox.getSelectedItem();
            String medicine = medicineField.getText();
            if (selectedPatient != null && !medicine.isEmpty()) {
                doctor.addMedicineToPatient(selectedPatient, medicine);
                JOptionPane.showMessageDialog(addMedicineFrame, "Medicine added to patient.");
                selectedPatient.addAssignedMedicine(medicine);
                addMedicineFrame.dispose();
            } else {
                JOptionPane.showMessageDialog(addMedicineFrame, "Please fill in all fields.");
            }
        });

        addMedicineFrame.add(panel);
        addMedicineFrame.setVisible(true);
    }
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

}
