

public class SmartExpenseTracker {
    public static void main(String[] args) {

        System.out.println("Welcome to Smart Expense & Budget Tracker!");

        Expense e1 = new Expense("Lunch", 150, "Food", "02-12-2026");
        e1.displayExpense();

        Budget b1 = new Budget(10000);
        b1.displayBudget();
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