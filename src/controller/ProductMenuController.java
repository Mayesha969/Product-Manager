package controller;
import java.util.InputMismatchException;
import java.util.Scanner;
import manager.ProductManager;

public class ProductMenuController{

    public static void showProductMenu(Scanner optionScanner,char userProductOption,ProductManager productManager){

    // print the line asking the user what they would like to do with their products
    Scanner productScanner = new Scanner(System.in);
    Scanner updateProductScanner = new Scanner(System.in);
    int productID = -1;

    do {
         System.out.println("Would you like to check current products (C), add a product (A), remove a product (R), update a product (U) or exit to main menu (E)?");
                    userProductOption = optionScanner.nextLine().toUpperCase().charAt(0);

                    if (userProductOption == 'C'){ // user wants to check products
                            System.out.println("Your current products are: ");
                            productManager.listProducts();
                    }

                    else if (userProductOption == 'A'){ // user wants to add a product
                            productManager.addProduct(productScanner);
                            productManager.saveProductsToFile();
                    }

                    else if (userProductOption == 'R'){ // the user wants to remove a product
                            System.out.println("Enter the ID of the product you to remove, or press 0 to display the current products: ");

                            while (true){
                                try{
                                    productID = optionScanner.nextInt(); // exception catched here
                                    optionScanner.nextLine();
                                    break;
                                }

                                catch (InputMismatchException e){
                                    System.out.println("Error: " + e + ". Please try again.");
                                    optionScanner.nextLine();
                                }
                            }

                            if (productID == 0){ //display the current products 
                                productManager.listProducts();
                            }

                            else{  // they want to remove the product

                                // check if the product with that ID exists

                                if (productManager.checkIfProductExists(productID)){
                                        productManager.removeProduct(productID); // remove the product
                                        productManager.saveProductsToFile();
                                }

                                else{ // the ID does not match
                                    System.out.println("The ID does not match the existing products. Please see the current products below: ");
                                    productManager.listProducts();

                                }
                            }
                         }

                    else if (userProductOption == 'U'){
                            System.out.println("Enter the ID of the product you want to update, or press 0 to display the current products: ");

                            try{
                                    productID = optionScanner.nextInt();
                                    optionScanner.nextLine();

                                    if (productID == 0){ //display the current products 
                                    productManager.listProducts();
                                    }
                             
                                    else{  // they want to update the product

                                        if (productManager.checkIfProductExists(productID)){
                                        productManager.updateProduct(productID, updateProductScanner);  // update products
                                        productManager.saveProductsToFile();  // save to file
                                        }

                                        else{ // the ID does not match
                                        System.out.println("The ID does not match the existing products. Please see the current products below: ");
                                        productManager.listProducts();
                                        }
                                    
                                    }

                           } catch (InputMismatchException e) {
                             System.out.println("Invalid input. Please try again.");
                             optionScanner.nextLine();
                         }}

                    else{
                            if (userProductOption != 'E'){
                            System.out.println("Incorrect input, please try again.");
                            }
                         }

        } while (userProductOption != 'E');

    
    
    }

}

