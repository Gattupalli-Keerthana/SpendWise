import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_NAME = "expenses.txt";

    public static void save(ArrayList<Expense> list) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME);
            for (Expense e : list) {
                fw.write(e.toString() + "\n");
            }
            fw.close();
        } catch (IOException ex) {
            System.out.println("Could not save file: " + ex.getMessage());
        }
    }

    public static void load(ExpenseManager manager) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // first time running, nothing to load
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length != 4) {
                    continue; // skip broken lines
                }
                try {
                    double amt = Double.parseDouble(p[1]);
                    manager.addExpense(new Expense(p[0], amt, p[2], p[3]));
                } catch (NumberFormatException | InvalidAmountException ex) {
                    System.out.println("Skipped bad line: " + line);
                }
            }
            br.close();
        } catch (IOException ex) {
            System.out.println("Could not read file: " + ex.getMessage());
        }
    }
}