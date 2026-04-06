class Expense {
    String title;
    String category;
    double amount;
    String date;

    public Expense(String title, String category, double amount, String date) {
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public String toString() {
        return title + "," + category + "," + amount + "," + date;
    }

    public static Expense fromString(String data) {
        String[] parts = data.split(",");
        return new Expense(parts[0], parts[1], Double.parseDouble(parts[2]), parts[3]);
    }
}