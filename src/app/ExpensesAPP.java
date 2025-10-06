package app;

import java.time.LocalDate;
import java.util.Scanner;

import Utils.FileUtils;
import model.Expenses;
import service.ExpenseService;

public class ExpensesAPP {
	private static final Scanner sc = new Scanner(System.in);
	private static ExpenseService service = new ExpenseService();

	public static void main(String[] args) {
		service.getAll().addAll(FileUtils.loadExpenses());
		while (true) {
			String menu = """
					     -------------------Expenses Tracker System-------------------
					     1. Add Expenses               2. View All
					     3. Delete Expenses            4. Summary
					     5. Save & Exit
					     Enter Service Choise:--
					""";
			System.out.println(menu);
			int option = sc.nextInt();
			sc.nextLine();
			switch (option) {
			case 1 -> addExpense();
			case 2 -> service.getAll().forEach(System.out::println);
			case 3 -> deleteExpense();
			case 4 -> showSummary();
			case 5 -> {
				FileUtils.saveExpenses(service.getAll());
				System.exit(0);
			}

			default -> System.out.println("Invaild Choise:");
			}

		}

	}

	private static void addExpense() {
		System.out.println("Enter Category: ");
		String cat = sc.nextLine();
		System.out.println("Enter Amount: ");
		double amt = sc.nextDouble();
		sc.nextLine();
		System.out.println("Enter Note: ");
		String note = sc.nextLine();
		Expenses e = new Expenses(service.getAll().size() + 1, cat, amt, note, LocalDate.now());
		service.addExpenses(e);
	}

	private static void deleteExpense() {
		System.out.println("Enter Id to be Delete: ");
		int id = sc.nextInt();
		service.deleteExpenses(id);
	}

	private static void showSummary() {
		System.out.println("Total Spent: " + service.getTotal());
		service.getCategoryWiseTotal().forEach((k, v) -> System.out.println(k + ": " + v));
	}
}
