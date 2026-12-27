import java.io.*;
import java.util.LinkedList;
import java.util.Random;

public class CustomInvestment extends Investments{

    String description;
    double extraCosts; // annually
    int customInvestmentID;

    public static LinkedList<CustomInvestment> userCustomInvestments = new LinkedList<>();

    public CustomInvestment(String name, int customInvestmentID, String currency, String InvestmentPosition, String InvestmentType, int dayPurchased, int monthPurchased,
                            int yearPurchased, float currentValue, float purchasePrice, float sellPrice, float tax, double extraCosts, String description) {
        this.name = name;
        this.customInvestmentID = customInvestmentID;
        this.currency = currency;
        this.InvestmentPosition = InvestmentPosition;
        this.InvestmentType = InvestmentType;

        this.dayPurchased = dayPurchased;
        this.monthPurchased = monthPurchased;
        this.yearPurchased = yearPurchased;

        this.currentValue = currentValue;
        this.purchasePrice = purchasePrice;
        this.sellPrice = sellPrice;
        this.tax = tax;

        this.extraCosts = extraCosts;
        this.description = description;
    }// end CustomInvestment constructor

    //accessor methods:
    public String getDescription() {
        return description;
    }// end getDescription

    public double getExtraCosts() {
        return extraCosts;
    }// end getExtraCosts

    public int getCustomInvestmentID() {
        return customInvestmentID;
    }// end getCustomInvestmentID



    public static int generateCustomInvestmentID(){
        Random r= new Random();
        int r1 = r.nextInt(1000000); // up to a million stock IDs are possible

        for (CustomInvestment customInvestment : userCustomInvestments) {
            if (customInvestment.getCustomInvestmentID()==r1) {
                return generateCustomInvestmentID(); // recursion and prevents 2 investment object having the same ID
            }// end if
        }// end for checks all stock objects

        int generatedID = r1;

        return generatedID;
    }// end generateSpendingID

    public static void writeNewCustomInvestmentToFile(CustomInvestment newCustomInvestment){

        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"CustomInvestments.txt");

        // text to file
        try {
            FileWriter myWriter = new FileWriter(filename, true);

            myWriter.write("\n"+ "--NEW Custom Investment START--"); // so the program can find the beginning of that custom investments

            myWriter.write("\n"+ newCustomInvestment.getName());
            myWriter.write("\n"+ newCustomInvestment.getCustomInvestmentID());
            myWriter.write("\n"+ newCustomInvestment.getCurrency());
            myWriter.write("\n"+ newCustomInvestment.getInvestmentPosition());
            myWriter.write("\n"+ newCustomInvestment.getInvestmentType());

            myWriter.write("\n"+ newCustomInvestment.getDayPurchased());
            myWriter.write("\n"+ newCustomInvestment.getMonthPurchased());
            myWriter.write("\n"+ newCustomInvestment.getYearPurchased());

            myWriter.write("\n"+ newCustomInvestment.getCurrentValue());
            myWriter.write("\n"+ newCustomInvestment.getPurchasePrice());
            myWriter.write("\n"+ newCustomInvestment.getSellPrice());
            myWriter.write("\n"+ newCustomInvestment.getTax());

            myWriter.write("\n"+ newCustomInvestment.getExtraCosts());
            myWriter.write("\n"+ newCustomInvestment.getDescription());


            myWriter.write("\n"+ "--NEW Custom Investment END--"); // so the program can find the end of that custom investment

            myWriter.close();
            System.out.println("Successfully appended to the file");

        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }// end try catch

    }// end writeNewIncomeToFile method

    // Read all of loggedIn user's custom investments and put them into a LinkedList
    public static void ReadCustomInvestments(){
        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"CustomInvestments.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals("--NEW Custom Investment START--")) {

                    String stockName = reader.readLine();
                    int customInvestmentID = Integer.parseInt(reader.readLine());
                    String stockCurrency = reader.readLine();
                    String investmentPosition = reader.readLine();
                    String investmentType = reader.readLine();

                    int purchaseDay = Integer.parseInt(reader.readLine());
                    int purchaseMonth = Integer.parseInt(reader.readLine());
                    int purchaseYear = Integer.parseInt(reader.readLine());

                    float currentValue = Float.parseFloat(reader.readLine());
                    float purchasePrice = Float.parseFloat(reader.readLine());
                    float sellPrice = Float.parseFloat(reader.readLine());
                    float tax = Float.parseFloat(reader.readLine());

                    double extraCosts = Double.parseDouble(reader.readLine());
                    String description = reader.readLine();


                    CustomInvestment newCustomInvestment = new CustomInvestment(stockName, customInvestmentID, stockCurrency, investmentPosition,
                            investmentType, purchaseDay, purchaseMonth, purchaseYear, currentValue, purchasePrice, sellPrice,
                            tax, extraCosts, description);

                    userCustomInvestments.add(newCustomInvestment);

                }// end if for if a --NEW Custom Investment START-- has been found
            }// end while

        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

        currentUser.setUserCustomInvestments(userCustomInvestments); // updates linked list for the user


    }// end ReadIncomes method

    public static void updateCustomInvestmentsFile() { // for custom Investment removal
        User currentUser = User.currentUser;
        if (currentUser == null) return;

        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath, "CustomInvestments.txt");

        try (FileWriter myWriter = new FileWriter(filename, false)) { // overwrite not append
            for (CustomInvestment customInvestment : userCustomInvestments) {
                myWriter.write("\n"+ "--NEW Custom Investment START--"); // so the program can find the beginning of that custom investments

                myWriter.write("\n"+ customInvestment.getName());
                myWriter.write("\n"+ customInvestment.getCustomInvestmentID());
                myWriter.write("\n"+ customInvestment.getCurrency());
                myWriter.write("\n"+ customInvestment.getInvestmentPosition());
                myWriter.write("\n"+ customInvestment.getInvestmentType());

                myWriter.write("\n"+ customInvestment.getDayPurchased());
                myWriter.write("\n"+ customInvestment.getMonthPurchased());
                myWriter.write("\n"+ customInvestment.getYearPurchased());

                myWriter.write("\n"+ customInvestment.getCurrentValue());
                myWriter.write("\n"+ customInvestment.getPurchasePrice());
                myWriter.write("\n"+ customInvestment.getSellPrice());
                myWriter.write("\n"+ customInvestment.getTax());

                myWriter.write("\n"+ customInvestment.getExtraCosts());
                myWriter.write("\n"+ customInvestment.getDescription());


                myWriter.write("\n"+ "--NEW Custom Investment END--"); // so the program can find the end of that custom investment
            }// end for

            System.out.println("Custom Investments file updated.");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

    }// end updateIncomeFile method

}// end customInvestments class

