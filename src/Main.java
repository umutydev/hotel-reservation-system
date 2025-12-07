import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.Taskbar;
import java.awt.event.ItemEvent;
import java.io.*; // Dosya işlemleri için
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import javax.swing.*;

public class Main extends JFrame {
    private Hotel hotel;
    private final String DATA_FILE = "hotel_data.dat"; // Kayıt dosyası

    // Sol Panel Elemanları
    private DefaultListModel<String> roomListModel = new DefaultListModel<>();
    private JList<String> roomList;
    private JComboBox<String> cmbRoomFilter;

    // Orta Panel Elemanları
    private JTextField txtCustomerId;
    private JTextField txtCustomerName;
    private JTextField txtCheckIn;
    private JTextField txtCheckOut;
    private JTextField txtGuestCount;

    // Sağ Panel Elemanları
    private DefaultListModel<String> reservationListModel = new DefaultListModel<>();
    private JList<String> lstReservations;

    public Main() {
        // --- 1. ADIM: VERİLERİ YÜKLE ---
        loadData();

        // --- 2. ADIM: İKON AYARLA ---
        try {
            // src klasöründeki images.png dosyasını ikon yap
            java.net.URL imgURL = getClass().getResource("/images.png");
            if (imgURL != null) {
                ImageIcon icon = new ImageIcon(imgURL);
                this.setIconImage(icon.getImage());

                // Görev çubuğu ikonu (Windows/Mac destekliyorsa)
                if (Taskbar.isTaskbarSupported()) {
                    Taskbar.getTaskbar().setIconImage(icon.getImage());
                }
            }
        } catch (Exception e) {
            System.out.println("İkon yüklenirken hata oluştu (Önemsiz).");
        }

        // --- 3. ADIM: ARAYÜZÜ KUR ---
        this.roomList = new JList<>(this.roomListModel);
        this.lstReservations = new JList<>(this.reservationListModel);

        this.txtCustomerId = new JTextField();
        this.txtCustomerName = new JTextField();
        this.txtCheckIn = new JTextField(LocalDate.now().toString());
        this.txtCheckOut = new JTextField(LocalDate.now().plusDays(1).toString());
        this.txtGuestCount = new JTextField("1");

        String[] filters = {"Tümü", "Standard", "Triple", "Suit"};
        this.cmbRoomFilter = new JComboBox<>(filters);

        this.setTitle("Ramada Plaza - Otel Yönetim Sistemi");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1100, 650);
        this.setLocationRelativeTo((Component) null);

        this.initUI();
        this.refreshRoomList();
        this.refreshReservationList();
    }

    // --- DOSYA VE VERİ YÖNETİMİ ---

    private void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            this.hotel = (Hotel) ois.readObject();
            System.out.println("Veriler başarıyla yüklendi.");
        } catch (Exception e) {
            System.out.println("Kayıtlı veri yok, yeni otel oluşturuluyor.");
            this.hotel = new Hotel();
            initHotelData(); // İlk açılışta odaları ekle
        }
    }

    private void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(this.hotel);
            System.out.println("Veriler kaydedildi.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Kayıt hatası: " + e.getMessage());
        }
    }

    private void initHotelData() {
        // Otel ilk kurulduğunda bu odalar eklenir
        this.hotel.addRoom(new StandardRoom(101, 1000.0));
        this.hotel.addRoom(new StandardRoom(102, 1200.0));
        this.hotel.addRoom(new StandardRoom(103, 1300.0));

        this.hotel.addRoom(new TripleRoom(151, 1750.0));
        this.hotel.addRoom(new TripleRoom(152, 1850.0));
        this.hotel.addRoom(new TripleRoom(153, 1900.0));

        this.hotel.addRoom(new SuiteRoom(201, 2500.0));
        this.hotel.addRoom(new SuiteRoom(202, 3000.0));
        this.hotel.addRoom(new SuiteRoom(203, 5000.0));
    }

    private void initUI() {
        this.setLayout(new BorderLayout());

        // --- SOL PANEL ---
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("Müsait Odalar"));

        JPanel filterPanel = new JPanel(new BorderLayout());
        filterPanel.add(new JLabel("Oda Tipi: "), BorderLayout.WEST);
        filterPanel.add(cmbRoomFilter, BorderLayout.CENTER);
        leftPanel.add(filterPanel, BorderLayout.NORTH);

        cmbRoomFilter.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                refreshRoomList();
            }
        });

        this.roomList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        leftPanel.add(new JScrollPane(this.roomList), BorderLayout.CENTER);

        // --- ORTA PANEL ---
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(8, 2, 5, 5));
        centerPanel.setBorder(BorderFactory.createTitledBorder("Rezervasyon İşlemleri"));

        centerPanel.add(new JLabel("Müşteri ID:"));
        centerPanel.add(this.txtCustomerId);
        centerPanel.add(new JLabel("Müşteri Adı:"));
        centerPanel.add(this.txtCustomerName);
        centerPanel.add(new JLabel("Giriş Tarihi:"));
        centerPanel.add(this.txtCheckIn);
        centerPanel.add(new JLabel("Çıkış Tarihi:"));
        centerPanel.add(this.txtCheckOut);
        centerPanel.add(new JLabel("Kişi Sayısı:"));
        centerPanel.add(this.txtGuestCount);

        JButton btnReserve = new JButton("Ödeme ve Rezerve Et");
        btnReserve.addActionListener((e) -> this.onMakeReservation());
        centerPanel.add(new JLabel(""));
        centerPanel.add(btnReserve);

        // --- SAĞ PANEL ---
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder("Yönetim Paneli"));

        this.lstReservations.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollRes = new JScrollPane(this.lstReservations);
        rightPanel.add(scrollRes, BorderLayout.CENTER);

        JButton btnCancel = new JButton("İptal Et");
        btnCancel.setBackground(new java.awt.Color(255, 100, 100));
        btnCancel.setForeground(java.awt.Color.WHITE);
        btnCancel.addActionListener(e -> this.onCancelReservation());

        rightPanel.add(btnCancel, BorderLayout.SOUTH);

        this.add(leftPanel, "West");
        this.add(centerPanel, "Center");
        this.add(rightPanel, "East");
    }

    // --- LİSTE GÜNCELLEME METOTLARI ---

    private void refreshRoomList() {
        this.roomListModel.clear();
        String filter = (String) cmbRoomFilter.getSelectedItem();

        for (Room r : this.hotel.getAvailableRooms()) {
            boolean add = false;
            if (filter.equals("Tümü")) add = true;
            else if (filter.equals("Standard") && r instanceof StandardRoom) add = true;
            else if (filter.equals("Triple") && r instanceof TripleRoom) add = true;
            else if (filter.equals("Suit") && r instanceof SuiteRoom) add = true;

            if (add) {
                // Listede oda numarası, tipi, kapasitesi ve fiyatı görünür
                this.roomListModel.addElement(r.getNumber() + " - " + r.getType() + " (" + r.getCapacity() + " Kişilik) - " + r.getPricePerNight() + " TL");
            }
        }
    }

    private void refreshReservationList() {
        this.reservationListModel.clear();
        for (Reservation res : this.hotel.getReservations()) {
            this.reservationListModel.addElement("[" + res.getId() + "] " + res.toString());
        }
    }

    // --- ANA İŞLEM METODU (REZERVASYON) ---

    private void onMakeReservation() {
        try {
            // 1. Oda seçili mi kontrol et
            if (this.roomList.getSelectedIndex() == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen bir oda seçin.", "Uyarı", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 2. Seçilen odanın verilerini çek
            String selected = this.roomList.getSelectedValue();
            int roomNumber = Integer.parseInt(selected.split(" - ")[0]);
            String[] parts = selected.split(" - ");
            double pricePerNight = Double.parseDouble(parts[2].replace(" TL", ""));

            // 3. Kapasite Kontrolü
            Room selectedRoom = hotel.getAvailableRooms().stream()
                    .filter(r -> r.getNumber() == roomNumber)
                    .findFirst().orElse(null);

            int guestCount = Integer.parseInt(txtGuestCount.getText().trim());

            if (selectedRoom != null && guestCount > selectedRoom.getCapacity()) {
                JOptionPane.showMessageDialog(this,
                        "HATA: Bu oda en fazla " + selectedRoom.getCapacity() + " kişiliktir!\n" +
                                "Lütfen kişi sayısını düşürün veya daha büyük bir oda seçin.",
                        "Kapasite Hatası", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 4. Tarih ve Fiyat Hesaplama
            LocalDate checkIn = LocalDate.parse(txtCheckIn.getText());
            LocalDate checkOut = LocalDate.parse(txtCheckOut.getText());
            long days = ChronoUnit.DAYS.between(checkIn, checkOut);

            if (days <= 0) {
                JOptionPane.showMessageDialog(this, "Çıkış tarihi giriş tarihinden sonra olmalı!", "Hata", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double totalPrice = days * pricePerNight;

            // 5. Ödeme Ekranı
            PaymentDialog paymentDialog = new PaymentDialog(this, totalPrice);
            paymentDialog.setVisible(true);

            if (paymentDialog.isPaymentSuccess()) {
                // Ödeme başarılıysa rezervasyonu oluştur
                Customer c = new Customer(txtCustomerId.getText(), txtCustomerName.getText());
                this.hotel.makeReservation(c, roomNumber, checkIn, checkOut);

                // Verileri Kalıcı Olarak Kaydet
                saveData();

                // Listeleri Yenile
                this.refreshRoomList();
                this.refreshReservationList();

                // --- FATURA GÖSTERME (YENİ ÖZELLİK) ---
                String receipt = String.format("""
                        ================================
                               REZERVASYON ONAYI
                        ================================
                        
                        Sayın %s,
                        
                        Oda: %d - %s
                        Giriş: %s
                        Çıkış: %s
                        Süre: %d Gece
                        Misafir Sayısı: %d
                        
                        --------------------------------
                        TOPLAM TUTAR: %.2f TL
                        ÖDEME: ALINDI (Kredi Kartı)
                        --------------------------------
                        
                        Ramada Plaza - İyi Tatiller!
                        """,
                        c.getName(), roomNumber, selectedRoom.getType(), checkIn, checkOut, days, guestCount, totalPrice);

                JOptionPane.showMessageDialog(this, receipt, "Rezervasyon Fişi", JOptionPane.INFORMATION_MESSAGE);

                // Formu Temizle
                txtCustomerId.setText("");
                txtCustomerName.setText("");
                txtGuestCount.setText("1");
            }
        } catch (NumberFormatException ne) {
            JOptionPane.showMessageDialog(this, "Lütfen sayısal değerleri (Kişi sayısı vb.) doğru girin.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Hata: " + ex.getMessage());
        }
    }

    private void onCancelReservation() {
        String selected = this.lstReservations.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "İptal etmek için listeden seçim yapın.");
            return;
        }

        String resId = selected.substring(selected.indexOf("[") + 1, selected.indexOf("]"));

        int confirm = JOptionPane.showConfirmDialog(this, "Rezervasyonu iptal etmek istiyor musun?", "Onay", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = hotel.cancelReservation(resId);
            if (success) {
                // Değişikliği kaydet
                saveData();

                JOptionPane.showMessageDialog(this, "Rezervasyon iptal edildi.");
                refreshRoomList();
                refreshReservationList();
            } else {
                JOptionPane.showMessageDialog(this, "İşlem başarısız.");
            }
        }
    }

    public static void main(String[] args) {
        // Modern görünüm (Nimbus Teması)
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {}

        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}