//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class Hotel implements IReservable, java.io.Serializable {
    private List<Room> rooms = new ArrayList();
    private List<Reservation> reservations = new ArrayList();

    public void addRoom(Room room) {
        this.rooms.add(room);
    }

    public List<Room> getAvailableRooms() {
        return (List)this.rooms.stream().filter(Room::isAvailable).collect(Collectors.toList());
    }

    public void makeReservation(Customer customer, int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        Room room = (Room)this.rooms.stream().filter((r) -> r.getNumber() == roomNumber && r.isAvailable()).findFirst().orElse((Room) null);
        if (room == null) {
            System.out.println("Room not available!");
        } else {
            String id = UUID.randomUUID().toString().substring(0, 6);
            Reservation reservation = new Reservation(id, customer, room, checkIn, checkOut);
            this.reservations.add(reservation);
            room.setAvailable(false);
            System.out.println("Reservation created: " + String.valueOf(reservation));
        }
    }
    // Hotel sınıfının içine ekle:

    public boolean cancelReservation(String reservationId) {
        // ID ile rezervasyonu bul
        Reservation res = this.reservations.stream()
                .filter(r -> r.getId().equals(reservationId))
                .findFirst()
                .orElse(null);

        if (res != null) {
            // Odayı tekrar müsait yap
            res.getRoom().setAvailable(true);
            // Listeden sil
            this.reservations.remove(res);
            System.out.println("Rezervasyon iptal edildi: " + reservationId);
            return true;
        }
        return false;
    }

    public List<Reservation> getReservations() {
        return this.reservations;
    }
}
