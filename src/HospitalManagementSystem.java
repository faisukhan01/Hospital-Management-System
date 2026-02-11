import java.util.Scanner;

public class HospitalManagementSystem {
    private PatientManager PatientManager;
    private DoctorManager DoctorManager;
    private AppointmentManager AppointmentManager;
    private Scanner scanner;

    public HospitalManagementSystem() {
        PatientManager = new PatientManager();
        DoctorManager = new DoctorManager();
        AppointmentManager = new AppointmentManager();
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Loading data from files...");
        PatientManager.loadFromFile();
        DoctorManager.loadFromFile();
        AppointmentManager.loadFromFile();
        System.out.println("Data loaded successfully!\n");
        runMenu();
    }

    public void exit() {
        System.out.println("Saving data to files...");
        PatientManager.saveToFile();
        DoctorManager.saveToFile();
        AppointmentManager.saveToFile();
        System.out.println("Data saved. Goodbye!");
        scanner.close();
        System.exit(0);
    }

    private void runMenu() {
        while (true) {
            System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===");
            System.out.println("1. Manage Patients");
            System.out.println("2. Manage Doctors");
            System.out.println("3. Manage Appointments");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    subMenu(PatientManager, "Patient");
                    break;
                case "2":
                    subMenu(DoctorManager, "Doctor");
                    break;
                case "3":
                    subMenu(AppointmentManager, "Appointment");
                    break;
                case "4":
                    exit();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void subMenu(Manageable manager, String type) {
        while (true) {
            System.out.println("\n--- MANAGE " + type.toUpperCase() + "S ---");
            System.out.println("1. Add " + type);
            System.out.println("2. View All " + type + "s");
            System.out.println("3. Update " + type);
            System.out.println("4. Delete " + type);
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                manager.add(scanner);
            } else if (choice.equals("2")) {
                manager.view();
            } else if (choice.equals("3")) {
                manager.update(scanner);
            } else if (choice.equals("4")) {
                manager.delete(scanner);
            } else if (choice.equals("5")) {
                break;
            } else {
                System.out.println("Invalid input.");
            }
        }
    }

    public static void main(String[] args) {
        HospitalManagementSystem system = new HospitalManagementSystem();
        system.start();
    }
}