package competition;

import javax.swing.*;
import java.awt.*;

/**
 * Main GUI for the Competition System
 */
public class MainGUI extends JFrame {
    private Manager manager;
    private User currentUser;

    private static final Color CUTE_BG = new Color(255, 240, 245);
    private static final Color CUTE_HEADER = new Color(255, 182, 193);
    private static final Color CUTE_BTN = new Color(255, 192, 203);
    private static final Color CUTE_ACCENT = new Color(219, 112, 147);

    public MainGUI(User user) {
        this.currentUser = user;
        this.manager = new Manager();
        manager.initialize();

        setTitle("🌸 Competition System 🌸");
        setSize(550, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        buildUI();
    }

    private void buildUI() {
        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setBackground(CUTE_BG);

        // ✅ Declare role ONCE
        String role = (currentUser != null ? currentUser.getRole() : "Player");

        JLabel header = new JLabel("._. Welcome ._. ", SwingConstants.CENTER);




       
        header.setFont(new Font("Serif", Font.BOLD, 30));
        header.setBackground(new Color(255, 182, 193));
        header.setForeground(new Color(255, 255, 255)); // deep rose


        header.setOpaque(true);
        header.setBackground(CUTE_HEADER);
        header.setBorder(BorderFactory.createEmptyBorder(25, 0, 25, 0));
        contentPane.add(header, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new GridLayout(2, 1, 25, 25));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(60, 100, 60, 100));

        JButton playBtn = createButton("Take the Quiz 🎀");
        JButton adminBtn = createButton("Admin Panel ☁");

        // Admin access control
        if ("Player".equals(role)) {
            adminBtn.setEnabled(false);
            adminBtn.setToolTipText("Admins only");
        }

        playBtn.addActionListener(e -> {
            QuizGUI quiz = new QuizGUI(manager);
            if (currentUser != null && currentUser.getCompetitorID() != null) {
                quiz.setPlayer(currentUser.getCompetitorID());
            }
            quiz.setVisible(true);
        });

        adminBtn.addActionListener(e -> new AdminPanel(manager).setVisible(true));

        btnPanel.add(playBtn);
        btnPanel.add(adminBtn);
        contentPane.add(btnPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel("Logged in as: " + role, SwingConstants.CENTER);
        footer.setForeground(CUTE_ACCENT);
        footer.setFont(new Font("Serif", Font.ITALIC, 14));
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        contentPane.add(footer, BorderLayout.SOUTH);

        setContentPane(contentPane);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Serif", Font.BOLD, 18));
        btn.setBackground(CUTE_BTN);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(15, 25, 15, 25)));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginGUI().setVisible(true));
    }
} 