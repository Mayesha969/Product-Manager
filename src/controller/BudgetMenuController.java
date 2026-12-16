
package controller;

import java.util.Scanner;
import manager.BudgetManager;

public class BudgetMenuController {

    public static void showBudgetMenu(Scanner optionScanner,char userBudgetOption,BudgetManager budgetManager) {

        char monthlyBudgetChoice = 'y';
        char weeklyBudgetChoice = 'y';

        do {
            System.out.println("Which budget would you like to work with, monthly (M) or weekly (W) budget? Enter E to exit.");

            String budgetInput = optionScanner.nextLine().toUpperCase();

            if (budgetInput.isEmpty()) {
                System.out.println("Please enter a valid option.");
                continue;
            }

            userBudgetOption = budgetInput.charAt(0);

            else if (userBudgetOption == 'M') {

            do{
                System.out.println("What would you like to do with your monthly budget?\n1. View all set budgets so far (V).\n2. View the latest budget (L).\n3. Set new budget (S).\n4. Exit to budget selection (E)");
                String monthlyInput = optionScanner.nextLine().toUpperCase();

                if (monthlyInput.isEmpty()) {
                    System.out.println("Please enter a valid budget");
                    continue;
                }

                monthlyBudgetChoice = monthlyInput.charAt(0);

                else if (monthlyBudgetChoice == 'V') 
                {
                    budgetManager.listMonthlyBudgets();
                }

                else if (monthlyBudgetChoice == 'L') 
                {
                    System.out.println(budgetManager.getLatestMonthlyBudget());
                }

                else if (monthlyBudgetChoice == 'S') 
                {
                    budgetManager.addNewMonthlyBudget(optionScanner);
                }

                else {

                    if (monthlyBudgetChoice != 'E') {
                        System.out.println("This is not one of the correct options, please try again.");
                    }
                }
         }while (monthlyBudgetChoice != 'E');

        }


        else if (userBudgetOption == 'W') {

            do{ 

                System.out.println("What would you like to do with your weekly budget?\n1. View all set budgets so far (V).\n2. View the latest budget (L).\n3. Set new budget (S).\n4. Exit to budget selection (E)");
                String weeklyInput = optionScanner.nextLine().toUpperCase();

                if (weeklyInput.isEmpty()) {
                    continue;
                }

                weeklyBudgetChoice = weeklyInput.charAt(0);

                else if (weeklyBudgetChoice == 'V') {
                    budgetManager.listWeeklyBudgets();
                }

                else if (weeklyBudgetChoice == 'L') {
                    System.out.println(budgetManager.getLatestWeeklyBudget());
                }

                else if (weeklyBudgetChoice == 'S') {
                    budgetManager.addNewWeeklyBudget(optionScanner);
                }
                else{
                    if (weeklyBudgetChoice != 'E') {
                    System.out.println("This is not one of the correct options, please try again.");
                    }
                }

            } while (weeklyBudgetChoice != 'E');

        }
        

        else{

                if (userBudgetOption != 'E') {
                System.out.println("Incorrect option, please try again.");
            }
        }
     }while (userBudgetOption != 'E');

    
}

}