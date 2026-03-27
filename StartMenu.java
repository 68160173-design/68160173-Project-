import javax.swing.*;
import java.awt.*;

public class StartMenu extends JFrame {

    public StartMenu(){
        setTitle("Memory Game - Main Menu");
        setSize(400, 550);
        setLayout(new GridLayout(5, 1, 20, 20)); // จัดวางแบบ 5 แถว (Title + 3 Buttons + Exit)
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ตั้งค่าสีพื้นหลังให้ดูโมเดิร์น
        getContentPane().setBackground(new Color(44, 62, 80)); // สี Dark Blue Grey
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // หัวข้อเกม
        JLabel title = new JLabel("MEMORY GAME", SwingConstants.CENTER);
        title.setFont(new Font("Verdana", Font.BOLD, 30));
        title.setForeground(new Color(236, 240, 241));

        // สร้างปุ่มเลือกระดับความยาก พร้อมสีที่ต่างกัน
        JButton easyBtn = createStyledButton("EASY (60s)", new Color(46, 204, 113));     // สีเขียว
        JButton normalBtn = createStyledButton("NORMAL (45s)", new Color(52, 152, 219)); // สีฟ้า
        JButton hardBtn = createStyledButton("HARD (30s)", new Color(155, 89, 182));     // สีม่วง

        // ปุ่มออกจากเกม
        JButton exitBtn = new JButton("EXIT GAME");
        exitBtn.setFont(new Font("Arial", Font.BOLD, 16));
        exitBtn.setBackground(new Color(231, 76, 60)); // สีแดง
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);

        // ActionListener สำหรับส่งค่า Rows, Cols, Pairs และ TimeLimit ไปยังหน้าเกม
        easyBtn.addActionListener(e -> startGame(4, 3, 6, 60));   // 12 ใบ, 6 คู่, 60 วินาที
        normalBtn.addActionListener(e -> startGame(4, 4, 8, 45)); // 16 ใบ, 8 คู่, 45 วินาที
        hardBtn.addActionListener(e -> startGame(5, 4, 10, 30)); // 20 ใบ, 10 คู่, 30 วินาที

        exitBtn.addActionListener(e -> System.exit(0));

        // เพิ่มคอมโพเนนต์ลงใน Frame
        add(title);
        add(easyBtn);
        add(normalBtn);
        add(hardBtn);
        add(exitBtn);

        setLocationRelativeTo(null); // แสดงกึ่งกลางหน้าจอ
        setVisible(true);
    }

    // เมธอดช่วยสร้างปุ่มให้มีหน้าตาเหมือนกันแต่เปลี่ยนสีได้
    private JButton createStyledButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 20));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // เมธอดสำหรับเริ่มเกมและส่งค่า Parameter
    private void startGame(int rows, int cols, int pairs, int timeLimit) {
        new MemoryGameGUI(rows, cols, pairs, timeLimit);
        dispose(); // ปิดหน้าเมนู
    }

    public static void main(String[] args) {
        // รันหน้าเมนูเป็นอันดับแรก
        new StartMenu();
    }
}