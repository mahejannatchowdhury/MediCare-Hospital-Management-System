
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SmartExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static double totalExpense = 0;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Smart Expense & Budget Tracker");

        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(240, 244, 250));
        frame.setLocationRelativeTo(null);

        JLabel heading = new JLabel("Smart Expense & Budget Tracker");
        heading.setBounds(150, 30, 500, 50);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(new Color(25, 45, 85));
        heading.setHorizontalAlignment(JLabel.CENTER);
        frame.add(heading);
        JLabel totalLabel = new JLabel("Total Expense: 0.0 Tk");
        totalLabel.setBounds(180, 475, 450, 35);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setForeground(new Color(25, 45, 85));
        totalLabel.setHorizontalAlignment(JLabel.CENTER);
        frame.add(totalLabel);
        JLabel remainingLabel = new JLabel("Remaining Budget: 0.0 Tk");
        remainingLabel.setBounds(180, 515, 450, 35);
        remainingLabel.setFont(new Font("Arial", Font.BOLD, 18));
        remainingLabel.setForeground(new Color(20, 130, 90));
        remainingLabel.setHorizontalAlignment(JLabel.CENTER);
        frame.add(remainingLabel);

        JLabel budgetLabel = new JLabel("Monthly Budget:");
        budgetLabel.setBounds(100, 120, 200, 30);
        budgetLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(budgetLabel);

        JTextField budgetField = new JTextField();
        budgetField.setBounds(270, 120, 200, 30);
        frame.add(budgetField);
        budgetField.setFont(new Font("Arial", Font.PLAIN, 15));
        budgetField.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 210)));

        JLabel expenseLabel = new JLabel("Expense Name:");
        expenseLabel.setBounds(100, 180, 150, 30);
        expenseLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(expenseLabel);

        JTextField expenseField = new JTextField();
        expenseField.setBounds(270, 180, 200, 30);
        frame.add(expenseField);
        expenseField.setFont(new Font("Arial", Font.PLAIN, 15));
        expenseField.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 210)));

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(100, 240, 150, 30);
        amountLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(amountLabel);

        JTextField amountField = new JTextField();
        amountField.setBounds(270, 240, 200, 30);
        frame.add(amountField);
        amountField.setFont(new Font("Arial", Font.PLAIN, 15));
        amountField.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 210)));

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(100, 300, 150, 30);
        categoryLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(categoryLabel);

        JTextField categoryField = new JTextField();
        categoryField.setBounds(270, 300, 200, 30);
        frame.add(categoryField);
        categoryField.setFont(new Font("Arial", Font.PLAIN, 15));
        categoryField.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 210)));

        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setBounds(100, 360, 150, 30);
        dateLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(dateLabel);

        JTextField dateField = new JTextField();
        dateField.setBounds(270, 360, 200, 30);
        frame.add(dateField);
        dateField.setFont(new Font("Arial", Font.PLAIN, 15));
        dateField.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 210)));

        JButton addButton = new JButton("Add Expense");
        addButton.setBounds(270, 420, 200, 45);
        addButton.setFont(new Font("Arial", Font.BOLD, 16));
        addButton.setBackground(new Color(40, 90, 160));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createEmptyBorder());
        frame.add(addButton);

        addButton.addActionListener(e -> {

            String name = expenseField.getText();
            String amountText = amountField.getText();
            String category = categoryField.getText();
            String date = dateField.getText();
            String budgetText = budgetField.getText();

            if (name.isEmpty() || amountText.isEmpty()
                    || category.isEmpty() || date.isEmpty()
                    || budgetText.isEmpty()) {

                JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
                return;
            }

            try {

                double amount = Double.parseDouble(amountText);
                double budget = Double.parseDouble(budgetText);

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Amount must be greater than 0.");
                    return;
                }

                Expense expense = new Expense(name, amount, category, date);
                expenses.add(expense);

                totalExpense += amount;

                totalLabel.setText("Total Expense: " + totalExpense + " Tk");
                double remainingBudget = budget - totalExpense;

                remainingLabel.setText("Remaining Budget: " + remainingBudget + " Tk");

                if (remainingBudget < 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Warning! You have exceeded your monthly budget.");
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Expense added successfully!");
                }

                expenseField.setText("");
                amountField.setText("");
                categoryField.setText("");
                dateField.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(frame,
                        "Please enter a valid amount.");
            }
        });

        frame.setVisible(true);
    }
}

class Expense {

    private String name;
    private double amount;
    private String category;
    private String date;

    public Expense(String name, double amount, String category, String date) {
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDate() {
        return date;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void displayExpense() {
        System.out.println("Expense: " + name);
        System.out.println("Amount: " + amount);
        System.out.println("Category: " + category);
        System.out.println("Date: " + date);
    }
}

class Budget {

    private double monthlyBudget;

    public Budget(double monthlyBudget) {
        this.monthlyBudget = monthlyBudget;
    }

    public double getMonthlyBudget() {
        return monthlyBudget;
    }

    public void setMonthlyBudget(double monthlyBudget) {
        this.monthlyBudget = monthlyBudget;
    }

    public void displayBudget() {
        System.out.println("Monthly Budget: " + monthlyBudget);
    }
}
