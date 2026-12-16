package controller;
import java.util.Scanner;
import manager.BudgetManager;

public class BudgetMenuController {

    public static void showBudgetMenu(Scanner optionScanner, char userBudgetOption, BudgetManager budgetManager){

        char monthlyBudgetChoice = 'y';
        char weeklyBudgetChoice = 'y';
        do{ 
                System.out.println("Which budget would you like to work with, monthly (M) or weekly (W) budget?");
                userBudgetOption = optionScanner.nextLine().toUpperCase().charAt(0);


                if (userBudgetOption == 'M'){ // the user wants to work with thier monthly budget

                    // output the menu
                    System.out.println("What would you like to do with your monthly budget?\n1. View all set budgets so far (V). \n2. View the latest budget (L). \n3. Set new budget (S).\n4. Exit to main menu (E) ");
                    monthlyBudgetChoice = optionScanner.nextLine().toUpperCase().charAt(0);

                    if (monthlyBudgetChoice == 'V'){           // the user wants to view all their set monthly budgets from the monthly budget array list
                        budgetManager.listMonthlyBudgets();   // call the budget manager which should loop through the monthly budget array and print
                    }

                    else if (monthlyBudgetChoice == 'L'){
                    budgetManager.getLatestMonthlyBudget();    // call the budget manager which should retrieve the last item in the array list

                    }

                    else if (monthlyBudgetChoice == 'S'){
                        budgetManager.addNewMonthlyBudget(optionScanner);     // call the budget manager which should add a new budget to the list

                    }

                    else{
                        if (monthlyBudgetChoice != 'E'){
                            System.out.println("This is not one of the correct options, please try again.");
                        }
                    }
                }


             else if (userBudgetOption == 'W'){ // the user wants to work with thier monthly budget

                    // output the menu
                    System.out.println("What would you like to do with your weekly budget?\n1. View all set budgets so far (V). \n2. View the latest budget (L). \n3. Set new budget (S).\n4. Exit to main menu (E) ");
                    weeklyBudgetChoice = optionScanner.nextLine().toUpperCase().charAt(0);

                    if (weeklyBudgetChoice == 'V'){           // the user wants to view all their set monthly budgets from the monthly budget array list
                        budgetManager.listWeeklyBudgets();   // call the budget manager which should loop through the monthly budget array and print
                    }

                    else if (weeklyBudgetChoice == 'L'){
                    budgetManager.getLatestWeeklyBudget();    // call the budget manager which should retrieve the last item in the array list

                    }

                    else if (weeklyBudgetChoice == 'S'){
                        budgetManager.addNewWeeklyBudget(optionScanner);     // call the budget manager which should add a new budget to the list

                    }

                    else{
                        if (weeklyBudgetChoice != 'E'){
                            System.out.println("This is not one of the correct options, please try again.");
                        }
                    }
                }

            else{
                if (userBudgetOption != 'E'){
                    System.out.println("Incorrect data type, please try again.");
                }
            }

            } while (monthlyBudgetChoice != 'E');
            
}}
