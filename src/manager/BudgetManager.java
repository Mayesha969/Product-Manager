package manager;
import model.WeeklyBudget;
import model.MonthlyBudget;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


public class BudgetManager {
    

    // these are the arrays which are the working data storages for users while they are using the system

    ArrayList<WeeklyBudget> weeklyBudget = new ArrayList<WeeklyBudget>();
    ArrayList<MonthlyBudget> monthlyBudget = new ArrayList<MonthlyBudget>();


    // create the file for monthly budgets and for weekly budgets
    public void createBudgetFiles() { 
        try{
            File monthlyBudgetFile = new File("data/monthly_budget_data.txt");
            File weeklyBudgetFile = new File("data/weekly_budget_data.txt");

            if (monthlyBudgetFile.createNewFile()) {
                System.out.println("Monthly budget file created.");
            }else{
                System.out.println("Monthly budget file already exists.");
            }

            if (weeklyBudgetFile.createNewFile()){
                System.out.println("Weekly budget file created.");
            } else {
                System.out.println("Weekly budget file already exists,");
            }

             } catch (IOException exception){
            System.out.println("An error occured");
            exception.printStackTrace();
        }
    }


    // overwrite the most recent change to the monthly file data

    public void saveMonthlyBudgetToFile(){
        try{
            FileWriter budgetFileWriter = new FileWriter("data/monthly_budget_data.txt", false);

            for (MonthlyBudget monthly_Budget: monthlyBudget){ // for each monthly budget entered
                budgetFileWriter.write(String.valueOf(monthly_Budget.getMonthlyBudget()) + "\n"); // write it to the file
            }

            budgetFileWriter.close();
        }

        catch (IOException e) {
            System.out.println("Error writing to file: " + e);
        }
    }



    public void saveWeeklyBudgetToFile(){

        try{
            FileWriter budgetFileWriter = new FileWriter("data/weekly_budget_data.txt", false);

            for (WeeklyBudget weekly_Budget: weeklyBudget){
                budgetFileWriter.write(String.valueOf(weekly_Budget.getWeeklyBudget()) + "\n"); // write it to the file

             }

             budgetFileWriter.close();

        }  
        
        catch (IOException e){
            System.out.println("Error writing to file: " + e);
        }
    }


    // functions to load data from files 

    public ArrayList<WeeklyBudget> loadWeeklyBudgetsFromFile(){
        weeklyBudget.clear();

        try{ 
            Scanner weeklyBudgetScanner = new Scanner(new File("data/weekly_budget_data.txt"));
            while (weeklyBudgetScanner.hasNextLine()){
                String line = weeklyBudgetScanner.nextLine();
                String budgetData = line;
                double amount = Double.parseDouble(budgetData);
                weeklyBudget.add(new WeeklyBudget(amount));
        }
        weeklyBudgetScanner.close();
        } 
        catch (Exception e){
            System.out.println("Error trading from file: " + e);
        }
        return weeklyBudget;
    }


     public ArrayList<MonthlyBudget> loadMonthlyBudgetsFromFile(){
        monthlyBudget.clear();

        try{ 
            Scanner monthlyBudgetScanner = new Scanner(new File("data/monthly_budget_data.txt"));
            while (monthlyBudgetScanner.hasNextLine()){
                String line = monthlyBudgetScanner.nextLine();
                String budgetData = line;
                double amount = Double.parseDouble(budgetData);
                monthlyBudget.add(new MonthlyBudget(amount));
        }
        monthlyBudgetScanner.close();
        } 
        catch (Exception e){
            System.out.println("Error trading from file: " + e);
        }
        return monthlyBudget;
    }




    // list all the weekly budgets entered so far

    public void listWeeklyBudgets(){
        if (weeklyBudget.isEmpty()){
            System.out.println("The list is empty, add items to continue.");
            return;
        }
        for (int i = 0; i < weeklyBudget.size(); i++){ 
            System.out.println(weeklyBudget.get(i).getWeeklyBudget());
        }
    }



    // list all the monthly budgets entered so far

    public void listMonthlyBudgets(){
         if (monthlyBudget.isEmpty()){
            System.out.println("The list is empty, add items to continue.");
            return;
        }
        for (int i = 0; i < monthlyBudget.size(); i++){ 
            System.out.println(monthlyBudget.get(i).getMonthlyBudget());
        }
    }



    public void addNewMonthlyBudget(Scanner optionScanner){
        System.out.println("Enter the amount you want to set");

        while (true){
          try{
             double amount = optionScanner.nextDouble(); // try catch may occur here
             optionScanner.nextLine();

             if (amount <= 0){
                System.out.println("Please enter an amount greater than 0.");
                continue;
             }

             monthlyBudget.add(new MonthlyBudget(amount));
             saveMonthlyBudgetToFile();
             System.out.println("New monthly budget has been added £" + amount);
             break;
          }

          catch (InputMismatchException e){
            System.out.println("Invalid input type. Please enter a number and try again.");
            optionScanner.nextLine();
          }
        }
    }



     public void addNewWeeklyBudget(Scanner optionScanner){
        System.out.println("Enter the amount you want to set: ");

        while (true){
          try{
             double amount = optionScanner.nextDouble(); // try catch may occur here
             optionScanner.nextLine();

             if (amount <= 0){
                System.out.println("Please enter a number greater than 0.");
                continue;
             }

             weeklyBudget.add(new WeeklyBudget(amount));
             saveWeeklyBudgetToFile();
             System.out.println("New weekly budget has been added £" + amount);
             break;
          }

           catch (InputMismatchException e){
            System.out.println("Invalid input type. Please enter a number and try again.");
            optionScanner.nextLine();
          }
        }
    }



    public String getLatestWeeklyBudget(){

        if (weeklyBudget.isEmpty()){
            return "No weekly budgets available.";
        }
        int lastIndex = weeklyBudget.size() - 1;
        return "The latest weekly budget is: " + weeklyBudget.get(lastIndex).getWeeklyBudget();
    }


    public String getLatestMonthlyBudget(){

         if (monthlyBudget.isEmpty()){
            return "No monthly budgets available.";
        }
        int lastIndex = monthlyBudget.size() - 1;
        return "The latest monthly budget is: " + monthlyBudget.get(lastIndex).getMonthlyBudget();
        
    }



    public void checkIfWithinWeeklyBudget(ProductManager productManager){

       if (weeklyBudget.isEmpty()){
            System.out.println("No weekly budgets available.");
            return;
        }

        int lastIndex = weeklyBudget.size() - 1;
        double lastWeeklyBudget = weeklyBudget.get(lastIndex).getWeeklyBudget();
        double totalCost = productManager.checkTotalSpendingAmount();
        // do the check to see if the current cost exceeds the budget or not 

        if (lastWeeklyBudget < totalCost){
            System.out.println("You are exceeding the weekly budget");
        }
        else{
            System.out.println("You are within the weekly budget");
        }
    }



    public void checkIfWithinMonthlyBudget(ProductManager productManager){

        if (monthlyBudget.isEmpty()){
            System.out.println("No monthly budgets available.");
            return;
        }

        int lastIndex = monthlyBudget.size() - 1;
        double lastMonthlyBudget = monthlyBudget.get(lastIndex).getMonthlyBudget();
        double totalCost = weeklyBudget.get(lastIndex).getWeeklyBudget();

        if (lastMonthlyBudget < totalCost){
                System.out.println("You are exceeding the monthly budget");
        }
        else{
            System.out.println("You are within the monthly budget");
        }
    }
}
