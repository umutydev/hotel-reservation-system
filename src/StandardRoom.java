public class StandardRoom extends Room {
    public StandardRoom(int number, double pricePerNight) {
        super(number, pricePerNight, 2); // Standart oda 2 kişilik
    }

    @Override
    public String getType() {
        return "Standard";
    }
}