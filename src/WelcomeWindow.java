import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import java.awt.*;

import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.*;


public class WelcomeWindow extends JFrame {
    private doctorlist docList;
    private ServiceList serviceList;
    private PatientList patientList;
    private Pharmacy pharmacy;
    PharmacistList pharmacistList;
    private ContactList contactList;


    private JPanel createDoctorBox(Doctor doctor) {
        JPanel doctorBox = new JPanel();
        doctorBox.setLayout(new BoxLayout(doctorBox, BoxLayout.Y_AXIS));
        doctorBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        doctorBox.setBackground(new Color(245, 245, 245));
        doctorBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        doctorBox.add(new JLabel("<html><b>Name:</b> " + doctor.getName() + "</html>"));
        doctorBox.add(Box.createVerticalStrut(5));
        doctorBox.add(new JLabel("<html><b>Specialization:</b> " + doctor.getSpecialization() + "</html>"));
        doctorBox.add(Box.createVerticalStrut(5));
        doctorBox.add(new JLabel("<html><b>Consultation Fee:</b> $" + doctor.getConsultationFee() + "</html>"));
        doctorBox.add(Box.createVerticalStrut(5));
        doctorBox.add(new JLabel("<html><b>Availability:</b> " + doctor.getAvailability() + "</html>"));
        doctorBox.add(Box.createVerticalStrut(5));
        doctorBox.add(new JLabel("<html><b>Doctor ID:</b> " + doctor.getDoctorID() + "</html>"));

        return doctorBox;
    }

    /**
     * Helper method to create a panel displaying service information.
     */


    public WelcomeWindow() {

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setTitle("Welcome to Hospital Management System");
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Initialize doctor list, service list, patient list, and pharmacy
        docList = new doctorlist(PullDataFromFile.loadDoctors());
        serviceList = new ServiceList(PullDataFromFile.loadServices());
        patientList = new PatientList(PullDataFromFile.loadPatients());
        pharmacy = new Pharmacy(PullDataFromFile.loadMedicines());
        pharmacistList = new PharmacistList(PullDataFromFile.loadPharmacists());
        contactList = new ContactList(PullDataFromFile.loadCentres());

        // Set the content pane to a custom panel that displays the background image
        setContentPane(new BackgroundPanel("C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\WelcomeWindow.png"));
        getContentPane().setLayout(new BorderLayout());

        // Main panel divided into two halves (left and right)
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setOpaque(false);

        // Left panel
        JPanel leftPanel = new JPanel();
        leftPanel.setOpaque(false);

        // Right panel with GridBagLayout to center the button panel
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setOpaque(false);

        // Add left and right panels to the main panel
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        // Add the main panel to the content pane
        getContentPane().add(mainPanel, BorderLayout.CENTER);

        // Button Panel for different options with vertical alignment
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        // Adjust button size and gap
        Dimension buttonSize = new Dimension(200, 70); // Larger buttons
        int gap = 20; // Standard gap between buttons

        // Create a custom font for the buttons
        Font buttonFont = new Font("Arial", Font.PLAIN, 16); // Arial font, size 16

        // Define colors
        Color buttonBackgroundColor = Color.decode("#5271ff"); // Button background color
        Color buttonTextColor = new Color(173, 216, 230); // Light blue text color

        // Create buttons and set their properties
        StadiumButton listDoctorsButton = new StadiumButton("Our Doctors");
        listDoctorsButton.setPreferredSize(buttonSize);
        listDoctorsButton.setMaximumSize(buttonSize);
        listDoctorsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        listDoctorsButton.setFont(buttonFont);
        listDoctorsButton.setBackground(buttonBackgroundColor);
        listDoctorsButton.setForeground(buttonTextColor);
        listDoctorsButton.setOpaque(false);
        listDoctorsButton.setBorderPainted(false);
        listDoctorsButton.addActionListener(e -> openDoctorListWindow());

        StadiumButton servicesButton = new StadiumButton("View Services");
        servicesButton.setPreferredSize(buttonSize);
        servicesButton.setMaximumSize(buttonSize);
        servicesButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        servicesButton.setFont(buttonFont);
        servicesButton.setBackground(buttonBackgroundColor);
        servicesButton.setForeground(buttonTextColor);
        servicesButton.setOpaque(false);
        servicesButton.setBorderPainted(false);
        servicesButton.addActionListener(e -> openServicesWindow());

        StadiumButton signupButton = new StadiumButton("Patient Signup");
        signupButton.setPreferredSize(buttonSize);
        signupButton.setMaximumSize(buttonSize);
        signupButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        signupButton.setFont(buttonFont);
        signupButton.setBackground(buttonBackgroundColor);
        signupButton.setForeground(buttonTextColor);
        signupButton.setOpaque(false);
        signupButton.setBorderPainted(false);
        signupButton.addActionListener(e -> new PatientSignup(patientList));

        StadiumButton loginButton = new StadiumButton("Login");
        loginButton.setPreferredSize(buttonSize);
        loginButton.setMaximumSize(buttonSize);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setFont(buttonFont);
        loginButton.setBackground(buttonBackgroundColor);
        loginButton.setForeground(buttonTextColor);
        loginButton.setOpaque(false);
        loginButton.setBorderPainted(false);
        loginButton.addActionListener(e -> openLoginSelectionWindow());

        StadiumButton pharmacyButton = new StadiumButton("Pharmacy");
        pharmacyButton.setPreferredSize(buttonSize);
        pharmacyButton.setMaximumSize(buttonSize);
        pharmacyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        pharmacyButton.setFont(buttonFont);
        pharmacyButton.setBackground(buttonBackgroundColor);
        pharmacyButton.setForeground(buttonTextColor);
        pharmacyButton.setOpaque(false);
        pharmacyButton.setBorderPainted(false);
        pharmacyButton.addActionListener(e -> openPharmacyWindow());

        StadiumButton contactButton = new StadiumButton("Contact");
        contactButton.setPreferredSize(buttonSize);
        contactButton.setMaximumSize(buttonSize);
        contactButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        contactButton.setFont(buttonFont);
        contactButton.setBackground(buttonBackgroundColor);
        contactButton.setForeground(buttonTextColor);
        contactButton.setOpaque(false);
        contactButton.setBorderPainted(false);
        contactButton.addActionListener(e -> openContactWindow());

        // Add buttons to the button panel with gaps
        buttonPanel.add(Box.createVerticalGlue()); // Centers buttons vertically
        buttonPanel.add(listDoctorsButton);
        buttonPanel.add(Box.createVerticalStrut(gap));
        buttonPanel.add(servicesButton);
        buttonPanel.add(Box.createVerticalStrut(gap));
        buttonPanel.add(signupButton);
        buttonPanel.add(Box.createVerticalStrut(gap));
        buttonPanel.add(loginButton);
        buttonPanel.add(Box.createVerticalStrut(gap));
        buttonPanel.add(contactButton);
        buttonPanel.add(Box.createVerticalStrut(gap));
        buttonPanel.add(pharmacyButton);
        buttonPanel.add(Box.createVerticalGlue());

        // Center the button panel in the right half
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;

        rightPanel.add(buttonPanel, gbc);

        // Window listener to save data before exit
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // Perform saving of data before closing the window
                saveDataBeforeExit();
                System.exit(0); // Close the application
            }
        });


        setVisible(true);
    }


    private void saveDataBeforeExit() {
        // Save all data to respective files using PullDataFromFile
        PullDataFromFile.saveDoctors(docList.getDoctorList());
        PullDataFromFile.saveServices(serviceList.getServiceList());
        PullDataFromFile.savePatients(patientList.getPatientList());
        PullDataFromFile.saveMedicines(pharmacy.getMedicines());
        PullDataFromFile.savePharmacists(pharmacistList.getPharmacists());
        System.out.println("All data saved successfully.");
    }


    private JPanel createServiceBox(ServicesProvided service) {
        JPanel serviceBox = new JPanel();
        serviceBox.setLayout(new BoxLayout(serviceBox, BoxLayout.Y_AXIS));
        serviceBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        serviceBox.setBackground(new Color(245, 245, 245));
        serviceBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        serviceBox.add(new JLabel("<html><b>Service Name:</b> " + service.getServiceName() + "</html>"));
        serviceBox.add(Box.createVerticalStrut(5));
        serviceBox.add(new JLabel("<html><b>Price:</b> $" + service.getPrice() + "</html>"));

        return serviceBox;
    }


    /**
     * Helper method to display a list of services in the given panel.
     */
    private void displayServices(List<ServicesProvided> services, JPanel panel) {
        for (ServicesProvided service : services) {
            JPanel serviceBox = createServiceBox(service);
            panel.add(serviceBox);
            panel.add(Box.createVerticalStrut(10)); // Add space between services
        }
    }


    // Method to open a new window showing a list of doctors
    private void openDoctorListWindow() {
        JFrame doctorListFrame = new JFrame("Our Doctors");
        doctorListFrame.setSize(800, 600);
        doctorListFrame.setLocationRelativeTo(null);
        doctorListFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        doctorListFrame.setLayout(new BorderLayout());

        // Top panel for search and filter functionality
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.setBackground(new Color(220, 220, 220));

        // Search bar
        JTextField searchBar = new JTextField();
        searchBar.setFont(new Font("Arial", Font.PLAIN, 16));
        searchBar.setToolTipText("Search by name or specialization...");
        topPanel.add(searchBar, BorderLayout.CENTER);

        // Specialization filter
        JComboBox<String> specializationComboBox = new JComboBox<>();
        specializationComboBox.setFont(new Font("Arial", Font.PLAIN, 16));
        specializationComboBox.addItem("All Specializations");
        populateSpecializations(specializationComboBox);
        topPanel.add(specializationComboBox, BorderLayout.EAST);

        // Scroll pane for doctor listings
        JPanel doctorPanel = new JPanel();
        doctorPanel.setLayout(new BoxLayout(doctorPanel, BoxLayout.Y_AXIS));
        doctorPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(doctorPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Initial population of doctors
        displayDoctors(docList.getDoctorList(), doctorPanel);

        // Adding components to the frame
        doctorListFrame.add(topPanel, BorderLayout.NORTH);
        doctorListFrame.add(scrollPane, BorderLayout.CENTER);

        // DocumentListener for dynamic search
        searchBar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filterDoctors();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filterDoctors();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filterDoctors();
            }

            private void filterDoctors() {
                String query = searchBar.getText().trim().toLowerCase();
                String selectedSpecialization = (String) specializationComboBox.getSelectedItem();

                List<Doctor> filteredDoctors = new ArrayList<>();

                for (Doctor doctor : docList.getDoctorList()) {
                    boolean matchesSearch = doctor.getName().toLowerCase().contains(query) ||
                            doctor.getSpecialization().toLowerCase().contains(query);
                    boolean matchesSpecialization = selectedSpecialization.equals("All Specializations") ||
                            doctor.getSpecialization().equalsIgnoreCase(selectedSpecialization);

                    if (matchesSearch && matchesSpecialization) {
                        filteredDoctors.add(doctor);
                    }
                }

                // Update the doctor panel
                doctorPanel.removeAll();

                if (filteredDoctors.isEmpty()) {
                    JLabel notFoundLabel = new JLabel("No doctors found matching the search criteria.");
                    notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                    notFoundLabel.setForeground(Color.RED);
                    notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    doctorPanel.add(notFoundLabel);
                } else {
                    displayDoctors(filteredDoctors, doctorPanel);
                }

                doctorPanel.revalidate();
                doctorPanel.repaint();
            }
        });

        // ActionListener for specialization filter
        specializationComboBox.addActionListener(e -> {
            // Trigger the search filter when specialization changes
            // This ensures that the doctor list updates based on the new filter
            // even if the search bar is not empty
            // For example, if the user has typed a query, changing the specialization will re-filter the list
            // based on both the current search query and the new specialization
            // Similarly, if the search bar is empty, it will display all doctors with the selected specialization
            // without needing to re-type anything
            // Essentially, the same filtering logic is applied
            // Thus, we can reuse the DocumentListener's filterDoctors() method by programmatically
            // triggering a DocumentEvent or extracting the filtering logic into a separate method
            // For simplicity, we'll extract the filtering logic into a separate method
            // and call it from both the DocumentListener and the ActionListener

            // Find the current search query
            String query = searchBar.getText().trim().toLowerCase();
            String selectedSpecialization = (String) specializationComboBox.getSelectedItem();

            List<Doctor> filteredDoctors = new ArrayList<>();

            for (Doctor doctor : docList.getDoctorList()) {
                boolean matchesSearch = doctor.getName().toLowerCase().contains(query) ||
                        doctor.getSpecialization().toLowerCase().contains(query);
                boolean matchesSpecialization = selectedSpecialization.equals("All Specializations") ||
                        doctor.getSpecialization().equalsIgnoreCase(selectedSpecialization);

                if (matchesSearch && matchesSpecialization) {
                    filteredDoctors.add(doctor);
                }
            }

            // Update the doctor panel
            doctorPanel.removeAll();

            if (filteredDoctors.isEmpty()) {
                JLabel notFoundLabel = new JLabel("No doctors found matching the search criteria.");
                notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                notFoundLabel.setForeground(Color.RED);
                notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                doctorPanel.add(notFoundLabel);
            } else {
                displayDoctors(filteredDoctors, doctorPanel);
            }

            doctorPanel.revalidate();
            doctorPanel.repaint();
        });

        doctorListFrame.setVisible(true);
    }

    /**
     * Performs the search for doctors based on the query and updates the doctor panel.
     */
    private void performDoctorSearch(String query, JPanel doctorPanel) {
        doctorPanel.removeAll();

        if (query.isEmpty()) {
            for (Doctor doctor : docList.getDoctorList()) {
                JPanel doctorBox = createDoctorBox(doctor);
                doctorPanel.add(doctorBox);
                doctorPanel.add(Box.createVerticalStrut(10));
            }
        } else {
            boolean found = false;
            for (Doctor doctor : docList.getDoctorList()) {
                if (doctor.getName().toLowerCase().contains(query.toLowerCase()) ||
                        doctor.getSpecialization().toLowerCase().contains(query.toLowerCase())) {
                    JPanel doctorBox = createDoctorBox(doctor);
                    doctorPanel.add(doctorBox);
                    doctorPanel.add(Box.createVerticalStrut(10));
                    found = true;
                }
            }
            if (!found) {
                doctorPanel.add(new JLabel("No doctors found matching the search criteria."));
            }
        }

        doctorPanel.revalidate();
        doctorPanel.repaint();
    }

    // Method to open the login selection window
    private void openLoginSelectionWindow() {
        String id = JOptionPane.showInputDialog("Enter Username/ID:");
        String Password = JOptionPane.showInputDialog("Enter Password:");
        if (id.length() >= 7) {
            if (id.charAt(0) == 'A' && id.charAt(1) == 'D' && id.charAt(2) == 'M') {
                new AdminLogin(id,Password,docList, serviceList, pharmacistList, contactList);
            }
            else if (id.charAt(0) == 'P' && id.charAt(1) == 'A' && id.charAt(2) == 'T') {

                for (Patient patient : patientList.getPatientList()) {
                    if (patient.getUsername().equals(id) && patient.getPassword().equals(Password)) {
                        new PatientLogin(patientList, docList, serviceList, patient);
                        return;
                    } else {
                        JOptionPane.showMessageDialog(this, "Incorrect name or password. Please try again.");
                    }
                }
            }
            else if (id.charAt(0) == 'D' && id.charAt(1) == 'O' && id.charAt(2) == 'C') {
            Doctor selectedDoctor = docList.findDoctorById(id);
            if (selectedDoctor != null && selectedDoctor.getPassword().equals(Password)) {
                new DoctorLogin(selectedDoctor);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid ID or password.");
            }
        } else if (id.charAt(0) == 'P' && id.charAt(1) == 'H' && id.charAt(2) == 'A' && id.charAt(2) == 'R') {
            Pharmacist pharmacist = validatePharmacist(id, Password);
            if (pharmacist != null) {
                new PharmacistLogin(pharmacy);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid ID or password.");
            }
        }
            else {
                 JOptionPane.showMessageDialog(this, "Invalid ID or password.");
            }
    }
        else {
            JOptionPane.showMessageDialog(this, "Invalid ID length.");
        }
    }







    private Pharmacist validatePharmacist(String id, String password) {
        for (Pharmacist pharmacist : pharmacistList.getPharmacists()) {
            if (pharmacist.getId().equals(id) && pharmacist.getPassword().equals(password)) {
                return pharmacist; // Return the pharmacist if credentials match
            }
        }
        return null; // Return null if no match is found
    }


    private void openServicesWindow() {
        JFrame servicesFrame = new JFrame("Services Provided");
        servicesFrame.setSize(800, 600);
        servicesFrame.setLocationRelativeTo(null);
        servicesFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        servicesFrame.setLayout(new BorderLayout());

        // Top panel for search functionality
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.setBackground(new Color(220, 220, 220));

        // Search bar
        JTextField searchBar = new JTextField();
        searchBar.setFont(new Font("Arial", Font.PLAIN, 16));
        searchBar.setToolTipText("Search by service name...");
        topPanel.add(searchBar, BorderLayout.CENTER);

        // Scroll pane for service listings
        JPanel servicePanel = new JPanel();
        servicePanel.setLayout(new BoxLayout(servicePanel, BoxLayout.Y_AXIS));
        servicePanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(servicePanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Initial population of services
        displayServices(serviceList.getServiceList(), servicePanel);

        // Adding components to the frame
        servicesFrame.add(topPanel, BorderLayout.NORTH);
        servicesFrame.add(scrollPane, BorderLayout.CENTER);

        // Implementing Auto-Suggestions
        JPopupMenu suggestionPopup = new JPopupMenu();
        suggestionPopup.setFocusable(false);

        JList<String> suggestionList = new JList<>();
        suggestionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        suggestionList.setFont(new Font("Arial", Font.PLAIN, 14));
        suggestionPopup.add(new JScrollPane(suggestionList));

        // Listener for search bar input changes
        searchBar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateSuggestions();
                filterServices();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateSuggestions();
                filterServices();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateSuggestions();
                filterServices();
            }

            private void updateSuggestions() {
                String input = searchBar.getText().trim().toLowerCase();
                if (input.isEmpty()) {
                    suggestionPopup.setVisible(false);
                    return;
                }

                List<String> suggestions = new ArrayList<>();
                for (ServicesProvided service : serviceList.getServiceList()) {
                    if (service.getServiceName().toLowerCase().startsWith(input)) {
                        suggestions.add(service.getServiceName());
                    }
                }

                if (suggestions.isEmpty()) {
                    suggestionPopup.setVisible(false);
                } else {
                    suggestionList.setListData(suggestions.toArray(new String[0]));
                    suggestionList.setVisibleRowCount(Math.min(suggestions.size(), 8));

                    try {
                        Rectangle caret = searchBar.modelToView(searchBar.getCaretPosition());
                        Point location = new Point(caret.x, caret.y + caret.height);
                        SwingUtilities.convertPointToScreen(location, searchBar);
                        suggestionPopup.setPreferredSize(new Dimension(searchBar.getWidth(), suggestionList.getFixedCellHeight() * suggestionList.getVisibleRowCount()));
                        suggestionPopup.show(searchBar, 0, searchBar.getHeight());
                    } catch (BadLocationException ex) {
                        ex.printStackTrace();
                    }
                }
            }

            private void filterServices() {
                String query = searchBar.getText().trim().toLowerCase();

                List<ServicesProvided> filteredServices = new ArrayList<>();

                for (ServicesProvided service : serviceList.getServiceList()) {
                    if (service.getServiceName().toLowerCase().contains(query)) {
                        filteredServices.add(service);
                    }
                }

                // Update the service panel
                servicePanel.removeAll();

                if (filteredServices.isEmpty()) {
                    JLabel notFoundLabel = new JLabel("No services found matching the search criteria.");
                    notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                    notFoundLabel.setForeground(Color.RED);
                    notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    servicePanel.add(notFoundLabel);
                } else {
                    displayServices(filteredServices, servicePanel);
                }

                servicePanel.revalidate();
                servicePanel.repaint();
            }
        });

        // Listener for suggestion selection
        suggestionList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Double-click to select
                    String selectedValue = suggestionList.getSelectedValue();
                    if (selectedValue != null) {
                        searchBar.setText(selectedValue);
                        suggestionPopup.setVisible(false);
                        filterServices();
                    }
                }
            }

            private void filterServices() {
                String query = searchBar.getText().trim().toLowerCase();

                List<ServicesProvided> filteredServices = new ArrayList<>();

                for (ServicesProvided service : serviceList.getServiceList()) {
                    if (service.getServiceName().toLowerCase().contains(query)) {
                        filteredServices.add(service);
                    }
                }

                // Update the service panel
                servicePanel.removeAll();

                if (filteredServices.isEmpty()) {
                    JLabel notFoundLabel = new JLabel("No services found matching the search criteria.");
                    notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                    notFoundLabel.setForeground(Color.RED);
                    notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    servicePanel.add(notFoundLabel);
                } else {
                    displayServices(filteredServices, servicePanel);
                }

                servicePanel.revalidate();
                servicePanel.repaint();
            }
        });

        // Key listener for Enter key in search bar
        searchBar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    String query = searchBar.getText().trim().toLowerCase();
                    filterServices();
                    suggestionPopup.setVisible(false);
                }
            }

            private void filterServices() {
                String query = searchBar.getText().trim().toLowerCase();

                List<ServicesProvided> filteredServices = new ArrayList<>();

                for (ServicesProvided service : serviceList.getServiceList()) {
                    if (service.getServiceName().toLowerCase().contains(query)) {
                        filteredServices.add(service);
                    }
                }

                // Update the service panel
                servicePanel.removeAll();

                if (filteredServices.isEmpty()) {
                    JLabel notFoundLabel = new JLabel("No services found matching the search criteria.");
                    notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                    notFoundLabel.setForeground(Color.RED);
                    notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    servicePanel.add(notFoundLabel);
                } else {
                    displayServices(filteredServices, servicePanel);
                }

                servicePanel.revalidate();
                servicePanel.repaint();
            }
        });

        servicesFrame.setVisible(true);
    }


    private void populateSpecializations(JComboBox<String> comboBox) {
        Set<String> specializations = new HashSet<>();
        for (Doctor doctor : docList.getDoctorList()) {
            specializations.add(doctor.getSpecialization());
        }

        List<String> sortedSpecializations = new ArrayList<>(specializations);
        Collections.sort(sortedSpecializations);

        for (String spec : sortedSpecializations) {
            comboBox.addItem(spec);
        }
    }

    /**
     * Helper method to display a list of doctors in the given panel.
     */
    private void displayDoctors(List<Doctor> doctors, JPanel panel) {
        for (Doctor doctor : doctors) {
            JPanel doctorBox = createDoctorBox(doctor);
            panel.add(doctorBox);
            panel.add(Box.createVerticalStrut(10)); // Add space between doctors
        }
    }


    private void openPharmacyWindow() {
        JFrame pharmacyFrame = new JFrame("Pharmacy");
        pharmacyFrame.setSize(800, 600);
        pharmacyFrame.setLocationRelativeTo(null);
        pharmacyFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pharmacyFrame.setLayout(new BorderLayout());

        // Top panel for search functionality
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.setBackground(new Color(220, 220, 220));

        // Search bar
        JTextField searchBar = new JTextField();
        searchBar.setFont(new Font("Arial", Font.PLAIN, 16));
        searchBar.setToolTipText("Search by medicine name...");
        topPanel.add(searchBar, BorderLayout.CENTER);

        // Purpose filter
        JComboBox<String> purposeComboBox = new JComboBox<>();
        purposeComboBox.setFont(new Font("Arial", Font.PLAIN, 16));
        purposeComboBox.addItem("All Purposes");
        populatePurposes(purposeComboBox);
        topPanel.add(purposeComboBox, BorderLayout.EAST);

        // Scroll pane for medicine listings
        JPanel medicinePanel = new JPanel();
        medicinePanel.setLayout(new BoxLayout(medicinePanel, BoxLayout.Y_AXIS));
        medicinePanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(medicinePanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Initial population of medicines
        displayMedicines(pharmacy.getMedicines(), medicinePanel);

        // Adding components to the frame
        pharmacyFrame.add(topPanel, BorderLayout.NORTH);
        pharmacyFrame.add(scrollPane, BorderLayout.CENTER);

        // Implementing Auto-Suggestions
        JPopupMenu suggestionPopup = new JPopupMenu();
        suggestionPopup.setFocusable(false);

        JList<String> suggestionList = new JList<>();
        suggestionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        suggestionList.setFont(new Font("Arial", Font.PLAIN, 14));
        suggestionPopup.add(new JScrollPane(suggestionList));

        // Listener for search bar input changes
        searchBar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateSuggestions();
                filterMedicines();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateSuggestions();
                filterMedicines();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateSuggestions();
                filterMedicines();
            }

            private void updateSuggestions() {
                String input = searchBar.getText().trim().toLowerCase();
                if (input.isEmpty()) {
                    suggestionPopup.setVisible(false);
                    return;
                }

                List<String> suggestions = new ArrayList<>();
                for (Medicine medicine : pharmacy.getMedicines()) {
                    if (medicine.getName().toLowerCase().startsWith(input)) {
                        suggestions.add(medicine.getName());
                    }
                }

                if (suggestions.isEmpty()) {
                    suggestionPopup.setVisible(false);
                } else {
                    suggestionList.setListData(suggestions.toArray(new String[0]));
                    suggestionList.setVisibleRowCount(Math.min(suggestions.size(), 8));

                    try {
                        Rectangle caret = searchBar.modelToView(searchBar.getCaretPosition());
                        Point location = new Point(caret.x, caret.y + caret.height);
                        SwingUtilities.convertPointToScreen(location, searchBar);
                        suggestionPopup.setPreferredSize(new Dimension(searchBar.getWidth(), suggestionList.getFixedCellHeight() * suggestionList.getVisibleRowCount()));
                        suggestionPopup.show(searchBar, 0, searchBar.getHeight());
                    } catch (BadLocationException ex) {
                        ex.printStackTrace();
                    }
                }
            }

            private void filterMedicines() {
                String query = searchBar.getText().trim().toLowerCase();
                String selectedPurpose = (String) purposeComboBox.getSelectedItem();

                List<Medicine> filteredMedicines = new ArrayList<>();

                for (Medicine medicine : pharmacy.getMedicines()) {
                    boolean matchesSearch = medicine.getName().toLowerCase().contains(query);
                    boolean matchesPurpose = selectedPurpose.equals("All Purposes") ||
                            medicine.getPurpose().equalsIgnoreCase(selectedPurpose);

                    if (matchesSearch && matchesPurpose) {
                        filteredMedicines.add(medicine);
                    }
                }

                // Update the medicine panel
                medicinePanel.removeAll();

                if (filteredMedicines.isEmpty()) {
                    JLabel notFoundLabel = new JLabel("No medicines found matching the search criteria.");
                    notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                    notFoundLabel.setForeground(Color.RED);
                    notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    medicinePanel.add(notFoundLabel);
                } else {
                    displayMedicines(filteredMedicines, medicinePanel);
                }

                medicinePanel.revalidate();
                medicinePanel.repaint();
            }
        });

        // Listener for suggestion selection
        suggestionList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Double-click to select
                    String selectedValue = suggestionList.getSelectedValue();
                    if (selectedValue != null) {
                        searchBar.setText(selectedValue);
                        suggestionPopup.setVisible(false);
                        filterMedicines();
                    }
                }
            }

            private void filterMedicines() {
                String query = searchBar.getText().trim().toLowerCase();
                String selectedPurpose = (String) purposeComboBox.getSelectedItem();

                List<Medicine> filteredMedicines = new ArrayList<>();

                for (Medicine medicine : pharmacy.getMedicines()) {
                    boolean matchesSearch = medicine.getName().toLowerCase().contains(query);
                    boolean matchesPurpose = selectedPurpose.equals("All Purposes") ||
                            medicine.getPurpose().equalsIgnoreCase(selectedPurpose);

                    if (matchesSearch && matchesPurpose) {
                        filteredMedicines.add(medicine);
                    }
                }

                // Update the medicine panel
                medicinePanel.removeAll();

                if (filteredMedicines.isEmpty()) {
                    JLabel notFoundLabel = new JLabel("No medicines found matching the search criteria.");
                    notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                    notFoundLabel.setForeground(Color.RED);
                    notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    medicinePanel.add(notFoundLabel);
                } else {
                    displayMedicines(filteredMedicines, medicinePanel);
                }

                medicinePanel.revalidate();
                medicinePanel.repaint();
            }
        });

        // Key listener for Enter key in search bar
        searchBar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    String query = searchBar.getText().trim().toLowerCase();
                    filterMedicines();
                    suggestionPopup.setVisible(false);
                }
            }

            private void filterMedicines() {
                String query = searchBar.getText().trim().toLowerCase();
                String selectedPurpose = (String) purposeComboBox.getSelectedItem();

                List<Medicine> filteredMedicines = new ArrayList<>();

                for (Medicine medicine : pharmacy.getMedicines()) {
                    boolean matchesSearch = medicine.getName().toLowerCase().contains(query);
                    boolean matchesPurpose = selectedPurpose.equals("All Purposes") ||
                            medicine.getPurpose().equalsIgnoreCase(selectedPurpose);

                    if (matchesSearch && matchesPurpose) {
                        filteredMedicines.add(medicine);
                    }
                }

                // Update the medicine panel
                medicinePanel.removeAll();

                if (filteredMedicines.isEmpty()) {
                    JLabel notFoundLabel = new JLabel("No medicines found matching the search criteria.");
                    notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                    notFoundLabel.setForeground(Color.RED);
                    notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    medicinePanel.add(notFoundLabel);
                } else {
                    displayMedicines(filteredMedicines, medicinePanel);
                }

                medicinePanel.revalidate();
                medicinePanel.repaint();
            }
        });

        // ActionListener for purpose filter
        purposeComboBox.addActionListener(e -> {
            String query = searchBar.getText().trim().toLowerCase();
            String selectedPurpose = (String) purposeComboBox.getSelectedItem();

            List<Medicine> filteredMedicines = new ArrayList<>();

            for (Medicine medicine : pharmacy.getMedicines()) {
                boolean matchesSearch = medicine.getName().toLowerCase().contains(query);
                boolean matchesPurpose = selectedPurpose.equals("All Purposes") ||
                        medicine.getPurpose().equalsIgnoreCase(selectedPurpose);

                if (matchesSearch && matchesPurpose) {
                    filteredMedicines.add(medicine);
                }
            }

            // Update the medicine panel
            medicinePanel.removeAll();

            if (filteredMedicines.isEmpty()) {
                JLabel notFoundLabel = new JLabel("No medicines found matching the search criteria.");
                notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                notFoundLabel.setForeground(Color.RED);
                notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                medicinePanel.add(notFoundLabel);
            } else {
                displayMedicines(filteredMedicines, medicinePanel);
            }

            medicinePanel.revalidate();
            medicinePanel.repaint();
        });

        pharmacyFrame.setVisible(true);
    }

    private void openContactWindow() {
        int count = 0;
        JFrame contactFrame = new JFrame("Contact");
        contactFrame.setSize(400, 300);
        contactFrame.setLocationRelativeTo(null);

        JPanel contactPanel = new JPanel();
        contactPanel.setLayout(new BoxLayout(contactPanel, BoxLayout.Y_AXIS));
        JComboBox<String> filterbox = new JComboBox<>();
        filterbox.addItem("All");
        for (Centre centre : contactList.getCentresList()) {
            for (int i = 0; i < filterbox.getItemCount(); i++) {
                if (filterbox.getItemAt(i).equals(centre.getArea())) {
                    count++;
                }
            }
            if (count == 0) {
                filterbox.addItem(centre.getArea());

            }
        }

        for (Centre centre : contactList.getCentresList()) {
            JPanel centrePanel = new JPanel();
            centrePanel.setLayout(new BoxLayout(centrePanel, BoxLayout.Y_AXIS));
            centrePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            centrePanel.setPreferredSize(new Dimension(550, 100));
            centrePanel.add(new JLabel("Area: " + centre.getArea()));
            centrePanel.add(new JLabel("Phone: " + centre.getNumber()));
            centrePanel.add(new JLabel("Address: " + centre.getAddress()));
            centrePanel.add(new JLabel("Mail: " + centre.getEmail()));
            contactPanel.add(centrePanel);
        }
        // Add a search bar (JTextField) to the right of the frame
        JPanel searchfield = new JPanel();
        JTextField searchBar = new JTextField();
        searchBar.setPreferredSize(new Dimension(300, 40));
        searchfield.add(searchBar);

        // Add a search button (JButton) next to the search bar
        JButton searchButton = new JButton("Search");
        searchfield.add(searchButton);
        contactFrame.add(searchfield, BorderLayout.NORTH);

        // Add action listener to the search button
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JPanel searchPanel = new JPanel();
                searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.Y_AXIS));
                searchPanel.setBackground(Color.WHITE);
                String searchQuery = searchBar.getText().trim();
                JFrame searchResultsFrame = new JFrame("Search Results");
                searchResultsFrame.setSize(400, 300);
                searchResultsFrame.setLayout(new BoxLayout(searchResultsFrame.getContentPane(), BoxLayout.Y_AXIS));


                searchResultsFrame.setVisible(true);

                // Filter doctors by name
                for (Centre centre : contactList.getCentresList()) {
                    if (centre.getArea().toLowerCase().contains(searchQuery.toLowerCase())) {
                        JPanel centreBox = new JPanel();
                        centreBox.setLayout(new BoxLayout(centreBox, BoxLayout.Y_AXIS));
                        centreBox.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                        centreBox.setPreferredSize(new Dimension(550, 150));

                        centreBox.add(new JLabel("Area: " + centre.getArea()));
                        centreBox.add(new JLabel("Phone: " + centre.getNumber()));
                        centreBox.add(new JLabel("Address: " + centre.getAddress()));
                        centreBox.add(new JLabel("Mail: " + centre.getEmail()));

                        searchPanel.add(centreBox);
                        JScrollPane searchPane = new JScrollPane(searchPanel);
                        searchResultsFrame.add(searchPane);
                        searchResultsFrame.setVisible(true);


                    }
                }

                // Create the "Search Results" frame

            }
        });
        filterbox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JPanel filterPanel = new JPanel();
                filterPanel.setLayout(new BoxLayout(filterPanel, BoxLayout.Y_AXIS));
                filterPanel.setBackground(Color.WHITE);
                for (Centre centre : contactList.getCentresList()) {
                    JFrame filterframe = new JFrame("Filtered Medicines");
                    filterframe.setSize(600, 400);
                    filterframe.setLocationRelativeTo(null);
                    filterframe.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                    if (filterbox.getSelectedItem().equals(centre.getArea())) {
                        JPanel centreBox = new JPanel();
                        centreBox.setLayout(new BoxLayout(centreBox, BoxLayout.Y_AXIS));
                        centreBox.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                        centreBox.setPreferredSize(new Dimension(550, 150));

                        centreBox.add(new JLabel("Area: " + centre.getArea()));
                        centreBox.add(new JLabel("Phone: " + centre.getNumber()));
                        centreBox.add(new JLabel("Address: " + centre.getAddress()));
                        centreBox.add(new JLabel("Mail: " + centre.getEmail()));
                        filterPanel.add(centreBox);
                        JScrollPane filterPane = new JScrollPane(filterPanel);
                        filterframe.add(filterPane);
                        filterframe.setVisible(true);

                    }
                }

            }
        });


        contactFrame.add(new JScrollPane(contactPanel));
        contactFrame.setVisible(true);
        contactFrame.add(filterbox, BorderLayout.EAST);
    }


    /**
     * Helper method to create a panel displaying medicine information.
     */
    private JPanel createMedicineBox(Medicine medicine) {
        JPanel medicineBox = new JPanel();
        medicineBox.setLayout(new BoxLayout(medicineBox, BoxLayout.Y_AXIS));
        medicineBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        medicineBox.setBackground(new Color(245, 245, 245));
        medicineBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        medicineBox.add(new JLabel("<html><b>Name:</b> " + medicine.getName() + "</html>"));
        medicineBox.add(Box.createVerticalStrut(5));
        medicineBox.add(new JLabel("<html><b>Price:</b> $" + medicine.getPrice() + "</html>"));
        medicineBox.add(Box.createVerticalStrut(5));
        medicineBox.add(new JLabel("<html><b>Power:</b> " + medicine.getPower() + " mg</html>"));
        medicineBox.add(Box.createVerticalStrut(5));
        medicineBox.add(new JLabel("<html><b>Purpose:</b> " + medicine.getPurpose() + "</html>"));

        return medicineBox;
    }

    /**
     * Helper method to display a list of medicines in the given panel.
     */
    private void displayMedicines(List<Medicine> medicines, JPanel panel) {
        for (Medicine medicine : medicines) {
            JPanel medicineBox = createMedicineBox(medicine);
            panel.add(medicineBox);
            panel.add(Box.createVerticalStrut(10)); // Add space between medicines
        }
    }

    /**
     * Helper method to populate the purpose JComboBox with unique purposes.
     */
    private void populatePurposes(JComboBox<String> comboBox) {
        Set<String> purposes = new HashSet<>();
        for (Medicine medicine : pharmacy.getMedicines()) {
            purposes.add(medicine.getPurpose());
        }

        List<String> sortedPurposes = new ArrayList<>(purposes);
        Collections.sort(sortedPurposes);

        for (String purpose : sortedPurposes) {
            comboBox.addItem(purpose);
        }
    }

    /**
     * Helper method to filter and display medicines based on the search query and selected purpose.
     */
    private void filterAndDisplayMedicines(String query, String selectedPurpose, JPanel medicinePanel) {
        List<Medicine> filteredMedicines = new ArrayList<>();

        for (Medicine medicine : pharmacy.getMedicines()) {
            boolean matchesSearch = medicine.getName().toLowerCase().contains(query);
            boolean matchesPurpose = selectedPurpose.equals("All Purposes") ||
                    medicine.getPurpose().equalsIgnoreCase(selectedPurpose);

            if (matchesSearch && matchesPurpose) {
                filteredMedicines.add(medicine);
            }
        }

        // Update the medicine panel
        medicinePanel.removeAll();

        if (filteredMedicines.isEmpty()) {
            JLabel notFoundLabel = new JLabel("No medicines found matching the search criteria.");
            notFoundLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            notFoundLabel.setForeground(Color.RED);
            notFoundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            medicinePanel.add(notFoundLabel);
        } else {
            displayMedicines(filteredMedicines, medicinePanel);
        }

        medicinePanel.revalidate();
        medicinePanel.repaint();
    }




}