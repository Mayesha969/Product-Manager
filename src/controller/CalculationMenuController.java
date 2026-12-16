package controller;
import java.util.InputMismatchException;
import java.util.Scanner;

import manager.BudgetManager;
import manager.ProductManager;

public class CalculationMenuController{

    public static void showCalculationMenu(Scanner optionScanner, char userCalculationOption, ProductManager productManager, BudgetManager budgetManager){

    do{ 
        System.out.println("What kind of calculation would you like to do?\n1. Check how much I am spending on a certain product (C).\n2. Check how much I am spending altogether (A).\n3. Check if I am within monthly budget (M).\n4. Check if I am within weekly budget. (W)\n5. Exit to main menu. (E)");

        String input = optionScanner.nextLine().toUpperCase();

        if (input.isEmpty()){
            System.out.println("Please enter an option to continue.");
            continue;
        }

        userCalculationOption = input.charAt(0);


        if (userCalculationOption == 'C'){ //user wants to check a certain product's spending amount

        System.out.println("Enter the ID of the product to check or 0 if you can not remember: ");

        while (true) {
             try{
                int productID = optionScanner.nextInt();
                optionScanner.nextLine();
                
                if (productID == 0){
                    productManager.listProducts();
                    break;
                }

                double amount = productManager.checkProductSpendingAmount(productID);

                if (amount == 0){
                    System.out.println("Invalid ID or no spending amount.");
                } else {
                     System.out.println("The total amount spent on this product is: " + amount);
                     break;
                } }

            catch (InputMismatchException e){
                System.out.println("Invalid input type. Please try again.");
            }
        }
    }

    else if (userCalculationOption == 'A'){
            productManager.checkTotalSpendingAmount();
    }

    else if (userCalculationOption == 'M'){
           budgetManager.checkIfWithinMonthlyBudget(productManager);

    }

     else if (userCalculationOption == 'W'){
            budgetManager.checkIfWithinWeeklyBudget(productManager);
    }

    else{
        if (userCalculationOption != 'E'){
                System.out.println("Incorrect input. Please try again.");
            }
        }

    } while (userCalculationOption != 'E');


    }
}