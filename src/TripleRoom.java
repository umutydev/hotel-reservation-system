public class TripleRoom extends Room {
    public TripleRoom(int number, double pricePerNight) {
        super(number, pricePerNight, 3); // Kapasite: 3 Kişilik
    }

    @Override
    public String getType() {
        return "Triple (Aile)";
    }
}