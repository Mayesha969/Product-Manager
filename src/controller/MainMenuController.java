
package controller;
import java.util.Scanner;
import manager.ProductManager;
import manager.BudgetManager;

public class MainMenuController {
    public static void main(String[] args) {

      //  char response = 'y';

        char option = 'y';
        char userProductOption = 'y'; // the user's choice of activity with product
        char userBudgetOption = 'y'; // the user's choice of activity with budget
        char userCalculationOption = 'y';

        // get the manager applicatins
        ProductManager productManager = new ProductManager(); // import the product manager
        BudgetManager budgetManager = new BudgetManager();

        // create the files
        productManager.createProductFile();
        budgetManager.createBudgetFiles();

        //load the most up to date data from the files
        productManager.loadProductDataFromFile();
        budgetManager.loadWeeklyBudgetsFromFile();
        budgetManager.loadMonthlyBudgetsFromFile();
        Scanner optionScanner = new Scanner(System.in);



        do{ 
            System.out.println("What would you like to do?\nWork with products (P), work with budgets (B), work with calculations (C) or exit (E)?");
            option = optionScanner.nextLine().toUpperCase().charAt(0);

            // if the user wants to work with products, call the product menu until they press exit
            if (option == 'P'){
                    ProductMenuController.showProductMenu(optionScanner, userProductOption, productManager);
            }

            // if the user wants to work with their budget, call the meny until they press 'e'
            else if (option == 'B'){
                    BudgetMenuController.showBudgetMenu(optionScanner,userBudgetOption,budgetManager);
                } 
        
            // if the user wants to work with calculations, call the menu until they press 'e'
            else if (option == 'C'){
                    CalculationMenuController.showCalculationMenu(optionScanner,userCalculationOption,productManager, budgetManager);
            }

            else {
                if (option != 'E'){
                        System.out.println("This is not one of the correct options, please try again.");
                }
            }
        } while (option != 'E');

        System.out.println("Goodbye");

        
}}
      

