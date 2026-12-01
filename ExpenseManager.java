import java.util.ArrayList;
import java.util.HashMap;

public class ExpenseManager {

    private ArrayList<Expense> list = new ArrayList<>();

    public void addExpense(Expense e) throws InvalidAmountException {
        if (e.getAmount() <= 0) {
            throw new InvalidAmountException("Amount must be more than 0");
        }
        list.add(e);
    }

    public void viewAll() {
        if (list.isEmpty()) {
            System.out.println("No expenses yet.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            Expense e = list.get(i);
            System.out.println((i + 1) + ". " + e.getTitle() + " | "
                    + e.getAmount() + " | " + e.getCategory() + " | " + e.getDate());
        }
    }

    public boolean delete(int number) {
        if (number < 1 || number > list.size()) {
            return false;
        }
        list.remove(number - 1);
        return true;
    }

    public double getTotal() {
        double total = 0;
        for (Expense e : list) {
            total = total + e.getAmount();
        }
        return total;
    }

    public void searchByCategory(String category) {
        boolean found = false;
        for (Expense e : list) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                System.out.println(e.getTitle() + " | " + e.getAmount() + " | " + e.getDate());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No expenses found in this category.");
        }
    }

    public void categorySummary() {
        HashMap<String, Double> map = new HashMap<>();
        for (Expense e : list) {
            String cat = e.getCategory();
            if (map.containsKey(cat)) {
                map.put(cat, map.get(cat) + e.getAmount());
            } else {
                map.put(cat, e.getAmount());
            }
        }
        for (String cat : map.keySet()) {
            System.out.println(cat + ": " + map.get(cat));
        }
    }

    public ArrayList<Expense> getList() {
        return list;
    }
}