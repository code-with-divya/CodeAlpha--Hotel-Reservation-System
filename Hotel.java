import java.util.*;

public class Hotel {
    private List<Room> rooms = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Hotel() {
        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Deluxe", 2000));
        rooms.add(new Room(103, "Suite", 3000));
        rooms.add(new Room(104, "Standard", 1000));
        rooms.add(new Room(105, "Deluxe", 2000));

        reservations = FileHandler.loadReservations();

        // Mark booked rooms unavailable
        for (Reservation r : reservations) {
            for (Room room : rooms) {
                if (room.getRoomId() == r.getRoomId()) {
                    room.setAvailable(false);
                }
            }
        }
    }

    public void showAvailableRooms() {
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r);
            }
        }
    }

    public void bookRoom(String name, int roomId) {
        for (Room room : rooms) {
            if (room.getRoomId() == roomId && room.isAvailable()) {

                if (Payment.processPayment(room.getPrice())) {
                    room.setAvailable(false);

                    Reservation res = new Reservation(name, roomId, room.getCategory(), room.getPrice());
                    reservations.add(res);
                    FileHandler.saveReservation(res);

                    System.out.println("Booking Successful!");
                    return;
                }
            }
        }
        System.out.println("Room not available!");
    }

    public void cancelReservation(int roomId) {
        Iterator<Reservation> iterator = reservations.iterator();
        while (iterator.hasNext()) {
            Reservation r = iterator.next();
            if (r.getRoomId() == roomId) {
                iterator.remove();

                for (Room room : rooms) {
                    if (room.getRoomId() == roomId) {
                        room.setAvailable(true);
                    }
                }

                FileHandler.overwriteReservations(reservations);
                System.out.println("Booking Cancelled!");
                return;
            }
        }
        System.out.println("Reservation not found!");
    }

    public void viewBookings() {
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }
}