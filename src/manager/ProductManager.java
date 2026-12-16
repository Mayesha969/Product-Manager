package manager;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import model.Product;

public class ProductManager{

    // this is the array list which is the working data storage for users while they are using the system

    ArrayList<Product> userProducts = new ArrayList<Product>();


    //create a new file to store product data

    public void createProductFile() { 
        try{
            File productFile = new File("data/product_data.txt");
            if(productFile.createNewFile()){
                System.out.println("Product file created.");
            }else{
                System.out.println("Product file already exists.");
            }
        }catch (IOException exception){
            System.out.println("An error occured");
            exception.printStackTrace();
        }
    }



    // This function will write to the file in overwrite mode - save the most up to date version of product data
    // This will be called after every change done to the array list, such as adding, removing and updating a product
    public void saveProductsToFile(){

        try{
            FileWriter productFileWriter = new FileWriter("data/product_data.txt", false);

            for (Product product: userProducts){
                 productFileWriter.write(product.getID() + ",");
                 productFileWriter.write(product.getName() + ",");
                 productFileWriter.write(product.getPrice() + ",");
                 productFileWriter.write(product.getQuantity() + ",");
                 productFileWriter.write(product.getBrand() + "," + "\n");
             }

             productFileWriter.close();

        }  catch (IOException e){
            System.out.println("Error writing to file: " + e);
        }
    }

    //read from the file and retrieve all recent data in the form of an array list
    // should only be called at the beginning of every execution

    public ArrayList<Product> loadProductDataFromFile(){
        userProducts.clear(); // clear the list to prevent duplicates
        try{
            Scanner fileScanner = new Scanner(new File("data/product_data.txt"));
            while (fileScanner.hasNextLine()){
                String line = fileScanner.nextLine();

                String[] productData = line.split(","); // read a line from the file and take each piece of data and store them in the array as String
                int ID = Integer.parseInt(productData[0]); // convert to int 
                String name = productData[1];
                double price = Double.parseDouble(productData[2]);
                int quantity = Integer.parseInt(productData[3]);
                String brand = productData[4];

                userProducts.add(new Product(ID, name, price, quantity, brand));
            }

            fileScanner.close();
        } 

        catch (Exception e){
            System.out.println("Error reading the file: " + e);
        }

        return userProducts; // return the loaded array with all the current data
    }

    

    
    // create a new product

    public void addProduct(Scanner productScanner){
    

        System.out.println("Enter ID, must start from 1");

        // declare the product attributes to make them global variables
        int ID = 1;
        String name = "Dave";
        double price = 2.0 ;
        int quantity = 2;
        String brand = "Gucci";


        // try getting the ID from the user
        while (true) {// keep taking the ID from the user 
            try
            {
                ID = productScanner.nextInt();  // goes straight to the catch if there is a mismatch exception
                productScanner.nextLine();

                if (ID < 1 || getProductIds().contains(ID)){
                    System.out.println("Invalid or duplicate ID. Please try again.");
                }
                else{ // there is no mismatch exception and no ID error
                    break;
                }
            }

            catch (InputMismatchException e)
            {
                System.out.println("Incorrect input type. Please try again.");
                productScanner.nextLine();
            }
        }
                
        System.out.println("Enter name: ");

        try
        {
            name = productScanner.nextLine();     
        }

        catch (InputMismatchException e)
        {
            System.out.println("Incorrect input type. Please try again.");
            productScanner.nextLine();
        }


        System.out.println("Enter price: ");

        while (true){
            try{
                price = productScanner.nextDouble();
                productScanner.nextLine();

                if (price < 0 ){
                    System.out.println("Price can not be negative. Please try again.");
                }

                else{
                    break;
                }
            }

            catch  (InputMismatchException e)
            {
                System.out.println("Incorrect input type. Please try again");
                productScanner.nextLine();
            }
        }



        System.out.println("Enter quantity: ");

        while (true) { 
                try{
                    quantity = productScanner.nextInt();
                    productScanner.nextLine();

                    if (quantity <= 0){
                        System.out.println("Quantity can not be 0 or negative. Please try again.");
                    }

                    else{
                        break;
                    }
                }

            catch (InputMismatchException e)
            {
                System.out.println("Incorrect input type. Please try again");
                productScanner.nextLine();
            }

        }
    
        System.out.println("Enter brand: ");
        brand = productScanner.nextLine();

       
        userProducts.add(new Product(ID,name,price,quantity,brand)); // create the new product with the validated data

        System.out.println("New product added: \n");
        System.out.println("ID: " + ID
                            + " Name: " + name + "\n"
                            + " Price: " + price + "\n"
                            + " Quantity: " + quantity + "\n"
                            + " Brand: " + brand
        );

    }
   
        

    // list the products in the array
    // Access the product class using the 
    public void listProducts(){ // check if array is empty before listing the products
        if(userProducts.isEmpty()){
            System.out.println("The array is currently empty.");
            return;
        }

        else{ 
           for(Product product: userProducts){
            System.out.println("ID: " + product.getID());
            System.out.println("Name: " + product.getName());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Quantity: " + product.getQuantity());
            System.out.println("Brand: " + product.getBrand() + "\n");
        }
    }
    }

    // remove product

    public void removeProduct(int productID){
        
        if(userProducts.isEmpty()){ // check if array is empty before trying to list the products
            System.out.println("The array is currently empty.");
            return;
        }

        // if the array is not empty, remove the product by the ID once matched and print the message and return
        for (int i = 0; i < userProducts.size(); i++){
           if (userProducts.get(i).getID() == productID){
                userProducts.remove(i);
                System.out.println("Product with ID " + productID + " has been removed");
                return;
           }
        }
        // if the ID has not been matched, produce the error message
        System.out.println("Product with ID " + productID + " could not be found.");
    }





    // get array of IDs
    private ArrayList<Integer> getProductIds(){
        ArrayList<Integer> productIDs = new ArrayList<Integer>();

        for (int i = 0; i < userProducts.size(); i++){
            productIDs.add(userProducts.get(i).getID());
        }
        return productIDs;
    }




    // update product

    public void updateProduct(int productID, Scanner updateProductScanner){

        int newID = 0;
        boolean outerLoopRunning = true;
        boolean innerLoopRunning = true;

        for (int i = 0; i < userProducts.size(); i++){
            if (userProducts.get(i).getID() == productID){ // the id has been matched
                System.out.println("Enter a letter to update and press X to cancel.\n1. ID (I)\n2. Name (N)\n3. Price (P)\n4. Quantity (Q)\n5. Brand (B)");
                char menuChoice = updateProductScanner.nextLine().toUpperCase().charAt(0);

                if (menuChoice == 'I'){  // the user wants to update the ID


                while (outerLoopRunning){  // keep this running until the user enters 0

                    System.out.println("Enter the ID you would like to update it to or press 0 to cancel.");

                        while (innerLoopRunning){ // keep this running until the input is valid 
                            try{ 
                                    newID = updateProductScanner.nextInt(); // take the ID from the user
                                    if (getProductIds().contains(newID) || newID < 0){ // check if the entered product ID already exists or if it is invalid
                                        System.out.println("This ID is invalid or duplicated, try again.");
                                    }
                                    else if (newID == 0){  // check if the user has pressed 0
                                        outerLoopRunning = false;
                                    }
                                    else{
                                        userProducts.get(i).setID(newID);  // exception has not been catched and the input is valid
                                        System.out.println("The new ID has been set to " + userProducts.get(i).getID());
                                        innerLoopRunning = false;
                                    }
                            } // end of try

                            catch (InputMismatchException e){
                                System.out.println("Incorrect data type. Please try again.");
                                updateProductScanner.nextLine();
                            } // end of catch
                        } // end of inner loop
                } // end of outer loop
            } // end of if




                else if (menuChoice == 'N'){ // the user wants to update name

                    while (outerLoopRunning){ // keep this running until they enter 'exit' or enter a name

                        System.out.println("Enter the new name or 'exit' to cancel: ");
                        String newName = updateProductScanner.nextLine().toLowerCase();

                        if (newName.equals("exit"))
                        {
                            outerLoopRunning = false;
                        }

                        else
                        {
                            userProducts.get(i).setName(newName);
                            System.out.println("The new name has been set to " + userProducts.get(i).getName());
                            outerLoopRunning = false;
                        }
                    }
                }




                else if (menuChoice == 'P'){ // user wants to update price
                
                while (outerLoopRunning){ // keep this running until they enter a valid price or 0

                    System.out.println("Enter the price you would like to change it to or press 0 to exit: ");

                    try{
                        double newPrice = updateProductScanner.nextDouble();
                        updateProductScanner.nextLine();

                        if (newPrice < 0){
                            System.out.println("Price can not be negative, please try again.");
                        }

                        else if(newPrice == 0){
                            outerLoopRunning = false;
                        }

                        else{
                            userProducts.get(i).setPrice(newPrice);
                            System.out.println("The new price has been set to £" + userProducts.get(i).getPrice());
                            outerLoopRunning = false;

                        }
                    }

                    catch (InputMismatchException e)
                    {
                        System.out.println("Error: " + e + ". Please try again.");
                    }
                }}

            


                else if (menuChoice == 'Q'){

                while (outerLoopRunning){ 

                    System.out.println("Enter the quantity you would like to change it to or press 0 to exit: ");

                    try{
                        int newQuantity = updateProductScanner.nextInt();
                        updateProductScanner.nextLine();

                        if (newQuantity < 0){
                            System.out.println("Quantity can not be negative. Please try again.");
                        }

                        else if(newQuantity == 0){
                            outerLoopRunning = false;
                        }

                        else{
                            userProducts.get(i).setQuantity(newQuantity);
                            System.out.println("The new name has been set to " + userProducts.get(i).getQuantity());
                            outerLoopRunning = false;

                        }

                    }

                    catch (InputMismatchException e){
                        System.out.println("Error: " + e + ". Please try again.");
                    }
                }}



                else{ // none of the 3 options left - either they want to change brand or entered an incorrect character

                    if (menuChoice == 'B'){ //case - update brand

                    while (outerLoopRunning){ 
                           
                        System.out.println("Enter the brand name you would like to change it to or 'exit' to exit: ");
                        String newBrand = updateProductScanner.nextLine();

                        if (newBrand.equals("exit")){
                            outerLoopRunning = false;
                        }

                        else{
                            userProducts.get(i).setBrand(newBrand);
                            System.out.println("The new name has been set to " + userProducts.get(i).getBrand());
                            outerLoopRunning = false;
                        }
                    }
                }

                    else { // case - incorrect character
                        System.out.println("Incorrect option, please try again.");
                    }
                }
            }}}

        
        

    // check if product exists in arrayList

                public boolean checkIfProductExists(int productID){
                    for (int i = 0; i < userProducts.size(); i++){
                        int id = userProducts.get(i).getID();
                        if (id == productID){
                            return true;
                        }
                    }
                    return false;
                }

    // calculation - check the total spending amount for given product

                public double checkProductSpendingAmount(int productID){
                    for (int i = 0; i < userProducts.size(); i++){  
                        if (userProducts.get(i).getID() == productID){  // whent the product is found
                            //calculate the spending amount
                            double spendingAmount = userProducts.get(i).getPrice() * userProducts.get(i).getQuantity();
                            return spendingAmount;
                        }
                    }
                    return 0;
                }

    // calculation - check the total spending amount for all products - no ID check

                public double checkTotalSpendingAmount(){
                    double spendingAmount = 0;
                    for (int i = 0; i < userProducts.size();){
                            //calculate the spending amount
                            spendingAmount += userProducts.get(i).getPrice() * userProducts.get(i).getQuantity();
                            i++;
                        }

                    if (spendingAmount == 0){
                        return 0;
                    } 

                return spendingAmount;
                }

    }

