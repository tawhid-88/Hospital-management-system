import java.util.LinkedList;

public class ServiceList {
    public static LinkedList<ServicesProvided> serviceList = new LinkedList<>();

    public ServiceList() {
        serviceList.add(new ServicesProvided("CBC, ESR", 400));
        serviceList.add(new ServicesProvided("Haemoglobin (Hb)", 200));
        serviceList.add(new ServicesProvided("ESR", 200));
        serviceList.add(new ServicesProvided("TC of RBC", 200));
        serviceList.add(new ServicesProvided("TC of WBC", 200));
        serviceList.add(new ServicesProvided("Platelets Count (TPC)", 300));
        serviceList.add(new ServicesProvided("TC, DC, Hb%, ESR", 300));
        serviceList.add(new ServicesProvided("HCT/PCV", 250));
        serviceList.add(new ServicesProvided("MCH", 200));
        serviceList.add(new ServicesProvided("MCHC", 200));
        serviceList.add(new ServicesProvided("MCV", 200));
        serviceList.add(new ServicesProvided("Circulating Eosinophil Count (CE Count)", 300));
        serviceList.add(new ServicesProvided("Reticulocyte Count", 300));
        serviceList.add(new ServicesProvided("Bleeding Time (BT)", 200));
        serviceList.add(new ServicesProvided("Clotting Time (CT)", 200));
        serviceList.add(new ServicesProvided("Malarial Parasite (MP)", 200));
        serviceList.add(new ServicesProvided("Blood Film (PBF)", 300));
        serviceList.add(new ServicesProvided("Fasting Plasma glucose (FPG/FBS)", 150));
        serviceList.add(new ServicesProvided("Random Plasma glucose (RPG/RBS)", 150));
        serviceList.add(new ServicesProvided("Plasma glucose 2 hrs ABF/Lunch/Dinner/75gm Glucose", 150));
        serviceList.add(new ServicesProvided("Postprandial Plasma glucose (PPBS)", 150));
        serviceList.add(new ServicesProvided("HbA1c", 1000));
        serviceList.add(new ServicesProvided("Glucose Tolerance Test (GTT/OGTT-3 Sample)", 480));
        serviceList.add(new ServicesProvided("Kidney Function Tests-KFT (Creat., Urea, BUN, Uric Acid, Calcium)", 2000));
        serviceList.add(new ServicesProvided("BUN", 400));
        serviceList.add(new ServicesProvided("Serum Creatinine", 400));
        serviceList.add(new ServicesProvided("Urea", 400));
        serviceList.add(new ServicesProvided("Serum Uric Acid", 400));
        serviceList.add(new ServicesProvided("Serum Calcium", 400));
        serviceList.add(new ServicesProvided("Liver Function Test-LFT (Bilirubin, ALT, AST, ALP)", 2000));
        serviceList.add(new ServicesProvided("Bilirubin (Total)", 250));
        serviceList.add(new ServicesProvided("Bilirubin (D/I)", 500));
        serviceList.add(new ServicesProvided("ALT (SGPT)", 400));
        serviceList.add(new ServicesProvided("AST (SGOT)", 400));
        serviceList.add(new ServicesProvided("Alkaline phosphatase (ALP)", 400));
        serviceList.add(new ServicesProvided("Total Protein", 500));
        serviceList.add(new ServicesProvided("Serum Albumin", 400));
        serviceList.add(new ServicesProvided("Globulin", 700));
        serviceList.add(new ServicesProvided("AG Ratio", 1000));
        serviceList.add(new ServicesProvided("LDH", 1000));
        serviceList.add(new ServicesProvided("GGT (Gama GT)", 1000));
        serviceList.add(new ServicesProvided("Total Acid Phosphatase", 800));
        serviceList.add(new ServicesProvided("Pancreatic Amylase", 1000));
        serviceList.add(new ServicesProvided("Lipase", 1000));
        serviceList.add(new ServicesProvided("Lipid Profile (Cholesterol, HDL, LDL, TG, Chol/HDL Ratio)", 1600));
        serviceList.add(new ServicesProvided("Cholesterol (Total)", 300));
        serviceList.add(new ServicesProvided("HDL - Cholesterol", 300));
        serviceList.add(new ServicesProvided("LDL - Cholesterol", 300));
        serviceList.add(new ServicesProvided("Triglycerides (TG)", 300));
        serviceList.add(new ServicesProvided("Serum Inorganic Phosphate (PO4)", 450));
    }
    public ServiceList(LinkedList<ServicesProvided> services) {
        this.serviceList = services != null ? services : new LinkedList<>();
    }

    // Add a new service to the list
    public void addService(String serviceName, double price) {
        ServicesProvided service = new ServicesProvided(serviceName, price);
        serviceList.add(service);
    }

    // Remove a service by its name
    public void removeServiceByName(String serviceName) {
        serviceList.removeIf(service -> service.getServiceName().equals(serviceName));
    }

    // Check if a service exists by name
    public boolean serviceExists(String serviceName) {
        for (ServicesProvided service : serviceList) {
            if (service.getServiceName().equals(serviceName)) {
                return true;
            }
        }
        return false;
    }

    // Display all the services provided
    public void displayServices() {
        if (serviceList.isEmpty()) {
            System.out.println("No services available.");
        } else {
            for (ServicesProvided service : serviceList) {
                System.out.println("Service: " + service.getServiceName() + ", Price: " + service.getPrice());
            }
        }
    }

    // Get the list of all services
    public LinkedList<ServicesProvided> getServiceList() {
        return serviceList;
    }
}
