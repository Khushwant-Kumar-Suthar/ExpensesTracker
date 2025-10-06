package service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import model.Expenses;

public class ExpenseService {
	private List<Expenses> expenses = new ArrayList<>();

	public void addExpenses(Expenses e) {
		expenses.add(e);
	}

	public void deleteExpenses(int id) {
		expenses.removeIf(e -> e.getId() == id);
	}

	public List<Expenses> getAll() {
		return expenses;
	}

	public double getTotal() {
		return expenses.stream().mapToDouble(Expenses::getAmount).sum();
	}

	public Map<String, Double> getCategoryWiseTotal() {
		return expenses.stream()
				.collect(Collectors.groupingBy(Expenses::getCategory, Collectors.summingDouble(Expenses::getAmount)));
	}

	public List<Expenses> getByDateRange(LocalDate startDate, LocalDate endDate) {
		return expenses.stream().filter(e -> !e.getDate().isBefore(startDate) && !e.getDate().isAfter(endDate))
				.collect(Collectors.toList());
	}
}
