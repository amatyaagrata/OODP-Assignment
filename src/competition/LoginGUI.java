package competition;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Login GUI for the Competition Management System.
 * Refactored with GUARANTEED unique variable names for WindowBuilder stability.
 */
public class LoginGUI extends JFrame {
    private static final Color CUTE_BG = new Color(255, 240, 245);
    private static final Color CUTE_HEADER = new Color(255, 182, 193);
    private static final Color CUTE_BTN = new Color(255, 192, 203);
    private static final Color CUTE_ACCENT = new Color(219, 112, 147);

    public LoginGUI() {
        setTitle("✨ System Login ✨");
        setSize(450, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(CUTE_BG);

        renderLoginUI();
    }

    private void renderLoginUI() {
        JPanel mainLoginPanel = new JPanel(new GridBagLayout());
        mainLoginPanel.setBackground(CUTE_BG);
        mainLoginPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel lblSystemLogo = new JLabel("✿", SwingConstants.CENTER);
        lblSystemLogo.setFont(new Font("Serif", Font.BOLD, 80));
        lblSystemLogo.setForeground(CUTE_ACCENT);
        GridBagConstraints gbcLogo = new GridBagConstraints();
        gbcLogo.insets = new Insets(10, 10, 10, 10);
        gbcLogo.fill = GridBagConstraints.HORIZONTAL;
        gbcLogo.gridx = 0;
        gbcLogo.gridy = 0;
        gbcLogo.gridwidth = 2;
        mainLoginPanel.add(lblSystemLogo, gbcLogo);

        JLabel lblWelcomeTitle = new JLabel("WELCOME BACK!", SwingConstants.CENTER);
        lblWelcomeTitle.setFont(new Font("Serif", Font.BOLD, 28));
        lblWelcomeTitle.setForeground(CUTE_ACCENT);
        GridBagConstraints gbcWelcome = new GridBagConstraints();
        gbcWelcome.insets = new Insets(10, 10, 10, 10);
        gbcWelcome.fill = GridBagConstraints.HORIZONTAL;
        gbcWelcome.gridx = 0;
        gbcWelcome.gridy = 1;
        gbcWelcome.gridwidth = 2;
        mainLoginPanel.add(lblWelcomeTitle, gbcWelcome);

        JLabel lblUserName = new JLabel("Username:");
        lblUserName.setForeground(Color.DARK_GRAY);
        GridBagConstraints gbcUserLabel = new GridBagConstraints();
        gbcUserLabel.insets = new Insets(10, 10, 10, 10);
        gbcUserLabel.fill = GridBagConstraints.HORIZONTAL;
        gbcUserLabel.gridx = 0;
        gbcUserLabel.gridy = 2;
        mainLoginPanel.add(lblUserName, gbcUserLabel);

        JTextField txtUserField = new JTextField(15);
        txtUserField.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gbcUserTxt = new GridBagConstraints();
        gbcUserTxt.insets = new Insets(10, 10, 10, 10);
        gbcUserTxt.fill = GridBagConstraints.HORIZONTAL;
        gbcUserTxt.gridx = 1;
        gbcUserTxt.gridy = 2;
        mainLoginPanel.add(txtUserField, gbcUserTxt);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setForeground(Color.DARK_GRAY);
        GridBagConstraints gbcPassLabel = new GridBagConstraints();
        gbcPassLabel.insets = new Insets(10, 10, 10, 10);
        gbcPassLabel.fill = GridBagConstraints.HORIZONTAL;
        gbcPassLabel.gridx = 0;
        gbcPassLabel.gridy = 3;
        mainLoginPanel.add(lblPassword, gbcPassLabel);

        JPasswordField txtPassField = new JPasswordField(15);
        txtPassField.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gbcPassTxt = new GridBagConstraints();
        gbcPassTxt.insets = new Insets(10, 10, 10, 10);
        gbcPassTxt.fill = GridBagConstraints.HORIZONTAL;
        gbcPassTxt.gridx = 1;
        gbcPassTxt.gridy = 3;
        mainLoginPanel.add(txtPassField, gbcPassTxt);

        JButton btnSubmitSignIn = createCustomButton("SIGN IN 🎀", CUTE_BTN);
        GridBagConstraints gbcSignIn = new GridBagConstraints();
        gbcSignIn.insets = new Insets(30, 10, 10, 10);
        gbcSignIn.fill = GridBagConstraints.HORIZONTAL;
        gbcSignIn.gridx = 0;
        gbcSignIn.gridy = 4;
        gbcSignIn.gridwidth = 2;
        mainLoginPanel.add(btnSubmitSignIn, gbcSignIn);

        JButton btnLinkToReg = new JButton("<html>No account? <u>Join us! ✅</u></html>");
        btnLinkToReg.setForeground(CUTE_ACCENT);
        btnLinkToReg.setBackground(CUTE_BG);
        btnLinkToReg.setOpaque(true);
        btnLinkToReg.setBorder(null);
        btnLinkToReg.setCursor(new Cursor(Cursor.HAND_CURSOR));
        GridBagConstraints gbcToReg = new GridBagConstraints();
        gbcToReg.insets = new Insets(10, 10, 10, 10);
        gbcToReg.fill = GridBagConstraints.HORIZONTAL;
        gbcToReg.gridx = 0;
        gbcToReg.gridy = 5;
        gbcToReg.gridwidth = 2;
        mainLoginPanel.add(btnLinkToReg, gbcToReg);

        btnSubmitSignIn.addActionListener(e -> {
            try {
                User usrObj = User.login(txtUserField.getText(), new String(txtPassField.getPassword()));
                if (usrObj != null) {
                    dispose();
                    new MainGUI(usrObj).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Oops! Invalid details ╥﹏╥", "Auth Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnLinkToReg.addActionListener(e -> {
            new RegisterGUI().setVisible(true);
            dispose();
        });

        add(mainLoginPanel);
    }

    private JButton createCustomButton(String t, Color c) {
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginGUI().setVisible(true));
    }
}
