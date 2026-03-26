public class Reservation {
    private String customerName;
    private int roomId;
    private String category;
    private double amount;

    public Reservation(String customerName, int roomId, String category, double amount) {
        this.customerName = customerName;
        this.roomId = roomId;
        this.category = category;
        this.amount = amount;
    }

    public String toFileString() {
        return customerName + "," + roomId + "," + category + "," + amount;
    }

    public static Reservation fromFileString(String line) {
        String[] data = line.split(",");
        return new Reservation(data[0], Integer.parseInt(data[1]), data[2], Double.parseDouble(data[3]));
    }

    public int getRoomId() { return roomId; }

    @Override
    public String toString() {
        return "Customer: " + customerName +
               " | Room: " + roomId +
               " | Category: " + category +
               " | Paid: ₹" + amount;
    }
}