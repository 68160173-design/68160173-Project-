import javax.swing.*;
import java.awt.*;

public class Card extends AbstractCard {
    private boolean isFlipped = false;
    private Color backColor = new Color(70, 130, 180); // สีน้ำเงิน Steel Blue

    public Card(String symbol) {
        super(symbol);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);

        // --- ส่วนที่แก้ไขเพื่อลบจุด (...) ---
        // 1. ลดขนาด Font ลงเล็กน้อยเพื่อให้พอดีกับพื้นที่ปุ่ม (จาก 40 เหลือ 32-35)
        setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));

        // 2. ตั้งค่า Margin เป็น 0 เพื่อขยายพื้นที่แสดงผลให้มากที่สุด
        setMargin(new Insets(0, 0, 0, 0));

        // 3. ปรับการวางตำแหน่งข้อความให้กึ่งกลางเป๊ะๆ
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);
        // -------------------------------
    }

    // เมธอดสำหรับทำให้การ์ดสั่น (Shake Effect) เมื่อทายผิด
    public void shake() {
        Point originalLocation = getLocation();
        Timer shakeTimer = new Timer(50, null);
        final int[] count = {0};

        shakeTimer.addActionListener(e -> {
            if (count[0] >= 6) {
                setLocation(originalLocation);
                shakeTimer.stop();
            } else {
                int offset = (count[0] % 2 == 0) ? 5 : -5;
                setLocation(originalLocation.x + offset, originalLocation.y);
                count[0]++;
            }
        });
        shakeTimer.start();
    }

    public void flip(boolean show) {
        this.isFlipped = show;
        if (isFlipped) {
            setText(getSymbol());
            setBackground(Color.WHITE);
        } else {
            setText("");
            setBackground(backColor);
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (isFlipped) {
            g2.setColor(Color.WHITE);
        } else {
            g2.setColor(backColor);
        }

        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

        g2.setColor(new Color(255, 255, 255, 100));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

        g2.dispose();

        // เรียก super หลังจากวาดพื้นหลังเสร็จ เพื่อให้ตัวอักษรทับอยู่บนสีที่เราวาด
        super.paintComponent(g);
    }

    public boolean isFlipped() {
        return isFlipped;
    }
}