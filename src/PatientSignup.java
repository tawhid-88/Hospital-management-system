import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PatientSignup extends JFrame {
    private PatientList patientList;

    public PatientSignup(PatientList patientList) {
        this.patientList = patientList;

        setTitle("Patient Signup");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Create form fields for patient information
        JPanel panel = new JPanel(new GridLayout(8, 2));
        JTextField nameField = new JTextField();
        JTextField usernameField = new JTextField();
        JTextField passwordField = new JPasswordField();
        JTextField ageField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField phoneField = new JTextField();

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Username(Must Start with 'PAT' and be of 7 CHAR:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Age:"));
        panel.add(ageField);
        panel.add(new JLabel("Address:"));
        panel.add(addressField);
        panel.add(new JLabel("Gender:"));
        panel.add(genderField);
        panel.add(new JLabel("Phone Number:"));
        panel.add(phoneField);

        JButton saveButton = new JButton("Save");
        panel.add(new JLabel());  // Spacer
        panel.add(saveButton);

        add(panel);
        setVisible(true);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Check that all fields are filled
                if (nameField.getText().isEmpty() || passwordField.getText().isEmpty() || usernameField.getText().isEmpty() ||
                        ageField.getText().isEmpty() || addressField.getText().isEmpty() ||
                        genderField.getText().isEmpty() || phoneField.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(PatientSignup.this, "Please fill all fields.");
                    return;
                }
                String username = usernameField.getText();
                ;
                Boolean patientexist = false;
                for (Patient patient : patientList.getPatientList()) {
                    if (patient.getUsername().equals(username)) {
                        patientexist = true;
                        break;

                    }


                }
                if (!patientexist) {
                    if (usernameField.getText().length() >= 7) {
                        if (usernameField.getText().charAt(0) == 'P' && usernameField.getText().charAt(1) == 'A' && usernameField.getText().charAt(2) == 'T' && usernameField.getText().length() >= 7) {

                            try {
                                int age = Integer.parseInt(ageField.getText());

                                // Create a new Patient object
                                Patient newPatient = new Patient(
                                        nameField.getText(),
                                        usernameField.getText(),
                                        passwordField.getText(),
                                        Integer.parseInt(ageField.getText()),
                                        addressField.getText(),
                                        genderField.getText(),
                                        phoneField.getText()
                                );

                                // Add new patient to the PatientList
                                patientList.addPatient(newPatient);
                                JOptionPane.showMessageDialog(PatientSignup.this, "Signup successful. Login to continue.");

                                dispose();  // Close the signup window
                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(PatientSignup.this, "Invalid age. Please enter a number.");
                            }
                        }
                    }else if (usernameField.getText().charAt(0) == 'P' && usernameField.getText().charAt(1) == 'A' && usernameField.getText().charAt(2) == 'T' && usernameField.getText().length() >= 7) {
                        JOptionPane.showMessageDialog(null, "Please follow username format!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Please follow username format!");
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "Username Exists!");
                }
            }
        });
    }
}
