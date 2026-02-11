import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class DoctorManager implements Manageable {
    private ArrayList<Doctor> doctors;

    public DoctorManager() {
        doctors = new ArrayList<>();
    }

    @Override
    public void add(Scanner scanner) {
        System.out.print("Enter Doctor ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Doctor Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Specialization: ");
        String spec = scanner.nextLine();

        doctors.add(new Doctor(id, name, spec));
        System.out.println("Doctor added successfully!");
    }

    @Override
    public void view() {
        if (doctors.isEmpty()) {
            System.out.println("No doctor records found.");
        } else {
            System.out.println("--- Doctor List ---");
            for (Doctor d : doctors) {
                System.out.println(d.getDetails());
            }
        }
    }

    @Override
    public void update(Scanner scanner) {
        System.out.print("Enter Doctor ID to update: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (Doctor d : doctors) {
            if (d.getId().equals(id)) {
                System.out.print("Enter new Name: ");
                d.setName(scanner.nextLine());
                System.out.print("Enter new Specialization: ");
                d.setSpecialization(scanner.nextLine());
                System.out.println("Doctor updated successfully!");
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Doctor not found.");
    }

    @Override
    public void delete(Scanner scanner) {
        System.out.print("Enter Doctor ID to delete: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equals(id)) {
                doctors.remove(i);
                System.out.println("Doctor deleted successfully!");
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Doctor not found.");
    }

    public void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("doctors.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    doctors.add(new Doctor(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
        }
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("doctors.txt"))) {
            for (Doctor d : doctors) {
                writer.println(d.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving doctor data.");
        }
    }
}