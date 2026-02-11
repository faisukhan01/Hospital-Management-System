import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class AppointmentManager implements Manageable {
    private ArrayList<Appointment> appointments;

    public AppointmentManager() {
        appointments = new ArrayList<>();
    }

    @Override
    public void add(Scanner scanner) {
        System.out.print("Enter Appointment ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Patient ID: ");
        String pId = scanner.nextLine();
        System.out.print("Enter Doctor ID: ");
        String dId = scanner.nextLine();
        System.out.print("Enter Date (e.g., 2025-10-20): ");
        String date = scanner.nextLine();
        System.out.print("Enter Status (Scheduled/Completed/Cancelled): ");
        String status = scanner.nextLine();

        appointments.add(new Appointment(id, pId, dId, date, status));
        System.out.println("Appointment scheduled successfully!");
    }

    @Override
    public void view() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            System.out.println("--- Appointment List ---");
            for (Appointment a : appointments) {
                System.out.println(a.toString());
            }
        }
    }

    @Override
    public void update(Scanner scanner) {
        System.out.print("Enter Appointment ID to update: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (Appointment a : appointments) {
            if (a.getId().equals(id)) {
                System.out.print("Enter new Date: ");
                a.setDate(scanner.nextLine());
                System.out.print("Enter new Status: ");
                a.setStatus(scanner.nextLine());
                System.out.println("Appointment updated successfully!");
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Appointment not found.");
    }

    @Override
    public void delete(Scanner scanner) {
        System.out.print("Enter Appointment ID to delete: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getId().equals(id)) {
                appointments.remove(i);
                System.out.println("Appointment deleted successfully!");
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Appointment not found.");
    }

    public void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("appointments.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    appointments.add(new Appointment(parts[0], parts[1], parts[2], parts[3], parts[4]));
                }
            }
        } catch (IOException e) {
        }
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("appointments.txt"))) {
            for (Appointment a : appointments) {
                writer.println(a.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving appointment data.");
        }
    }
}