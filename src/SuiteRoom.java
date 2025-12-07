public class SuiteRoom extends Room {
    public SuiteRoom(int number, double pricePerNight) {
        super(number, pricePerNight, 4); // Suit oda 4 kişilik
    }

    @Override
    public String getType() {
        return "Suit";
    }
}