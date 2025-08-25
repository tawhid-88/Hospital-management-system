import javax.imageio.ImageIO;
import javax.print.Doc;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class AdminLogin extends JFrame {
    private doctorlist docList;
    private ServiceList serviceList;
    private PharmacistList pharmacistList;
    private Admin admin;
    private ContactList contactList;
    private String username;
    private String password;

    public AdminLogin(String id,String Password,doctorlist docList, ServiceList serviceList, PharmacistList pharmacistList,ContactList contactList) {
        this.docList = docList;
        this.serviceList = serviceList;
        this.pharmacistList = pharmacistList;
        this.contactList=contactList;
        this.admin = new Admin(docList, serviceList,pharmacistList);
        this.username = id;
        this.password = Password;

            if (admin.checkCredentials(username, password)) {
                dispose();
                openAdminPanel();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials.");
            }
        }




    private void openAdminPanel() {
        JFrame adminFrame = new JFrame("Admin Panel");
        adminFrame.setSize(1000, 800);
        adminFrame.setLocationRelativeTo(null);
        adminFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // Background panel setup (ensure the image path is correct)
        JPanel backgroundPanel = new BackgroundPanel("C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\AdminPortal.png");
        backgroundPanel.setLayout(new GridLayout(4, 1)); // Divide into 4 horizontal sections

        // 1st Section: Empty
        JPanel emptyTopPanel = new JPanel();
        emptyTopPanel.setOpaque(false); // Make it transparent
        backgroundPanel.add(emptyTopPanel);

        // 2nd Section: Three buttons centered horizontally
        JPanel centerUpperPanel = new JPanel();
        centerUpperPanel.setOpaque(false);
        centerUpperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JPanel centerLowerPanel = new JPanel();
        centerLowerPanel.setOpaque(false);
        centerLowerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JButton viewDoctorsButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\DoctorsListButton.png");
        JButton addDoctorButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\AddDoctorButton.png");
        JButton deleteDoctorButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\DeleteDoctorButton.png");
        JButton viewServicesButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\ServiceListButton.png");
        JButton addServiceButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\AddServiceButton.png");
        JButton deleteServiceButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\DeleteServiceButton.png");
        JButton addPharmacistButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\AddPharmacistButton.png");
        JButton deletePharmacistButton= createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\DeletePharmacistButton.png");
        JButton addCentreButton=createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\AddCenterButton.png");
        JButton deleteCentreButton=createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\DeleteCenterButton.png");// New button for adding pharmacists

        centerUpperPanel.add(viewDoctorsButton);
        centerUpperPanel.add(addDoctorButton);
        centerUpperPanel.add(deleteDoctorButton);
        centerUpperPanel.add(viewServicesButton);
        centerUpperPanel.add(addServiceButton);
        backgroundPanel.add(centerUpperPanel);
        centerLowerPanel.add(deleteServiceButton);
        centerLowerPanel.add(addPharmacistButton);
        centerLowerPanel.add(deletePharmacistButton);
        centerLowerPanel.add(addCentreButton);
        centerLowerPanel.add(deleteCentreButton);
        backgroundPanel.add(centerLowerPanel);// Add the new button to the panel

        JPanel emptyBottomPanel = new JPanel();
        emptyBottomPanel.setOpaque(false); // Make it transparent
        backgroundPanel.add(emptyBottomPanel);
        adminFrame.add(backgroundPanel);



        viewDoctorsButton.addActionListener(e -> openDoctorListWindow());

        addDoctorButton.addActionListener(e -> addDoctorDialog());

        deleteDoctorButton.addActionListener(e -> deleteDoctorDialog());

        viewServicesButton.addActionListener(e -> openServiceListWindow());

        addServiceButton.addActionListener(e -> addServiceDialog());

        deleteServiceButton.addActionListener(e -> deleteServiceDialog());

        // Action listener for the Add Pharmacist button
        addPharmacistButton.addActionListener(e -> addPharmacistDialog());
        deletePharmacistButton.addActionListener(e -> deletePharmacistDialog());
        addCentreButton.addActionListener(e -> addCentreDialog());
        deleteCentreButton.addActionListener(e -> deleteCentreDialog());

        adminFrame.setVisible(true);
    }

    private void openDoctorListWindow() {
        JFrame doctorListFrame = new JFrame("List of Doctors");
        doctorListFrame.setSize(600, 400);
        doctorListFrame.setLocationRelativeTo(null);
        doctorListFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel doctorPanel = new JPanel();
        doctorPanel.setLayout(new BoxLayout(doctorPanel, BoxLayout.Y_AXIS));
        doctorPanel.setBackground(Color.WHITE);

        for (Doctor doctor : docList.getDoctorList()) {
            JPanel doctorBox = new JPanel();
            doctorBox.setLayout(new BoxLayout(doctorBox, BoxLayout.Y_AXIS));
            doctorBox.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            doctorBox.setPreferredSize(new Dimension(550, 150));

            doctorBox.add(new JLabel("Name: " + doctor.getName()));
            doctorBox.add(new JLabel("Specialization: " + doctor.getSpecialization()));
            doctorBox.add(new JLabel("Consultation Fee: $" + doctor.getConsultationFee()));
            doctorBox.add(new JLabel("Availability: " + doctor.getAvailability()));
            doctorBox.add(new JLabel("Doctor ID: " + doctor.getDoctorID()));
            doctorBox.add(new JLabel("Schedule: " + doctor.getSchedule()));

            doctorPanel.add(doctorBox);
        }

        JScrollPane scrollPane = new JScrollPane(doctorPanel);
        doctorListFrame.add(scrollPane);

        doctorListFrame.setVisible(true);
    }

    private void openServiceListWindow() {
        JFrame servicesFrame = new JFrame("Services Provided");
        servicesFrame.setSize(600, 400);
        servicesFrame.setLocationRelativeTo(null);
        servicesFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel servicesPanel = new JPanel();
        servicesPanel.setLayout(new BoxLayout(servicesPanel, BoxLayout.Y_AXIS));
        servicesPanel.setBackground(Color.WHITE);

        for (ServicesProvided service : serviceList.getServiceList()) {
            JPanel serviceBox = new JPanel();
            serviceBox.setLayout(new BoxLayout(serviceBox, BoxLayout.Y_AXIS));
            serviceBox.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            serviceBox.setPreferredSize(new Dimension(550, 100));

            serviceBox.add(new JLabel("Service Name: " + service.getServiceName()));
            serviceBox.add(new JLabel("Price: $" + service.getPrice()));

            servicesPanel.add(serviceBox);
        }

        JScrollPane scrollPane = new JScrollPane(servicesPanel);
        servicesFrame.add(scrollPane);

        servicesFrame.setVisible(true);
    }

    private void addDoctorDialog() {
        JTextField nameField = new JTextField();
        JTextField specializationField = new JTextField();
        JTextField feeField = new JTextField();
        JTextField availabilityField = new JTextField();
        JTextField idField = new JTextField();
        JTextField passField = new JTextField();

        JPanel addPanel = new JPanel(new GridLayout(6, 2));
        addPanel.add(new JLabel("Doctor Name:"));
        addPanel.add(nameField);
        addPanel.add(new JLabel("Specialization:"));
        addPanel.add(specializationField);
        addPanel.add(new JLabel("Password:"));
        addPanel.add(passField);
        addPanel.add(new JLabel("Consultation Fee:"));
        addPanel.add(feeField);
        addPanel.add(new JLabel("Availability:"));
        addPanel.add(availabilityField);
        addPanel.add(new JLabel("Doctor ID(MUST START WITH 'DOC' AND BE OF 7 CHAR):"));
        addPanel.add(idField);

        int result = JOptionPane.showConfirmDialog(null, addPanel,
                "Enter Doctor Details", JOptionPane.OK_CANCEL_OPTION);
        String id = idField.getText();
        Boolean selectedDoctor = docList.doctorExists(id);
        if (!selectedDoctor) {
            if(idField.getText().length()>=7) {
                if (result == JOptionPane.OK_OPTION && idField.getText().charAt(0) == 'D' && idField.getText().charAt(1) == 'O' && idField.getText().charAt(2) == 'C' && idField.getText().length() >= 7) {
                    Doctor newDoctor = new Doctor(
                            nameField.getText(),
                            specializationField.getText(),
                            passField.getText(),
                            Double.parseDouble(feeField.getText()),
                            availabilityField.getText(),
                            idField.getText()
                    );
                    admin.addDoctor(newDoctor);
                    JOptionPane.showMessageDialog(null, "New doctor added.");
                } else if (idField.getText().charAt(0) != 'D' || idField.getText().charAt(1) != 'O' || idField.getText().charAt(2) != 'C' || idField.getText().length() < 7) {
                    JOptionPane.showMessageDialog(null, "Please follow id format!");
                } else {
                    JOptionPane.showMessageDialog(null, "Please follow id format!");
                }
            }
        }
        else{
            JOptionPane.showMessageDialog(null, "Doctor Id Exists!");
        }
    }

    private void deleteDoctorDialog() {
        String doctorID = JOptionPane.showInputDialog("Enter Doctor ID to delete:");
        if (docList.doctorExists(doctorID)) {
            admin.removeDoctor(doctorID);
            JOptionPane.showMessageDialog(null, "Doctor deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "Doctor ID not found.");
        }
    }

    private void addServiceDialog() {
        JTextField serviceNameField = new JTextField();
        JTextField priceField = new JTextField();

        JPanel addServicePanel = new JPanel(new GridLayout(2, 2));
        addServicePanel.add(new JLabel("Service Name:"));
        addServicePanel.add(serviceNameField);
        addServicePanel.add(new JLabel("Price:"));
        addServicePanel.add(priceField);

        int result = JOptionPane.showConfirmDialog(null, addServicePanel,
                "Enter Service Details", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            ServicesProvided newService = new ServicesProvided(
                    serviceNameField.getText(),
                    Double.parseDouble(priceField.getText())
            );
            admin.addService(newService);
            JOptionPane.showMessageDialog(null, "New service added.");
        }
    }

    private void deleteServiceDialog() {
        String serviceName = JOptionPane.showInputDialog("Enter Service Name to delete:");
        if (serviceList.serviceExists(serviceName)) {
            serviceList.removeServiceByName(serviceName);
            JOptionPane.showMessageDialog(null, "Service deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "Service not found.");
        }
    }

    private void addPharmacistDialog() {
        JTextField nameField = new JTextField();
        JTextField idField = new JTextField();
        JTextField passwordField = new JTextField();

        JPanel addPharmacistPanel = new JPanel(new GridLayout(3, 2));
        addPharmacistPanel.add(new JLabel("Pharmacist Name:"));
        addPharmacistPanel.add(nameField);
        addPharmacistPanel.add(new JLabel("Pharmacist ID(MUST START WITH 'PHAR' and must be of 7 CHAR):"));
        addPharmacistPanel.add(idField);
        addPharmacistPanel.add(new JLabel("Password:"));
        addPharmacistPanel.add(passwordField);

        int result = JOptionPane.showConfirmDialog(null, addPharmacistPanel,
                "Enter Pharmacist Details", JOptionPane.OK_CANCEL_OPTION);
        String pharmacistID = JOptionPane.showInputDialog("Enter Pharmacist ID:");
        Boolean pharmacist = pharmacistList.pharmacistExists(pharmacistID);
        if (!pharmacist) {

            if (idField.getText().length() >= 7) {
                if (result == JOptionPane.OK_OPTION && idField.getText().charAt(0) == 'P' && idField.getText().charAt(1) == 'H' && idField.getText().charAt(2) == 'A' && idField.getText().charAt(2) == 'R' && idField.getText().length() >= 7) {
                    Pharmacist newPharmacist = new Pharmacist(
                            nameField.getText(),
                            idField.getText(),
                            passwordField.getText()
                    );
                    pharmacistList.getPharmacists().add(newPharmacist);
                    JOptionPane.showMessageDialog(null, "New pharmacist added.");
                } else if (idField.getText().charAt(0) == 'P' && idField.getText().charAt(1) == 'H' && idField.getText().charAt(2) == 'A' && idField.getText().charAt(2) == 'R' && idField.getText().length() >= 7) {
                    JOptionPane.showMessageDialog(null, "Please follow id format!");
                } else {
                    JOptionPane.showMessageDialog(null, "Please follow id format!");
                }
            }
            else{
                JOptionPane.showMessageDialog(null, "Pharmacist Id Exists!");
            }
        }

    }
    private void deletePharmacistDialog() {
        String pharmacistID = JOptionPane.showInputDialog("Enter Pharmacist ID to delete:");
        if (pharmacistList.pharmacistExists(pharmacistID)) {
            admin.removePharmacist(pharmacistID);
            JOptionPane.showMessageDialog(null, "Pharmacist deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "Pharmacist ID not found.");
        }
    }
    private void addCentreDialog(){
        JTextField areaField = new JTextField();
        JTextField numberField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField emailField = new JTextField();


        JPanel addPanel = new JPanel(new GridLayout(6, 2));
        addPanel.add(new JLabel("Area Name:"));
        addPanel.add(areaField);

        addPanel.add(new JLabel("Phone:"));
        addPanel.add(numberField);
        addPanel.add(new JLabel("Address:"));
        addPanel.add(addressField);
        addPanel.add(new JLabel("Email::"));
        addPanel.add(emailField);

        int result = JOptionPane.showConfirmDialog(null, addPanel,
                "Enter Centre Details", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Centre newCentre = new Centre(
                    areaField.getText(),

                    numberField.getText(),
                    addressField.getText(),
                   emailField.getText()
            );
            contactList.addCentre(newCentre);
            JOptionPane.showMessageDialog(null, "New Centre added.");
        }

    }
    private void deleteCentreDialog() {
        String centreMail = JOptionPane.showInputDialog("Enter Centre Mail to delete:");
        if (contactList.centreExists(centreMail)) {
            contactList.removeCentreByMail(centreMail);
            JOptionPane.showMessageDialog(null, "Centre deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "Centre not found.");
        }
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
