package com.expense.main;

import java.util.Scanner;

import com.expense.DAO.ExpenseDAO;
import com.expense.model.Expense;

public class Main1 {
	
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	ExpenseDAO edao = new ExpenseDAO();
	
	while(true) {
		System.out.println("\n ========== Expense Tracker ===========");
		System.out.println("1. Add Expense");
		System.out.println("2. View All Expenses");
		System.out.println("3. View Expense By Category");
		System.out.println("4. View Total Expense");
		System.out.println("5. Delete Expense");
		System.out.println("6. Exit");
		
		System.out.println("Enter your choice: ");
		
		int choice = sc.nextInt();
		sc.nextLine();
		
		switch(choice) {
		
		case 1:
			System.out.println("Enter title: ");
			String title = sc.nextLine();
			
			System.out.println("Enter amount: ");
			double amount = sc.nextDouble();
			sc.nextLine();
			
			System.out.println("Enter category: ");
			String category = sc.nextLine();
			
			System.out.println("Enter date(yyyy/mm/dd): ");
			String date = sc.next();
			
			Expense e = new Expense(title, amount, category, date);
			
			edao.addExpense(e);
			break;
			
		case 2: 
			edao.viewExpenses();
			break;
			
		case 3:
			System.out.println("Enter Category to view Expense: ");
			String cate = sc.next();
			
			edao.viewExpensesByCategory(cate);
			
			break;
		
		
		case 4:
			edao.getTotalExpenses();
			break;
			
		case 5:
			System.out.println("Enter ID to delete Expense: ");
			int i = sc.nextInt();
			
			edao.deleteExpense(i);
			break;
			
		case 6:
			System.out.println("Exiting the program......");
			return;
			
		default:
			System.out.println("Invalid choice ! Please enter correct choice");
		
		
	}

}
}
}
