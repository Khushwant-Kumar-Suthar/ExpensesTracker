package Utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.Expenses;

public class FileUtils {
	private static final String file_Path = "C:/Users/Dell/Desktop/CipherSpringBoot/Expense Tracker/expenses.txt";

	public static void saveExpenses(List<Expenses> expenses) {
		try (PrintWriter writer = new PrintWriter(new FileWriter(file_Path))) {
			for (Expenses e : expenses) {
				writer.println(e.toString());
			}
		} catch (IOException e) {
			System.out.println("Error for saving expenses: " + e.getMessage());
		}
	}

	public static List<Expenses> loadExpenses() {
		List<Expenses> expenses = new ArrayList<>();
		File file = new File(file_Path);
		if (!file.exists())
			return expenses;
		try (BufferedReader reader = new BufferedReader(new FileReader(file_Path))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] p = line.split(", ");
				Expenses e = new Expenses(Integer.parseInt(p[0]), p[1], Double.parseDouble(p[2]), p[3],
						LocalDate.parse(p[4]));
				expenses.add(e);
			}
		} catch (Exception e) {
			System.out.println("Error reading expenses: " + e.getMessage());
		}
		return expenses;
	}
}
