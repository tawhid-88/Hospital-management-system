import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

public class PharmacistLogin extends JFrame {
    private LinkedList<String> impendingPrescriptions;
    private Pharmacy pharmacy;

    public PharmacistLogin(Pharmacy pharmacy) {
        this.pharmacy = pharmacy;
        impendingPrescriptions = new LinkedList<>(); // Populate this with pending prescriptions

        setTitle("Pharmacist Dashboard");
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        BackgroundPanel backgroundPanel = new BackgroundPanel("C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\PharmacistPortal.png");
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
        centerLowerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        // Button to view impending prescriptions
        JButton viewPrescriptionsButton = createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\ViewImpendingPrescriptionButton.png");
        viewPrescriptionsButton.addActionListener(e -> viewImpendingPrescriptions());
        JButton addMedicineToPharmacy=createStyledButton("","C:\\progrmming files of intellij JAva\\hospital management with filter\\hosp manage improved 69.0\\src\\PharmacistAddMedicineButton.png");
        addMedicineToPharmacy.addActionListener(e -> AddMedicineToPharmacy());
        centerUpperPanel.add(viewPrescriptionsButton);
        centerLowerPanel.add(addMedicineToPharmacy);

        // Layout setup
        backgroundPanel.add(centerUpperPanel);
        backgroundPanel.add(centerLowerPanel);
        JPanel emptyBottomPanel = new JPanel();
        emptyBottomPanel.setOpaque(false); // Make it transparent
        backgroundPanel.add(emptyBottomPanel);

        add(backgroundPanel);
        setVisible(true);
    }

    private void viewImpendingPrescriptions() {
        JFrame prescriptionsFrame = new JFrame("Impending Prescriptions");
        prescriptionsFrame.setSize(400, 300);
        prescriptionsFrame.setLocationRelativeTo(null);

        JPanel prescriptionPanel = new JPanel();
        prescriptionPanel.setLayout(new BoxLayout(prescriptionPanel, BoxLayout.Y_AXIS));

        for (String prescription : impendingPrescriptions) {
            JPanel prescriptionBox = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JLabel label = new JLabel(prescription);
            JButton soldButton = new JButton("Sold");

            soldButton.addActionListener(e -> {
                impendingPrescriptions.remove(prescription);
                prescriptionPanel.remove(prescriptionBox);
                prescriptionsFrame.revalidate();
                prescriptionsFrame.repaint();
            });

            prescriptionBox.add(label);
            prescriptionBox.add(soldButton);
            prescriptionPanel.add(prescriptionBox);
        }

        prescriptionsFrame.add(new JScrollPane(prescriptionPanel));
        prescriptionsFrame.setVisible(true);
    }
    private void AddMedicineToPharmacy(){
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField powerField = new JTextField();
        JTextField purposeField = new JTextField();


        JPanel addPanel = new JPanel(new GridLayout(6, 2));
        addPanel.add(new JLabel("Medicine Name:"));
        addPanel.add(nameField);

        addPanel.add(new JLabel("Medicine Price:"));
        addPanel.add(priceField);
        addPanel.add(new JLabel("Power:"));
        addPanel.add(powerField);
        addPanel.add(new JLabel("Purpose:"));
        addPanel.add(purposeField);

        int result = JOptionPane.showConfirmDialog(null, addPanel,
                "Enter Medicine Details", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Medicine newMedicine = new Medicine(
                    nameField.getText(),

                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(powerField.getText()),
                    purposeField.getText()
            );
            pharmacy.addMedicine(newMedicine);
            JOptionPane.showMessageDialog(null, "New Medicine added.");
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
