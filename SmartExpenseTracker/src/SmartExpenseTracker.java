
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SmartExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static double totalExpense = 0;
    static ArrayList<Patient> patients = new ArrayList<>();

    public static void main(String[] args) {

        JFrame frame = new JFrame("MediCare - Hospital Management System");

        JButton patientButton = new JButton("Patient Registration");

        patientButton.setBounds(270, 80, 200, 35);
        patientButton.setFont(new Font("Arial", Font.BOLD, 15));
        patientButton.setBackground(new Color(20, 130, 90));
        patientButton.setForeground(Color.WHITE);
        patientButton.setFocusPainted(false);

        frame.add(patientButton);

        patientButton.addActionListener(e -> {

            JTextField idField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField ageField = new JTextField();
            JTextField genderField = new JTextField();
            JTextField phoneField = new JTextField();
            JTextField addressField = new JTextField();
            JTextField bloodField = new JTextField();
            JTextField diseaseField = new JTextField();

            JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));

            panel.add(new JLabel("Patient ID:"));
            panel.add(idField);

            panel.add(new JLabel("Patient Name:"));
            panel.add(nameField);

            panel.add(new JLabel("Age:"));
            panel.add(ageField);

            panel.add(new JLabel("Gender:"));
            panel.add(genderField);

            panel.add(new JLabel("Phone:"));
            panel.add(phoneField);

            panel.add(new JLabel("Address:"));
            panel.add(addressField);

            panel.add(new JLabel("Blood Group:"));
            panel.add(bloodField);

            panel.add(new JLabel("Disease:"));
            panel.add(diseaseField);

            int result = JOptionPane.showConfirmDialog(
                    frame, panel, "Patient Registration",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {

                try {
                    String id = idField.getText();
                    String name = nameField.getText();
                    int age = Integer.parseInt(ageField.getText());
                    String gender = genderField.getText();
                    String phone = phoneField.getText();
                    String address = addressField.getText();
                    String blood = bloodField.getText();
                    String disease = diseaseField.getText();

                    if (id.isEmpty() || name.isEmpty() || gender.isEmpty()
                            || phone.isEmpty() || address.isEmpty()
                            || blood.isEmpty() || disease.isEmpty() || age <= 0) {

                        JOptionPane.showMessageDialog(frame,
                                "Please enter valid information.");
                        return;
                    }

                    Patient patient = new Patient(
                            id, name, age, gender, phone,
                            address, blood, disease
                    );

                    patients.add(patient);

                    JOptionPane.showMessageDialog(frame,
                            "Patient registered successfully!");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter a valid age.");
                }
            }
        });

        JButton viewPatientsButton = new JButton("View Patients");

        viewPatientsButton.setBounds(490, 80, 180, 35);
        viewPatientsButton.setFont(new Font("Arial", Font.BOLD, 15));
        viewPatientsButton.setBackground(new Color(40, 90, 160));
        viewPatientsButton.setForeground(Color.WHITE);
        viewPatientsButton.setFocusPainted(false);

        frame.add(viewPatientsButton);

        viewPatientsButton.addActionListener(e -> {

            if (patients.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "No patients registered yet.");
                return;
            }

            StringBuilder details = new StringBuilder();

            for (Patient p : patients) {

                details.append("Patient ID: ").append(p.getPatientID()).append("\n");
                details.append("Name: ").append(p.getName()).append("\n");
                details.append("Age: ").append(p.getAge()).append("\n");
                details.append("Gender: ").append(p.getGender()).append("\n");
                details.append("Phone: ").append(p.getPhone()).append("\n");
                details.append("Address: ").append(p.getAddress()).append("\n");
                details.append("Blood Group: ").append(p.getBloodGroup()).append("\n");
                details.append("Disease: ").append(p.getDisease()).append("\n");
                details.append("----------------------------\n");
            }

            JTextArea textArea = new JTextArea(details.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Arial", Font.PLAIN, 14));

            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 350));

            JOptionPane.showMessageDialog(frame, scrollPane,
                    "Patient Records", JOptionPane.INFORMATION_MESSAGE);
        });



        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(240, 244, 250));
        frame.setLocationRelativeTo(null);

        JLabel heading = new JLabel("MediCare Hospital Management");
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

        JLabel expenseLabel = new JLabel("Expense Name:");
        expenseLabel.setBounds(100, 180, 150, 30);
        expenseLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(expenseLabel);

        JTextField expenseField = new JTextField();
        expenseField.setBounds(270, 180, 200, 30);
        frame.add(expenseField);


        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(100, 240, 150, 30);
        amountLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(amountLabel);

        JTextField amountField = new JTextField();
        amountField.setBounds(270, 240, 200, 30);
        frame.add(amountField);


        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(100, 300, 150, 30);
        categoryLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(categoryLabel);

        String[] categories = {
                "Medicine",
                "Doctor Fee",
                "Medical Test",
                "Room Charge",
                "Other"
        };

        JComboBox<String> categoryField = new JComboBox<>(categories);
        categoryField.setBounds(270, 300, 200, 30);
        categoryField.setFont(new Font("Arial", Font.PLAIN, 15));
        frame.add(categoryField);



        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setBounds(100, 360, 150, 30);
        dateLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(dateLabel);

        JTextField dateField = new JTextField();
        dateField.setBounds(270, 360, 200, 30);
        frame.add(dateField);


        JButton addButton = new JButton("Add Expense");
        addButton.setBounds(270, 421, 200, 45);
        addButton.setFont(new Font("Arial", Font.BOLD, 16));
        addButton.setBackground(new Color(40, 90, 160));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createEmptyBorder());
        frame.add(addButton);

        addButton.addActionListener(e -> {

            String name = expenseField.getText();
            String amountText = amountField.getText();
            String category = (String) categoryField.getSelectedItem();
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
                categoryField.setSelectedIndex(0);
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

class Patient {

    private String patientID;
    private String name;
    private int age;
    private String gender;
    private String phone;
    private String address;
    private String bloodGroup;
    private String disease;

    public Patient(String patientID, String name, int age,
                   String gender, String phone, String address,
                   String bloodGroup, String disease) {

        this.patientID = patientID;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.bloodGroup = bloodGroup;
        this.disease = disease;
    }

    public String getPatientID() {
        return patientID;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getDisease() {
        return disease;
    }
}
