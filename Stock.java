import java.io.*;
import java.util.LinkedList;
import java.util.Random;

public class Stock extends Investments{


    // inherits name and value attributs from Investments

    double marketCap;
    String stockSymbol;
    float numberOfShares;
    int stockID;




    public static LinkedList<Stock> userStocks = new LinkedList<>();


    public Stock(String name, int stockID, String currency, String InvestmentPosition, String InvestmentType, int dayPurchased, int monthPurchased,
                 int yearPurchased, float currentValue, float purchasePrice, float sellPrice, float tax, double marketCap, String stockSymbol, float numberOfShares){
        this.name = name;
        this.stockID = stockID;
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

        this.marketCap = marketCap;
        this.stockSymbol = stockSymbol;
        this.numberOfShares = numberOfShares;

    }// end stock constructor

    //accessor methods:
    public double getMarketCap() {
        return marketCap;
    }// end getMarketCap

    public String getStockSymbol() {
        return stockSymbol;
    }// end getStockSymbol

    public float getNumberOfShares() {
        return numberOfShares;
    }// end getNumberOfShares

    public int getStockID() {
        return stockID;
    }// end getStockID


    public static int generateStockID(){
        Random r= new Random();
        int r1 = r.nextInt(1000000); // up to a million stock IDs are possible

        for (Stock stock : userStocks) {
            if (stock.getStockID()==r1) {
                return generateStockID(); // recursion and prevents 2 investment object having the same ID
            }// end if
        }// end for checks all stock objects

        int generatedID = r1;

        return generatedID;
    }// end generateSpendingID

    public static void writeNewStockToFile(Stock newStock){

        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Stocks.txt");

        // text to file
        try {
            FileWriter myWriter = new FileWriter(filename, true);

            myWriter.write("\n"+ "--NEW Stock START--"); // so the program can find the beginning of that stock

            myWriter.write("\n"+ newStock.getName());
            myWriter.write("\n"+ newStock.getStockID());
            myWriter.write("\n"+ newStock.getCurrency());
            myWriter.write("\n"+ newStock.getInvestmentPosition());
            myWriter.write("\n"+ newStock.getInvestmentType());

            myWriter.write("\n"+ newStock.getDayPurchased());
            myWriter.write("\n"+ newStock.getMonthPurchased());
            myWriter.write("\n"+ newStock.getYearPurchased());

            myWriter.write("\n"+ newStock.getCurrentValue());
            myWriter.write("\n"+ newStock.getPurchasePrice());
            myWriter.write("\n"+ newStock.getSellPrice());
            myWriter.write("\n"+ newStock.getTax());
            myWriter.write("\n"+ newStock.getMarketCap());
            myWriter.write("\n"+ newStock.getStockSymbol());
            myWriter.write("\n"+ newStock.getNumberOfShares());

            myWriter.write("\n"+ "--NEW Stock END--"); // so the program can find the end of that stock

            myWriter.close();
            System.out.println("Successfully appended to the file");

        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }// end try catch

    }// end writeNewIncomeToFile method

    // Read all of loggedIn user's stocks investments and put them into a LinkedList
    public static void ReadStocks(){
        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Stocks.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals("--NEW Stock START--")) {

                    String stockName = reader.readLine();
                    int stockID = Integer.parseInt(reader.readLine());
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

                    double marketCap = Double.parseDouble(reader.readLine());

                    String stockSymbol = reader.readLine();

                    float numberOfShares  = Float.parseFloat(reader.readLine());



                    Stock newStock = new Stock(stockName, stockID, stockCurrency, investmentPosition,
                            investmentType, purchaseDay, purchaseMonth, purchaseYear, currentValue, purchasePrice, sellPrice,
                            tax, marketCap, stockSymbol, numberOfShares);

                    userStocks.add(newStock);

                }// end if for if a --NEW stock START-- has been found
            }// end while

        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

        currentUser.setUserStocks(userStocks); // updates linked list for the user


    }// end ReadIncomes method


    public static void updateStocksFile() { // for stock removal
        User currentUser = User.currentUser;
        if (currentUser == null) return;

        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath, "Stocks.txt");

        try (FileWriter myWriter = new FileWriter(filename, false)) { // overwrite not append
            for (Stock stock : userStocks) {
                myWriter.write("\n"+ "--NEW Stock START--"); // so the program can find the beginning of that stock

                myWriter.write("\n"+ stock.getName());
                myWriter.write("\n"+ stock.getStockID());
                myWriter.write("\n"+ stock.getCurrency());
                myWriter.write("\n"+ stock.getInvestmentPosition());
                myWriter.write("\n"+ stock.getInvestmentType());

                myWriter.write("\n"+ stock.getDayPurchased());
                myWriter.write("\n"+ stock.getMonthPurchased());
                myWriter.write("\n"+ stock.getYearPurchased());

                myWriter.write("\n"+ stock.getCurrentValue());
                myWriter.write("\n"+ stock.getPurchasePrice());
                myWriter.write("\n"+ stock.getSellPrice());
                myWriter.write("\n"+ stock.getTax());
                myWriter.write("\n"+ stock.getMarketCap());
                myWriter.write("\n"+ stock.getStockSymbol());
                myWriter.write("\n"+ stock.getNumberOfShares());

                myWriter.write("\n"+ "--NEW Stock END--"); // so the program can find the end of that stock
            }// end for

            System.out.println("Stock file updated.");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

    }// end updateIncomeFile method



}// end Stocks class
