import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class PatientManager implements Manageable {
    private ArrayList<Patient> patients;

    public PatientManager() {
        patients = new ArrayList<>();
    }

    @Override
    public void add(Scanner scanner) {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Disease: ");
        String disease = scanner.nextLine();
        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine();

        patients.add(new Patient(id, name, disease, contact));
        System.out.println("Patient added successfully!");
    }

    @Override
    public void view() {
        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
        } else {
            System.out.println("--- Patient List ---");
            for (Patient p : patients) {
                System.out.println(p.getDetails());
            }
        }
    }

    @Override
    public void update(Scanner scanner) {
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                System.out.print("Enter new Name: ");
                p.setName(scanner.nextLine());
                System.out.print("Enter new Disease: ");
                p.setDisease(scanner.nextLine());
                System.out.print("Enter new Contact: ");
                p.setContact(scanner.nextLine());
                System.out.println("Patient updated successfully!");
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Patient not found.");
    }

    @Override
    public void delete(Scanner scanner) {
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId().equals(id)) {
                patients.remove(i);
                System.out.println("Patient deleted successfully!");
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Patient not found.");
    }

    public void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("patients.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    patients.add(new Patient(parts[0], parts[1], parts[2], parts[3]));
                }
            }
        } catch (IOException e) {
        }
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("patients.txt"))) {
            for (Patient p : patients) {
                writer.println(p.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving patient data.");
        }
    }
}