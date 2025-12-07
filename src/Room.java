public abstract class Room implements java.io.Serializable {
    protected int number;
    protected double pricePerNight;
    protected int capacity; // YENİ: Kapasite özelliği
    protected boolean available = true;

    public Room(int number, double pricePerNight, int capacity) {
        this.number = number;
        this.pricePerNight = pricePerNight;
        this.capacity = capacity;
    }

    public abstract String getType();

    public int getNumber() { return number; }
    public double getPricePerNight() { return pricePerNight; }
    public int getCapacity() { return capacity; } // YENİ: Getter
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return getType() + " Room #" + number + " (" + capacity + " Kişilik) - " + pricePerNight + " TL";
    }
}