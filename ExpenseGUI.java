import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ExpenseGUI extends JFrame {

    private ExpenseManager manager;

    private JTextField titleField, categoryField, amountField, dateField;
    private JTextArea viewArea, analysisArea, predictionArea;

    public ExpenseGUI() throws IOException {
        manager = new ExpenseManager();
        manager.expenses = FileHandler.loadExpenses();

        setTitle("Smart Expense Tracker");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(new Color(30,30,30));
        tabs.setForeground(Color.WHITE);

        tabs.add("Add Expense", createAddPanel());
        tabs.add("View", createViewPanel());
        tabs.add("Analysis", createAnalysisPanel());
        tabs.add("Prediction", createPredictionPanel());

        add(tabs);
        setVisible(true);
    }

    // ================= ADD PANEL (CENTER CARD UI) =================
    private JPanel createAddPanel() {

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(20,20,20));

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(350, 320));
        card.setBackground(new Color(40,40,40));
        card.setLayout(new GridLayout(5,2,10,10));
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        titleField = createModernField();
        categoryField = createModernField();
        amountField = createModernField();
        dateField = createModernField();

        card.add(createModernLabel("Title"));
        card.add(titleField);

        card.add(createModernLabel("Category"));
        card.add(categoryField);

        card.add(createModernLabel("Amount"));
        card.add(amountField);

        card.add(createModernLabel("Date"));
        card.add(dateField);

        JButton addBtn = createModernButton("Add Expense");
        addBtn.addActionListener(e -> addExpense());

        card.add(new JLabel());
        card.add(addBtn);

        mainPanel.add(card);

        return mainPanel;
    }

    // ================= VIEW PANEL =================
    private JPanel createViewPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30,30,30));

        viewArea = createTextArea();

        JButton btn = createModernButton("Refresh");
        btn.addActionListener(e -> showExpenses());

        panel.add(new JScrollPane(viewArea), BorderLayout.CENTER);
        panel.add(btn, BorderLayout.SOUTH);

        return panel;
    }

    // ================= ANALYSIS PANEL =================
    private JPanel createAnalysisPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30,30,30));

        analysisArea = createTextArea();

        JButton btn = createModernButton("Generate Analysis");
        btn.addActionListener(e -> showAnalysis());

        panel.add(new JScrollPane(analysisArea), BorderLayout.CENTER);
        panel.add(btn, BorderLayout.SOUTH);

        return panel;
    }

    // ================= PREDICTION PANEL =================
    private JPanel createPredictionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30,30,30));

        predictionArea = createTextArea();

        JButton btn = createModernButton("Predict");
        btn.addActionListener(e -> showPrediction());

        panel.add(predictionArea, BorderLayout.CENTER);
        panel.add(btn, BorderLayout.SOUTH);

        return panel;
    }

    // ================= MODERN UI HELPERS =================

    private JTextField createModernField() {
        JTextField field = new JTextField();
        field.setBackground(new Color(60,60,60));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createLineBorder(new Color(80,80,80),1));

        field.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                field.setBorder(BorderFactory.createLineBorder(new Color(0,150,136),2));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                field.setBorder(BorderFactory.createLineBorder(new Color(80,80,80),1));
            }
        });

        return field;
    }

    private JLabel createModernLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(new Color(200,200,200));
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return label;
    }

    private JButton createModernButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(0,150,136));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0,180,160));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0,150,136));
            }
        });

        return btn;
    }

    private JTextArea createTextArea() {
        JTextArea area = new JTextArea();
        area.setBackground(new Color(50,50,50));
        area.setForeground(Color.WHITE);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setEditable(false);
        return area;
    }

    // ================= LOGIC =================

    private void addExpense() {
        try {
            String title = titleField.getText();
            String category = categoryField.getText();
            double amount = Double.parseDouble(amountField.getText());
            String date = dateField.getText();

            manager.addExpense(new Expense(title, category, amount, date));
            FileHandler.saveExpenses(manager.expenses);

            JOptionPane.showMessageDialog(this, "✅ Expense Added!");

            titleField.setText("");
            categoryField.setText("");
            amountField.setText("");
            dateField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Invalid Input");
        }
    }

    private void showExpenses() {
        StringBuilder sb = new StringBuilder();

        for (Expense e : manager.expenses) {
            sb.append(e.title)
              .append(" | ")
              .append(e.category)
              .append(" | ₹")
              .append(e.amount)
              .append("\n");
        }

        viewArea.setText(sb.toString());
    }

    private void showAnalysis() {
        Map<String, Double> map = new HashMap<>();

        for (Expense e : manager.expenses) {
            map.put(e.category,
                map.getOrDefault(e.category, 0.0) + e.amount);
        }

        StringBuilder sb = new StringBuilder("Category Analysis:\n\n");

        for (String key : map.keySet()) {
            sb.append(key).append(" → ₹").append(map.get(key)).append("\n");
        }

        analysisArea.setText(sb.toString());
    }

    private void showPrediction() {
        if (manager.expenses.isEmpty()) {
            predictionArea.setText("No data available");
            return;
        }

        double total = 0;
        for (Expense e : manager.expenses) total += e.amount;

        double avg = total / manager.expenses.size();
        double predicted = avg * 30;

        predictionArea.setText("💰 Predicted Monthly Spending:\n₹ " + predicted);
    }
}