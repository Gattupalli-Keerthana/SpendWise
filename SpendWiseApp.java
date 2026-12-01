import java.util.Scanner;
import java.time.LocalDate;

public class SpendWiseApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();
        FileHandler.load(manager);

        double budget = 0;

        while (true) {
            System.out.println("\n===== SpendWise =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Search by Category");
            System.out.println("4. Category Summary");
            System.out.println("5. Delete Expense");
            System.out.println("6. Set Budget");
            System.out.println("7. Show Total");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please type a number from 1 to 8.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Title: ");
                        String title = sc.nextLine();
                        System.out.print("Amount: ");
                        double amount = Double.parseDouble(sc.nextLine());
                        System.out.print("Category: ");
                        String category = sc.nextLine();
                        String date = LocalDate.now().toString();

                        manager.addExpense(new Expense(title, amount, category, date));
                        FileHandler.save(manager.getList());
                        System.out.println("Expense added!");

                        if (budget > 0 && manager.getTotal() > budget) {
                            System.out.println("WARNING: You crossed your budget of " + budget);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Amount must be a number.");
                    } catch (InvalidAmountException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    manager.viewAll();
                    break;

                case 3:
                    System.out.print("Enter category: ");
                    manager.searchByCategory(sc.nextLine());
                    break;

                case 4:
                    manager.categorySummary();
                    break;

                case 5:
                    manager.viewAll();
                    System.out.print("Enter number to delete: ");
                    try {
                        int num = Integer.parseInt(sc.nextLine());
                        if (manager.delete(num)) {
                            FileHandler.save(manager.getList());
                            System.out.println("Deleted!");
                        } else {
                            System.out.println("Invalid number.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please type a number.");
                    }
                    break;

                case 6:
                    System.out.print("Enter monthly budget: ");
                    try {
                        budget = Double.parseDouble(sc.nextLine());
                        System.out.println("Budget set to " + budget);
                    } catch (NumberFormatException e) {
                        System.out.println("Budget must be a number.");
                    }
                    break;

                case 7:
                    System.out.println("Total spent: " + manager.getTotal());
                    break;

                case 8:
                    FileHandler.save(manager.getList());
                    System.out.println("Saved. Bye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Choose between 1 and 8.");
            }
        }
    }
}