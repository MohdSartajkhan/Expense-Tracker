import java.io.*;
import java.util.*;

class FileHandler {

    private static final String FILE_NAME = "expenses.txt";

    public static void saveExpenses(List<Expense> expenses) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
        for (Expense e : expenses) {
            writer.write(e.toString());
            writer.newLine();
        }
        writer.close();
    }

    public static List<Expense> loadExpenses() throws IOException {
        List<Expense> list = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return list;

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        while ((line = reader.readLine()) != null) {
            list.add(Expense.fromString(line));
        }

        reader.close();
        return list;
    }
}