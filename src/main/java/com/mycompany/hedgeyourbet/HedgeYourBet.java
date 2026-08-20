package com.mycompany.hedgeyourbet;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * HedgeYourBet.java
 *
 * A quiz game with five questions that all share the same three possible
 * multiple-choice answers. The user selects one, two, or all three answers
 * using JCheckBoxes, depending on how confident they are:
 *   - 1 box selected and correct  -> 5 points
 *   - 2 boxes selected and correct -> 2 points
 *   - 3 boxes selected (always "correct") -> 1 point
 *   - fewer than 3 boxes selected and incorrect -> 0 points
 *
 * Maximum possible score: 25 points (5 points x 5 questions).
 */
public class HedgeYourBet extends JFrame implements ActionListener
{
    // Five questions, all sharing the same three possible answers.
    private final String[] questions = {
        "Which language runs on the Java Virtual Machine (JVM)?",
        "Which language uses indentation to define code blocks instead of curly braces?",
        "Which language was created by Bjarne Stroustrup?",
        "Which language was historically the primary language for native Android app development?",
        "Which language is especially popular for data science and artificial intelligence?"
    };

    // The three possible answers for every question.
    private final String[] choices = { "Java", "Python", "C++" };

    // Index into choices[] holding the correct answer for each question.
    private final int[] correctAnswer = { 0, 1, 2, 0, 1 };

    private int currentQuestion = 0;
    private int totalScore = 0;

    private JLabel questionLabel;
    private JCheckBox[] checkBoxes;
    private JButton submitButton;
    private JLabel messageLabel;

    public HedgeYourBet()
    {
        super("Hedge Your Bet");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        questionLabel = new JLabel();
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(questionLabel, BorderLayout.NORTH);

        JPanel checkPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        checkBoxes = new JCheckBox[3];
        for (int i = 0; i < 3; i++)
        {
            checkBoxes[i] = new JCheckBox(choices[i]);
            checkPanel.add(checkBoxes[i]);
        }
        add(checkPanel, BorderLayout.CENTER);

        submitButton = new JButton("Submit Answer");
        submitButton.addActionListener(this);

        messageLabel = new JLabel(" ", SwingConstants.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(submitButton, BorderLayout.NORTH);
        southPanel.add(messageLabel, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);

        displayQuestion();

        setSize(500, 200);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Shows the current question and clears the check boxes.
    private void displayQuestion()
    {
        questionLabel.setText("<html><body style='width:400px'>" +
                (currentQuestion + 1) + ". " + questions[currentQuestion] + "</body></html>");
        for (JCheckBox box : checkBoxes)
            box.setSelected(false);
        messageLabel.setText(" ");
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        int numSelected = 0;
        boolean correctSelected = false;

        for (int i = 0; i < 3; i++)
        {
            if (checkBoxes[i].isSelected())
            {
                numSelected++;
                if (i == correctAnswer[currentQuestion])
                    correctSelected = true;
            }
        }

        if (numSelected == 0)
        {
            JOptionPane.showMessageDialog(this,
                    "Please select at least one answer before submitting.");
            return;
        }

        int pointsEarned = 0;
        if (correctSelected)
        {
            if (numSelected == 1)
                pointsEarned = 5;
            else if (numSelected == 2)
                pointsEarned = 2;
            else if (numSelected == 3)
                pointsEarned = 1;
        }
        // else: incorrect with fewer than 3 boxes selected -> 0 points

        totalScore += pointsEarned;
        currentQuestion++;

        if (currentQuestion < questions.length)
            displayQuestion();
        else
            endGame();
    }

    // Ends the quiz, shows the final score and message.
    private void endGame()
    {
        String resultMessage;
        if (totalScore > 21)
            resultMessage = "Fantastic!";
        else if (totalScore > 15)
            resultMessage = "Very good";
        else
            resultMessage = "OK";

        JOptionPane.showMessageDialog(this,
                "Quiz complete!\nYour score: " + totalScore + " out of 25\n" + resultMessage);

        System.exit(0);
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(HedgeYourBet::new);
    }
}
