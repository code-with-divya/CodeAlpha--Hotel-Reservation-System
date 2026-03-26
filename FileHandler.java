import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String FILE_NAME = "bookings.txt";

    public static void saveReservation(Reservation res) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(res.toFileString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }

    public static List<Reservation> loadReservations() {
        List<Reservation> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Reservation.fromFileString(line));
            }
        } catch (IOException e) {
            System.out.println("No previous bookings found.");
        }
        return list;
    }

    public static void overwriteReservations(List<Reservation> reservations) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Reservation r : reservations) {
                bw.write(r.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error updating bookings.");
        }
    }
}