//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.time.LocalDate;

public class Reservation implements java.io.Serializable {
    private String id;
    private Customer customer;
    private Room room;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Reservation(String id, Customer customer, Room room, LocalDate checkIn, LocalDate checkOut) {
        this.id = id;
        this.customer = customer;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public String toString() {
        String var10000 = this.id;
        return "Reservation " + var10000 + " | " + this.customer.getInfo() + " | Room: " + this.room.getNumber() + " | " + String.valueOf(this.checkIn) + " - " + String.valueOf(this.checkOut);
    }
    // Mevcut Reservation sınıfının içine, en alta ekle:
    public String getId() {
        return this.id;
    }

    public Room getRoom() {
        return this.room;
    }
}
