import java.util.*;

class ExpenseManager {

    List<Expense> expenses = new ArrayList<>();

    public void addExpense(Expense e) {
        expenses.add(e);
    }

    public void showAll() {
        for (Expense e : expenses) {
            System.out.println(e.title + " | " + e.category + " | ₹" + e.amount);
        }
    }

    // 🔥 Category Analysis
    public void categoryAnalysis() {
        Map<String, Double> map = new HashMap<>();

        for (Expense e : expenses) {
            map.put(
                e.category,
                map.getOrDefault(e.category, 0.0) + e.amount
            );
        }

        System.out.println("\nCategory Analysis:");
        for (String key : map.keySet()) {
            System.out.println(key + " → ₹" + map.get(key));
        }
    }

    // 🔥 Prediction Logic
    public void predictSpending() {
        if (expenses.isEmpty()) {
            System.out.println("No data available");
            return;
        }

        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }

        double avg = total / expenses.size();
        double predicted = avg * 30;

        System.out.println("\nPredicted Monthly Spending: ₹" + predicted);
    }
}