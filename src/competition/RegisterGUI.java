package competition;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Register GUI for new players.
 * Refactored with GUARANTEED unique variable names for WindowBuilder stability.
 */
public class RegisterGUI extends JFrame {
    private static final Color CUTE_BG = new Color(255, 240, 245);
    private static final Color CUTE_BTN = new Color(255, 192, 203);
    private static final Color CUTE_HEADER = new Color(255, 182, 193);
    private static final Color CUTE_ACCENT = new Color(219, 112, 147);

    public RegisterGUI() {
        setTitle("✨ Join the Fun! ✨");
        setSize(450, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(CUTE_BG);

        renderRegisterUI();
    }

    private void renderRegisterUI() {
        JPanel regMainPanel = new JPanel(new GridBagLayout());
        regMainPanel.setBackground(CUTE_BG);
        regMainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblRegHeader = new JLabel("✿ NEW PLAYER ✿", SwingConstants.CENTER);
        lblRegHeader.setFont(new Font("Serif", Font.BOLD, 30));
        lblRegHeader.setForeground(CUTE_ACCENT);
        GridBagConstraints gbcHdr = new GridBagConstraints();
        gbcHdr.insets = new Insets(8, 8, 8, 8);
        gbcHdr.fill = GridBagConstraints.HORIZONTAL;
        gbcHdr.gridx = 0;
        gbcHdr.gridy = 0;
        gbcHdr.gridwidth = 2;
        regMainPanel.add(lblRegHeader, gbcHdr);

        // User
        JLabel lblLogUser = new JLabel("Username:");
        lblLogUser.setForeground(Color.DARK_GRAY);
        GridBagConstraints gbcL1 = new GridBagConstraints();
        gbcL1.insets = new Insets(8, 8, 8, 8);
        gbcL1.gridx = 0;
        gbcL1.gridy = 1;
        regMainPanel.add(lblLogUser, gbcL1);

        JTextField fieldLogUser = new JTextField(15);
        fieldLogUser.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gbcT1 = new GridBagConstraints();
        gbcT1.insets = new Insets(8, 8, 8, 8);
        gbcT1.fill = GridBagConstraints.HORIZONTAL;
        gbcT1.gridx = 1;
        gbcT1.gridy = 1;
        regMainPanel.add(fieldLogUser, gbcT1);

        // Pass
        JLabel lblLogPass = new JLabel("Password:");
        lblLogPass.setForeground(Color.DARK_GRAY);
        GridBagConstraints gbcL2 = new GridBagConstraints();
        gbcL2.insets = new Insets(8, 8, 8, 8);
        gbcL2.gridx = 0;
        gbcL2.gridy = 2;
        regMainPanel.add(lblLogPass, gbcL2);

        JPasswordField fieldLogPass = new JPasswordField(15);
        fieldLogPass.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gbcT2 = new GridBagConstraints();
        gbcT2.insets = new Insets(8, 8, 8, 8);
        gbcT2.fill = GridBagConstraints.HORIZONTAL;
        gbcT2.gridx = 1;
        gbcT2.gridy = 2;
        regMainPanel.add(fieldLogPass, gbcT2);

        // ID
        JLabel lblLogID = new JLabel("ID Number:");
        lblLogID.setForeground(Color.DARK_GRAY);
        GridBagConstraints gbcL3 = new GridBagConstraints();
        gbcL3.insets = new Insets(8, 8, 8, 8);
        gbcL3.gridx = 0;
        gbcL3.gridy = 3;
        regMainPanel.add(lblLogID, gbcL3);

        JTextField fieldLogID = new JTextField(15);
        fieldLogID.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gbcT3 = new GridBagConstraints();
        gbcT3.insets = new Insets(8, 8, 8, 8);
        gbcT3.fill = GridBagConstraints.HORIZONTAL;
        gbcT3.gridx = 1;
        gbcT3.gridy = 3;
        regMainPanel.add(fieldLogID, gbcT3);

        // First
        JLabel lblLogFirst = new JLabel("First Name:");
        lblLogFirst.setForeground(Color.DARK_GRAY);
        GridBagConstraints gbcL4 = new GridBagConstraints();
        gbcL4.insets = new Insets(8, 8, 8, 8);
        gbcL4.gridx = 0;
        gbcL4.gridy = 4;
        regMainPanel.add(lblLogFirst, gbcL4);

        JTextField fieldLogFirst = new JTextField(15);
        fieldLogFirst.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gbcT4 = new GridBagConstraints();
        gbcT4.insets = new Insets(8, 8, 8, 8);
        gbcT4.fill = GridBagConstraints.HORIZONTAL;
        gbcT4.gridx = 1;
        gbcT4.gridy = 4;
        regMainPanel.add(fieldLogFirst, gbcT4);

        // Last
        JLabel lblLogLast = new JLabel("Last Name:");
        lblLogLast.setForeground(Color.DARK_GRAY);
        GridBagConstraints gbcL5 = new GridBagConstraints();
        gbcL5.insets = new Insets(8, 8, 8, 8);
        gbcL5.gridx = 0;
        gbcL5.gridy = 5;
        regMainPanel.add(lblLogLast, gbcL5);

        JTextField fieldLogLast = new JTextField(15);
        fieldLogLast.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gbcT5 = new GridBagConstraints();
        gbcT5.insets = new Insets(8, 8, 8, 8);
        gbcT5.fill = GridBagConstraints.HORIZONTAL;
        gbcT5.gridx = 1;
        gbcT5.gridy = 5;
        regMainPanel.add(fieldLogLast, gbcT5);

        // Age
        JLabel lblLogAge = new JLabel("Age:");
        lblLogAge.setForeground(Color.DARK_GRAY);
        GridBagConstraints gbcLAge = new GridBagConstraints();
        gbcLAge.insets = new Insets(8, 8, 8, 8);
        gbcLAge.gridx = 0;
        gbcLAge.gridy = 6;
        regMainPanel.add(lblLogAge, gbcLAge);

        JTextField fieldLogAge = new JTextField(15);
        fieldLogAge.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gbcTAge = new GridBagConstraints();
        gbcTAge.insets = new Insets(8, 8, 8, 8);
        gbcTAge.fill = GridBagConstraints.HORIZONTAL;
        gbcTAge.gridx = 1;
        gbcTAge.gridy = 6;
        regMainPanel.add(fieldLogAge, gbcTAge);

        // Country
        JLabel lblLogCountry = new JLabel("Country:");
        lblLogCountry.setForeground(Color.DARK_GRAY);
        GridBagConstraints gbcLCountry = new GridBagConstraints();
        gbcLCountry.insets = new Insets(8, 8, 8, 8);
        gbcLCountry.gridx = 0;
        gbcLCountry.gridy = 7;
        regMainPanel.add(lblLogCountry, gbcLCountry);

        JTextField fieldLogCountry = new JTextField(15);
        fieldLogCountry.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gbcTCountry = new GridBagConstraints();
        gbcTCountry.insets = new Insets(8, 8, 8, 8);
        gbcTCountry.fill = GridBagConstraints.HORIZONTAL;
        gbcTCountry.gridx = 1;
        gbcTCountry.gridy = 7;
        regMainPanel.add(fieldLogCountry, gbcTCountry);

        JButton btnSubmitReg = createStyledButton("CREATE ACCOUNT 🎀", CUTE_BTN);
        GridBagConstraints gbcRegBtn = new GridBagConstraints();
        gbcRegBtn.insets = new Insets(30, 8, 8, 8);
        gbcRegBtn.fill = GridBagConstraints.HORIZONTAL;
        gbcRegBtn.gridy = 8;
        gbcRegBtn.gridx = 0;
        gbcRegBtn.gridwidth = 2;
        regMainPanel.add(btnSubmitReg, gbcRegBtn);

        JButton btnLinkToLogin = new JButton("Already have an account? Login here");
        btnLinkToLogin.setForeground(CUTE_ACCENT);
        btnLinkToLogin.setBackground(CUTE_BG);
        btnLinkToLogin.setBorder(null);
        btnLinkToLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        GridBagConstraints gbcLogBtn = new GridBagConstraints();
        gbcLogBtn.insets = new Insets(10, 8, 8, 8);
        gbcLogBtn.fill = GridBagConstraints.HORIZONTAL;
        gbcLogBtn.gridy = 9;
        gbcLogBtn.gridx = 0;
        gbcLogBtn.gridwidth = 2;
        regMainPanel.add(btnLinkToLogin, gbcLogBtn);

        btnSubmitReg.addActionListener(e -> {
            try {
                String u = fieldLogUser.getText();
                String p = new String(fieldLogPass.getPassword());
                int idNum = Integer.parseInt(fieldLogID.getText());
                String f = fieldLogFirst.getText();
                String l = fieldLogLast.getText();
                String ageStr = fieldLogAge.getText();
                String cntry = fieldLogCountry.getText();

                if (!u.isEmpty() && !p.isEmpty() && !f.isEmpty()) {
                    int ageVal = 18;
                    try {
                        if (!ageStr.isEmpty())
                            ageVal = Integer.parseInt(ageStr);
                    } catch (Exception ex) {
                    }

                    Name namObj = new Name(f, l);
                    Competitor compObj = new Competitor(idNum, namObj, "Pending", ageVal,
                            cntry.isEmpty() ? "Unknown" : cntry, new int[5]);
                    compObj.saveToDB();
                    User.register(u, p, idNum);

                    JOptionPane.showMessageDialog(this, "Yippee! Registered Successfully! ✿");
                    dispose();
                    new LoginGUI().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Please fill all fields (◡﹏◡)");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Database Collision: " + ex.getMessage());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID must be a number! (◕‿◕)");
            }
        });

        btnLinkToLogin.addActionListener(e -> {
            new LoginGUI().setVisible(true);
            dispose();
        });

        add(regMainPanel);
    }

    private JButton createStyledButton(String t, Color c) {
        JButton b = new JButton(t);
        b.setFont(new Font("Serif", Font.BOLD, 18));
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(12, 0, 12, 0)));
        return b;
    }
}
