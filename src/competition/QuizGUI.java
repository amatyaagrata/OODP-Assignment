package competition;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

/**
 * Quiz GUI for players.
 * NUCLEAR REFACTOR: No helper methods, absolute variable uniqueness for
 * WindowBuilder.
 * Implements 5 rounds of 5 questions each.
 */
public class QuizGUI extends JFrame {
    private Manager manager;
    private Competitor activeCompetitor;
    private List<Question> challengeQuestions;
    private int currentRound = 0;
    private int currentQuestIndex = 0;
    private int scoreInRound = 0;
    private int[] roundScoresArray = new int[5];

    private JPanel mainCardPanel;
    private CardLayout quizCardLayout;
    private JTextField regIDField, regFirstNameField, regLastNameField;

    private static final Color CUTE_BG = new Color(255, 240, 245);
    private static final Color CUTE_HEADER = new Color(255, 182, 193);
    private static final Color CUTE_BTN = new Color(255, 192, 203);
    private static final Color CUTE_ACCENT = new Color(219, 112, 147);

    public QuizGUI(Manager manager) {
        this.manager = manager;
        this.quizCardLayout = new CardLayout();
        this.mainCardPanel = new JPanel(quizCardLayout);
        this.mainCardPanel.setBackground(CUTE_BG);

        setTitle("🌸 Quiz Challenge: 5 Rounds! 🌸");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- REGISTRATION VIEW ---
        JPanel regWrap = new JPanel(new BorderLayout());
        regWrap.setBackground(CUTE_BG);

        JLabel regHdr = new JLabel("✿ PLAYER REGISTRATION ✿", SwingConstants.CENTER);
        regHdr.setFont(new Font("Serif", Font.BOLD, 28));
        regHdr.setForeground(Color.WHITE);
        regHdr.setOpaque(true);
        regHdr.setBackground(CUTE_HEADER);
        regHdr.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        regWrap.add(regHdr, BorderLayout.NORTH);

        JPanel regBody = new JPanel(new GridBagLayout());
        regBody.setBackground(CUTE_BG);
        regBody.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        GridBagConstraints gcIDL = new GridBagConstraints();
        gcIDL.insets = new Insets(12, 12, 12, 12);
        gcIDL.gridx = 0;
        gcIDL.gridy = 0;
        regBody.add(new JLabel("ID Number:"), gcIDL);

        regIDField = new JTextField(12);
        regIDField.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gcIDT = new GridBagConstraints();
        gcIDT.insets = new Insets(12, 12, 12, 12);
        gcIDT.fill = GridBagConstraints.HORIZONTAL;
        gcIDT.gridx = 1;
        gcIDT.gridy = 0;
        regBody.add(regIDField, gcIDT);

        GridBagConstraints gcFRL = new GridBagConstraints();
        gcFRL.insets = new Insets(12, 12, 12, 12);
        gcFRL.gridx = 0;
        gcFRL.gridy = 1;
        regBody.add(new JLabel("First Name:"), gcFRL);

        regFirstNameField = new JTextField(18);
        regFirstNameField.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gcfRT = new GridBagConstraints();
        gcfRT.insets = new Insets(12, 12, 12, 12);
        gcfRT.fill = GridBagConstraints.HORIZONTAL;
        gcfRT.gridx = 1;
        gcfRT.gridy = 1;
        regBody.add(regFirstNameField, gcfRT);

        GridBagConstraints gcLSL = new GridBagConstraints();
        gcLSL.insets = new Insets(12, 12, 12, 12);
        gcLSL.gridx = 0;
        gcLSL.gridy = 2;
        regBody.add(new JLabel("Last Name:"), gcLSL);

        regLastNameField = new JTextField(18);
        regLastNameField.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gcLST = new GridBagConstraints();
        gcLST.insets = new Insets(12, 12, 12, 12);
        gcLST.fill = GridBagConstraints.HORIZONTAL;
        gcLST.gridx = 1;
        gcLST.gridy = 2;
        regBody.add(regLastNameField, gcLST);

        // Age
        GridBagConstraints gcAGL = new GridBagConstraints();
        gcAGL.insets = new Insets(12, 12, 12, 12);
        gcAGL.gridx = 0;
        gcAGL.gridy = 3;
        regBody.add(new JLabel("Age:"), gcAGL);

        JTextField regAgeField = new JTextField(5);
        regAgeField.setBorder(BorderFactory.createLineBorder(CUTE_HEADER));
        GridBagConstraints gcAGT = new GridBagConstraints();
        gcAGT.insets = new Insets(12, 12, 12, 12);
        gcAGT.fill = GridBagConstraints.HORIZONTAL;
        gcAGT.gridx = 1;
        gcAGT.gridy = 3;
        regBody.add(regAgeField, gcAGT);

        JButton btnGoNext = new JButton("START CHALLENGE 🎀");
        btnGoNext.setFont(new Font("Serif", Font.BOLD, 17));
        btnGoNext.setBackground(CUTE_BTN);
        btnGoNext.setOpaque(true);
        btnGoNext.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        GridBagConstraints gcNextB = new GridBagConstraints();
        gcNextB.insets = new Insets(12, 12, 12, 12);
        gcNextB.fill = GridBagConstraints.HORIZONTAL;
        gcNextB.gridx = 1;
        gcNextB.gridy = 4;
        regBody.add(btnGoNext, gcNextB);

        JButton btnCloseView = new JButton("EXIT ✖");
        btnCloseView.setFont(new Font("Serif", Font.BOLD, 17));
        btnCloseView.setBackground(Color.GRAY);
        btnCloseView.setOpaque(true);
        btnCloseView.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        GridBagConstraints gcExitB = new GridBagConstraints();
        gcExitB.insets = new Insets(12, 12, 12, 12);
        gcExitB.fill = GridBagConstraints.HORIZONTAL;
        gcExitB.gridx = 1;
        gcExitB.gridy = 5;
        regBody.add(btnCloseView, gcExitB);

        btnGoNext.addActionListener(e -> {
            try {
                int idNum = Integer.parseInt(regIDField.getText());
                int ageVal = 20;
                try {
                    String aStr = regAgeField.getText();
                    if (!aStr.isEmpty())
                        ageVal = Integer.parseInt(aStr);
                } catch (Exception ex) {
                }

                activeCompetitor = new Competitor(idNum,
                        new Name(regFirstNameField.getText(), regLastNameField.getText()), "Pending", ageVal, "Global",
                        roundScoresArray);
                quizCardLayout.show(mainCardPanel, "LevelSelection");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid ID! (◕‿◕)");
            }
        });
        btnCloseView.addActionListener(e -> dispose());
        regWrap.add(regBody, BorderLayout.CENTER);
        mainCardPanel.add(regWrap, "Registration");

        // --- DIFFICULTY VIEW ---
        JPanel diffPanel = new JPanel(new GridLayout(6, 1, 15, 15));
        diffPanel.setBackground(CUTE_BG);
        diffPanel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        JLabel lblDiffTitle = new JLabel("✨ CHOOSE DIFFICULTY ✨", SwingConstants.CENTER);
        lblDiffTitle.setFont(new Font("Serif", Font.BOLD, 24));
        lblDiffTitle.setForeground(CUTE_ACCENT);

        JButton btnBeg = new JButton("BEGINNER ✿");
        btnBeg.setFont(new Font("Serif", Font.BOLD, 17));
        btnBeg.setBackground(CUTE_HEADER);
        btnBeg.setOpaque(true);
        btnBeg.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));

        JButton btnInt = new JButton("INTERMEDIATE ✿");
        btnInt.setFont(new Font("Serif", Font.BOLD, 17));
        btnInt.setBackground(CUTE_HEADER);
        btnInt.setOpaque(true);
        btnInt.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));

        JButton btnAdv = new JButton("ADVANCED ✿");
        btnAdv.setFont(new Font("Serif", Font.BOLD, 17));
        btnAdv.setBackground(CUTE_HEADER);
        btnAdv.setOpaque(true);
        btnAdv.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));

        JButton btnGoBackWrap = new JButton("BACK 🏠");
        btnGoBackWrap.setFont(new Font("Serif", Font.BOLD, 17));
        btnGoBackWrap.setBackground(CUTE_ACCENT);
        btnGoBackWrap.setOpaque(true);
        btnGoBackWrap.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));

        btnBeg.addActionListener(e -> startFullChallenge("Beginner"));
        btnInt.addActionListener(e -> startFullChallenge("Intermediate"));
        btnAdv.addActionListener(e -> startFullChallenge("Advanced"));
        btnGoBackWrap.addActionListener(e -> quizCardLayout.show(mainCardPanel, "Registration"));

        diffPanel.add(lblDiffTitle);
        diffPanel.add(btnBeg);
        diffPanel.add(btnInt);
        diffPanel.add(btnAdv);
        diffPanel.add(btnGoBackWrap);
        mainCardPanel.add(diffPanel, "LevelSelection");

        add(mainCardPanel);
    }

    private void startFullChallenge(String difficultyLevel) {
        activeCompetitor.setLevel(difficultyLevel);
        try {
            challengeQuestions = Question.loadByLevel(difficultyLevel);
            if (challengeQuestions.size() < 25) {
                JOptionPane.showMessageDialog(this,
                        "Need 25 questions for 5 rounds! Found: " + challengeQuestions.size());
                return;
            }
            Collections.shuffle(challengeQuestions);
            currentRound = 0;
            launchRound();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage());
        }
    }

    private void launchRound() {
        currentQuestIndex = 0;
        scoreInRound = 0;
        presentQuest();
    }

    private void presentQuest() {
        if (currentQuestIndex >= 5) {
            roundScoresArray[currentRound] = scoreInRound;
            currentRound++;
            if (currentRound < 5) {
                showIntermediateResult();
            } else {
                showGrandTotal();
            }
            return;
        }

        Question qObj = challengeQuestions.get((currentRound * 5) + currentQuestIndex);
        JPanel qMainPanel = new JPanel(new BorderLayout());
        qMainPanel.setBackground(CUTE_BG);

        JLabel qHeaderLbl = new JLabel("✿ ROUND " + (currentRound + 1) + " | Q" + (currentQuestIndex + 1) + " ✿",
                SwingConstants.CENTER);
        qHeaderLbl.setFont(new Font("Serif", Font.BOLD, 22));
        qHeaderLbl.setOpaque(true);
        qHeaderLbl.setBackground(CUTE_HEADER);
        qHeaderLbl.setForeground(Color.WHITE);
        qHeaderLbl.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        qMainPanel.add(qHeaderLbl, BorderLayout.NORTH);

        JPanel qContentPanel = new JPanel(new BorderLayout());
        qContentPanel.setOpaque(false);
        qContentPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        JLabel qTextLbl = new JLabel("<html><div style='width:420px;'>" + qObj.getText() + "</div></html>");
        qTextLbl.setFont(new Font("Serif", Font.BOLD, 20));
        qTextLbl.setForeground(CUTE_ACCENT);
        qContentPanel.add(qTextLbl, BorderLayout.NORTH);

        JPanel qOptionsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        qOptionsPanel.setOpaque(false);
        String[] optsData = qObj.getOptions();
        char[] optionIDs = { 'A', 'B', 'C', 'D' };
        for (int i = 0; i < 4; i++) {
            final char selection = optionIDs[i];
            JButton btnOptChoice = new JButton(optionIDs[i] + ": " + optsData[i]);
            btnOptChoice.setFont(new Font("Serif", Font.BOLD, 17));
            btnOptChoice.setBackground(Color.WHITE);
            btnOptChoice.setOpaque(true);
            btnOptChoice.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                    BorderFactory.createEmptyBorder(10, 20, 10, 20)));
            btnOptChoice.setForeground(Color.DARK_GRAY);
            btnOptChoice.setHorizontalAlignment(SwingConstants.LEFT);
            btnOptChoice.addActionListener(e -> {
                if (selection == qObj.getCorrectAnswer())
                    scoreInRound++;
                currentQuestIndex++;
                presentQuest();
            });
            qOptionsPanel.add(btnOptChoice);
        }
        qContentPanel.add(qOptionsPanel, BorderLayout.CENTER);
        qMainPanel.add(qContentPanel, BorderLayout.CENTER);

        mainCardPanel.add(qMainPanel, "GameQ" + currentRound + "_" + currentQuestIndex);
        quizCardLayout.show(mainCardPanel, "GameQ" + currentRound + "_" + currentQuestIndex);
    }

    private void showIntermediateResult() {
        JPanel roundResPanel = new JPanel(new GridBagLayout());
        roundResPanel.setBackground(CUTE_BG);
        JLabel lblIntScore = new JLabel(
                "<html><div style='text-align:center; color:#DB7093;'><h2>ROUND " + currentRound + " OVER!</h2>" +
                        "Scored: <b>" + scoreInRound + " / 5</b><br>Get ready for Next Round!</div></html>");

        JButton btnStartNextRnd = new JButton("CONTINUE TO ROUND " + (currentRound + 1) + " ✨");
        btnStartNextRnd.setFont(new Font("Serif", Font.BOLD, 17));
        btnStartNextRnd.setBackground(CUTE_BTN);
        btnStartNextRnd.setOpaque(true);
        btnStartNextRnd.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        btnStartNextRnd.addActionListener(e -> launchRound());

        GridBagConstraints gInter1 = new GridBagConstraints();
        gInter1.gridx = 0;
        gInter1.gridy = 0;
        roundResPanel.add(lblIntScore, gInter1);
        GridBagConstraints gInter2 = new GridBagConstraints();
        gInter2.gridy = 1;
        gInter2.insets = new Insets(25, 0, 0, 0);
        roundResPanel.add(btnStartNextRnd, gInter2);

        mainCardPanel.add(roundResPanel, "BetweenRounds" + currentRound);
        quizCardLayout.show(mainCardPanel, "BetweenRounds" + currentRound);
    }

    private void showGrandTotal() {
        activeCompetitor.setScoreArray(roundScoresArray);
        try {
            activeCompetitor.saveToDB();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        JPanel finalSummaryPanel = new JPanel(new GridBagLayout());
        finalSummaryPanel.setBackground(CUTE_BG);
        StringBuilder finalMsg = new StringBuilder(
                "<html><div style='text-align:center; color:#DB7093;'><h1>✿ FINAL CHALLENGE RESULTS ✿</h1>");
        for (int j = 0; j < 5; j++)
            finalMsg.append("<p>Round ").append(j + 1).append(" Performance: <b>").append(roundScoresArray[j])
                    .append(" / 5</b></p>");
        finalMsg.append("<br><h2>Overall Cumulative: ")
                .append(String.format("%.1f", activeCompetitor.getOverallScore())).append("</h2></div></html>");

        JLabel lblGrandSummary = new JLabel(finalMsg.toString());
        JButton btnCloseChallenge = new JButton("SAVE & QUIT ✨");
        btnCloseChallenge.setFont(new Font("Serif", Font.BOLD, 17));
        btnCloseChallenge.setBackground(CUTE_BTN);
        btnCloseChallenge.setOpaque(true);
        btnCloseChallenge.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        btnCloseChallenge.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "✿ Thank you for playing! ✿\nYour scores are safe and sound! ✨\nSee you next time! (◕‿◕) ♡",
                    "Yippee! ✨", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        });

        GridBagConstraints gFinal1 = new GridBagConstraints();
        gFinal1.gridx = 0;
        gFinal1.gridy = 0;
        finalSummaryPanel.add(lblGrandSummary, gFinal1);
        GridBagConstraints gFinal2 = new GridBagConstraints();
        gFinal2.gridy = 1;
        gFinal2.insets = new Insets(30, 0, 0, 0);
        finalSummaryPanel.add(btnCloseChallenge, gFinal2);

        mainCardPanel.add(finalSummaryPanel, "FinalScreen");
        quizCardLayout.show(mainCardPanel, "FinalScreen");
    }

    public void setPlayer(Integer idVal) {
        if (idVal != null) {
            try {
                activeCompetitor = Competitor.loadFromDB(idVal);
                quizCardLayout.show(mainCardPanel, "LevelSelection");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
