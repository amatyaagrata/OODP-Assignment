package competition;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * Admin Panel GUI for managing questions and viewing reports.
 * NUCLEAR REFACTOR: No helper methods for buttons, absolute variable
 * uniqueness.
 */
public class AdminPanel extends JFrame {
    private Manager manager;
    private JTable questionTable;
    private DefaultTableModel tableModel;

    private JTextField fieldQ, fieldO1, fieldO2, fieldO3, fieldO4, fieldCor;
    private JComboBox<String> comboLevel;

    private static final Color CUTE_BG = new Color(255, 240, 245);
    private static final Color CUTE_HEADER = new Color(255, 182, 193);
    private static final Color CUTE_BTN = new Color(255, 192, 203);
    private static final Color CUTE_ACCENT = new Color(219, 112, 147);
    private static final Color COLOR_ADD = new Color(144, 238, 144);
    private static final Color COLOR_DELETE = new Color(255, 99, 71);

    public AdminPanel(Manager manager) {
        this.manager = manager;
        setTitle("✨ Admin Dashboard ✨");
        setSize(950, 850);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(CUTE_BG);

        // --- FOOTER PANEL ---
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setBackground(CUTE_BG);

        JButton btnBackToDash = new JButton("Back to Dashboard 🏠");
        btnBackToDash.setFont(new Font("Serif", Font.BOLD, 18));
        btnBackToDash.setBackground(CUTE_ACCENT);
        btnBackToDash.setForeground(Color.WHITE);
        btnBackToDash.setFocusPainted(false);
        btnBackToDash.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        btnBackToDash.addActionListener(e -> dispose());

        JButton btnExitAdmin = new JButton("Exit System ✖");
        btnExitAdmin.setFont(new Font("Serif", Font.BOLD, 18));
        btnExitAdmin.setBackground(Color.GRAY);
        btnExitAdmin.setForeground(Color.WHITE);
        btnExitAdmin.setFocusPainted(false);
        btnExitAdmin.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        btnExitAdmin.addActionListener(e -> System.exit(0));

        footerPanel.add(btnBackToDash);
        footerPanel.add(btnExitAdmin);
        add(footerPanel, BorderLayout.SOUTH);

        // --- TABBED PANE ---
        JTabbedPane mainTabs = new JTabbedPane();
        mainTabs.setFont(new Font("Serif", Font.BOLD, 14));
        mainTabs.setBackground(CUTE_BG);

        // --- TAB 1: INVENTORY ---
        JPanel invMainPanel = new JPanel(new BorderLayout());
        invMainPanel.setBackground(CUTE_BG);

        JLabel invHeader = new JLabel("✿ QUESTION INVENTORY ✿", SwingConstants.CENTER);
        invHeader.setFont(new Font("Serif", Font.BOLD, 26));
        invHeader.setForeground(Color.WHITE);
        invHeader.setOpaque(true);
        invHeader.setBackground(CUTE_HEADER);
        invHeader.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        invMainPanel.add(invHeader, BorderLayout.NORTH);

        String[] columns = { "ID", "Question", "Opt1", "Opt2", "Opt3", "Opt4", "Correct", "Level" };
        tableModel = new DefaultTableModel(columns, 0);
        questionTable = new JTable(tableModel);
        questionTable.setFont(new Font("Serif", Font.PLAIN, 15));
        questionTable.setRowHeight(30);
        questionTable.setSelectionBackground(CUTE_HEADER);
        questionTable.setGridColor(CUTE_BG);

        JScrollPane invScroll = new JScrollPane(questionTable);
        invScroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        invScroll.getViewport().setBackground(Color.WHITE);

        JPanel invCenterPanel = new JPanel(new BorderLayout());
        invCenterPanel.setOpaque(false);
        invCenterPanel.add(invScroll, BorderLayout.CENTER);

        JPanel invFormPanel = new JPanel(new GridBagLayout());
        invFormPanel.setBackground(CUTE_BG);
        invFormPanel.setBorder(BorderFactory.createTitledBorder("Add New Question"));

        GridBagConstraints gbcQ = new GridBagConstraints();
        gbcQ.insets = new Insets(5, 5, 5, 5);
        gbcQ.gridx = 0;
        gbcQ.gridy = 0;
        invFormPanel.add(new JLabel("Q:"), gbcQ);

        fieldQ = new JTextField();
        GridBagConstraints gbcQField = new GridBagConstraints();
        gbcQField.insets = new Insets(5, 5, 5, 5);
        gbcQField.fill = GridBagConstraints.HORIZONTAL;
        gbcQField.weightx = 1.0;
        gbcQField.gridx = 1;
        gbcQField.gridy = 0;
        invFormPanel.add(fieldQ, gbcQField);

        comboLevel = new JComboBox<>(new String[] { "Beginner", "Intermediate", "Advanced" });
        GridBagConstraints gbcLvl = new GridBagConstraints();
        gbcLvl.insets = new Insets(5, 5, 5, 5);
        gbcLvl.gridx = 2;
        gbcLvl.gridy = 0;
        invFormPanel.add(comboLevel, gbcLvl);

        GridBagConstraints gbcO1 = new GridBagConstraints();
        gbcO1.insets = new Insets(5, 5, 5, 5);
        gbcO1.gridx = 0;
        gbcO1.gridy = 1;
        invFormPanel.add(new JLabel("O1:"), gbcO1);

        fieldO1 = new JTextField();
        GridBagConstraints gbcO1F = new GridBagConstraints();
        gbcO1F.insets = new Insets(5, 5, 5, 5);
        gbcO1F.fill = GridBagConstraints.HORIZONTAL;
        gbcO1F.weightx = 0.5;
        gbcO1F.gridx = 1;
        gbcO1F.gridy = 1;
        invFormPanel.add(fieldO1, gbcO1F);

        GridBagConstraints gbcO2 = new GridBagConstraints();
        gbcO2.insets = new Insets(5, 5, 5, 5);
        gbcO2.gridx = 2;
        gbcO2.gridy = 1;
        invFormPanel.add(new JLabel("O2:"), gbcO2);

        fieldO2 = new JTextField();
        GridBagConstraints gbcO2F = new GridBagConstraints();
        gbcO2F.insets = new Insets(5, 5, 5, 5);
        gbcO2F.fill = GridBagConstraints.HORIZONTAL;
        gbcO2F.weightx = 0.5;
        gbcO2F.gridx = 3;
        gbcO2F.gridy = 1;
        invFormPanel.add(fieldO2, gbcO2F);

        GridBagConstraints gbcO3 = new GridBagConstraints();
        gbcO3.insets = new Insets(5, 5, 5, 5);
        gbcO3.gridx = 0;
        gbcO3.gridy = 2;
        invFormPanel.add(new JLabel("O3:"), gbcO3);

        fieldO3 = new JTextField();
        GridBagConstraints gbcO3F = new GridBagConstraints();
        gbcO3F.insets = new Insets(5, 5, 5, 5);
        gbcO3F.fill = GridBagConstraints.HORIZONTAL;
        gbcO3F.weightx = 0.5;
        gbcO3F.gridx = 1;
        gbcO3F.gridy = 2;
        invFormPanel.add(fieldO3, gbcO3F);

        GridBagConstraints gbcO4 = new GridBagConstraints();
        gbcO4.insets = new Insets(5, 5, 5, 5);
        gbcO4.gridx = 2;
        gbcO4.gridy = 2;
        invFormPanel.add(new JLabel("O4:"), gbcO4);

        fieldO4 = new JTextField();
        GridBagConstraints gbcO4F = new GridBagConstraints();
        gbcO4F.insets = new Insets(5, 5, 5, 5);
        gbcO4F.fill = GridBagConstraints.HORIZONTAL;
        gbcO4F.weightx = 0.5;
        gbcO4F.gridx = 3;
        gbcO4F.gridy = 2;
        invFormPanel.add(fieldO4, gbcO4F);

        GridBagConstraints gbcC = new GridBagConstraints();
        gbcC.insets = new Insets(5, 5, 5, 5);
        gbcC.gridx = 0;
        gbcC.gridy = 3;
        invFormPanel.add(new JLabel("Cor(0-3):"), gbcC);

        fieldCor = new JTextField();
        GridBagConstraints gbcCF = new GridBagConstraints();
        gbcCF.insets = new Insets(5, 5, 5, 5);
        gbcCF.fill = GridBagConstraints.HORIZONTAL;
        gbcCF.weightx = 0.2;
        gbcCF.gridx = 1;
        gbcCF.gridy = 3;
        invFormPanel.add(fieldCor, gbcCF);

        invCenterPanel.add(invFormPanel, BorderLayout.SOUTH);
        invMainPanel.add(invCenterPanel, BorderLayout.CENTER);

        JPanel invActionPanel = new JPanel();
        invActionPanel.setBackground(CUTE_BG);

        JButton btnRef = new JButton("Refresh 🔄");
        btnRef.setFont(new Font("Serif", Font.BOLD, 18));
        btnRef.setBackground(CUTE_BTN);
        btnRef.setForeground(Color.WHITE);
        btnRef.setFocusPainted(false);
        btnRef.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        btnRef.addActionListener(e -> refreshQuestions());

        JButton btnAddQ = new JButton("Add +");
        btnAddQ.setFont(new Font("Serif", Font.BOLD, 18));
        btnAddQ.setBackground(COLOR_ADD);
        btnAddQ.setForeground(Color.WHITE);
        btnAddQ.setFocusPainted(false);
        btnAddQ.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        btnAddQ.addActionListener(e -> addNewQuestion());

        JButton btnDelQ = new JButton("Delete 🗑");
        btnDelQ.setFont(new Font("Serif", Font.BOLD, 18));
        btnDelQ.setBackground(COLOR_DELETE);
        btnDelQ.setForeground(Color.WHITE);
        btnDelQ.setFocusPainted(false);
        btnDelQ.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        btnDelQ.addActionListener(e -> deleteSelectedQuestion());

        invActionPanel.add(btnRef);
        invActionPanel.add(btnAddQ);
        invActionPanel.add(btnDelQ);
        invMainPanel.add(invActionPanel, BorderLayout.SOUTH);

        // --- TAB 2: ANALYTICS ---
        JPanel anaMainPanel = new JPanel(new BorderLayout());
        anaMainPanel.setBackground(CUTE_BG);

        JLabel anaHeader = new JLabel("✿ PERFORMANCE ANALYTICS ✿", SwingConstants.CENTER);
        anaHeader.setFont(new Font("Serif", Font.BOLD, 26));
        anaHeader.setForeground(Color.WHITE);
        anaHeader.setOpaque(true);
        anaHeader.setBackground(CUTE_HEADER);
        anaHeader.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        anaMainPanel.add(anaHeader, BorderLayout.NORTH);

        JPanel tableCont = new JPanel(new BorderLayout());
        tableCont.setBackground(Color.WHITE);
        tableCont.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] cols = { "ID", "Name", "Level", "Scores", "Overall Score" };
        DefaultTableModel analyticsDataModel = new DefaultTableModel(cols, 0);
        JTable analyticsTbl = new JTable(analyticsDataModel);
        analyticsTbl.setFont(new Font("Serif", Font.PLAIN, 15));
        analyticsTbl.setRowHeight(25);
        tableCont.add(new JScrollPane(analyticsTbl), BorderLayout.CENTER);

        JTextArea summaryArea = new JTextArea(10, 30);
        summaryArea.setEditable(false);
        summaryArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        summaryArea.setBackground(new Color(255, 255, 240));
        tableCont.add(new JScrollPane(summaryArea), BorderLayout.SOUTH);

        JPanel btnPanelAna = new JPanel(new FlowLayout());
        btnPanelAna.setOpaque(false);

        JButton btnGenReports = new JButton("Generate Summary Reports ✨");
        btnGenReports.setFont(new Font("Serif", Font.BOLD, 18));
        btnGenReports.setBackground(CUTE_ACCENT);
        btnGenReports.setForeground(Color.WHITE);
        btnGenReports.setFocusPainted(false);
        btnGenReports.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));

        JButton btnSearchID = new JButton("Search Competitor ID 🔍");
        btnSearchID.setFont(new Font("Serif", Font.BOLD, 18));
        btnSearchID.setBackground(CUTE_BTN);
        btnSearchID.setForeground(Color.WHITE);
        btnSearchID.setFocusPainted(false);
        btnSearchID.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));

        btnSearchID.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog(this, "Enter Competitor ID:");
            if (idStr != null && !idStr.isEmpty()) {
                try {
                    int id = Integer.parseInt(idStr);
                    Competitor cFound = manager.getCompetitorList().findById(id);
                    if (cFound != null) {
                        JOptionPane.showMessageDialog(this, cFound.getShortDetails(), "Competitor Found",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "No competitor found with ID " + id, "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid ID format.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnGenReports.addActionListener(e -> {
            try {
                manager.initialize();
                analyticsDataModel.setRowCount(0);
                for (Competitor comp : manager.getCompetitorList().getCompetitors()) {
                    StringBuilder scB = new StringBuilder();
                    for (int sVal : comp.getScoreArray())
                        scB.append(sVal).append(" ");
                    analyticsDataModel.addRow(new Object[] {
                            comp.getCompetitorID(),
                            comp.getCompetitorName().getFullName(),
                            comp.getLevel(),
                            scB.toString().trim(),
                            String.format("%.1f", comp.getOverallScore())
                    });
                }
                StringBuilder sb = new StringBuilder();
                sb.append("--- STATISTICAL SUMMARY ---\n");
                sb.append("Total Competitors: ").append(manager.getCompetitorList().getTotalCompetitors()).append("\n");
                Competitor topP = manager.getCompetitorList().getTopPerformer();
                if (topP != null) {
                    sb.append("Top Performer: ").append(topP.getCompetitorName().getFullName())
                            .append(" (Score: ").append(String.format("%.1f", topP.getOverallScore())).append(")\n");
                }
                sb.append("\nIndividual Score Frequencies:\n");
                Map<Integer, Integer> freqsMap = manager.getCompetitorList().getScoreFrequencies();
                for (int iFreq = 0; iFreq <= 5; iFreq++) {
                    sb.append("Score ").append(iFreq).append(": ").append(freqsMap.getOrDefault(iFreq, 0))
                            .append(" times\n");
                }
                summaryArea.setText(sb.toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnPanelAna.add(btnGenReports);
        btnPanelAna.add(btnSearchID);
        anaMainPanel.add(tableCont, BorderLayout.CENTER);
        anaMainPanel.add(btnPanelAna, BorderLayout.SOUTH);

        mainTabs.addTab("✿ Questions", invMainPanel);
        mainTabs.addTab("✿ Analytics", anaMainPanel);
        add(mainTabs, BorderLayout.CENTER);

        refreshQuestions();
    }

    private void addNewQuestion() {
        try {
            String qText = fieldQ.getText();
            String[] optsArr = { fieldO1.getText(), fieldO2.getText(), fieldO3.getText(), fieldO4.getText() };
            String lvlStr = (String) comboLevel.getSelectedItem();
            int cVal = Integer.parseInt(fieldCor.getText());
            char cChar = (char) ('A' + cVal);
            Question newQuestInst = new Question(0, qText, optsArr, cChar, lvlStr, "Java");
            newQuestInst.saveToDB();
            refreshQuestions();
            fieldQ.setText("");
            fieldO1.setText("");
            fieldO2.setText("");
            fieldO3.setText("");
            fieldO4.setText("");
            fieldCor.setText("");
            JOptionPane.showMessageDialog(this, "Question Added! ✨");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void deleteSelectedQuestion() {
        int rowIdx = questionTable.getSelectedRow();
        if (rowIdx == -1) {
            JOptionPane.showMessageDialog(this, "Select a question!");
            return;
        }
        int pidVal = (int) tableModel.getValueAt(rowIdx, 0);
        int confVal = JOptionPane.showConfirmDialog(this, "Delete question " + pidVal + "?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (confVal == JOptionPane.YES_OPTION) {
            try {
                Question.deleteById(pidVal);
                refreshQuestions();
                JOptionPane.showMessageDialog(this, "Deleted! ✿");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
    }

    private void refreshQuestions() {
        tableModel.setRowCount(0);
        try {
            List<Question> qListAll = Question.loadAll();
            for (Question qObj : qListAll) {
                String[] oArr = qObj.getOptions();
                tableModel.addRow(new Object[] {
                        qObj.getId(), qObj.getText(), oArr[0], oArr[1], oArr[2], oArr[3],
                        (int) (qObj.getCorrectAnswer() - 'A'), qObj.getLevel()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}