import javax.swing.*;
import java.awt.*;

public class PaymentDialog extends JDialog {
    private boolean paymentSuccess = false;
    private JTextField txtCardNumber;
    private JTextField txtCvv;

    public PaymentDialog(Frame parent, double amount) {
        super(parent, "Ödeme Ekranı", true);
        setSize(350, 250);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(5, 2, 10, 10)); // Satır sayısını artırdık

        add(new JLabel("Ödenecek Tutar:"));
        JLabel lblAmount = new JLabel(amount + " TL");
        lblAmount.setForeground(new Color(0, 100, 0)); // Koyu yeşil
        lblAmount.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblAmount);

        add(new JLabel("Kart Numarası (16 Hane):"));
        txtCardNumber = new JTextField();
        add(txtCardNumber);

        add(new JLabel("CVV (3 Hane):"));
        txtCvv = new JTextField();
        add(txtCvv);

        JButton btnPay = new JButton("Ödemeyi Onayla");
        JButton btnCancel = new JButton("İptal");

        // UI Boşlukları doldurmak için boş label
        add(new JLabel(""));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnPay);
        buttonPanel.add(btnCancel);
        // Gridlayout yapısını bozmamak için butonları panele koyup ekliyoruz veya direkt ekliyoruz:
        add(btnPay);
        add(btnCancel);

        btnPay.addActionListener(e -> {
            String card = txtCardNumber.getText().trim();
            String cvv = txtCvv.getText().trim();

            if (card.length() == 16 && cvv.length() == 3) {
                JOptionPane.showMessageDialog(this, "Ödeme Başarıyla Alındı!\nRezervasyon oluşturuluyor...", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
                paymentSuccess = true;
                setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this, "Hatalı kart bilgisi! Kart 16, CVV 3 hane olmalı.", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnCancel.addActionListener(e -> setVisible(false));
    }

    public boolean isPaymentSuccess() {
        return paymentSuccess;
    }
}