import java.io.*;
import java.util.LinkedList;
import java.util.Random;

public class Property extends Investments{

    String propertyCountry;
    String propertyTown;
    String propertyStreet;
    String propertyNumber;

    float rentalIncome; // only if the user is renting

    int propertyID;

    public static LinkedList<Property> userProperty= new LinkedList<>();

    public Property(String name, int propertyID, String currency, String InvestmentPosition, String InvestmentType, int dayPurchased,
                    int monthPurchased, int yearPurchased, float currentValue, float purchasePrice, float sellPrice, float tax,
                    String propertyCountry, String propertyTown, String propertyStreet, String propertyNumber, float rentalIncome) {
        this.name = name;
        this.propertyID = propertyID;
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

        this.propertyCountry = propertyCountry;
        this.propertyTown = propertyTown;
        this.propertyStreet = propertyStreet;
        this.propertyNumber = propertyNumber;
        this.rentalIncome = rentalIncome;

    }// end property constructor

    //accessor methods:
    public String getPropertyCountry() {
        return propertyCountry;
    }// end getPropertyCountry

    public String getPropertyTown() {
        return propertyTown;
    }// end getPropertyTown

    public String getPropertyStreet() {
        return propertyStreet;
    }// end getPropertyStreet

    public String getPropertyNumber() {
        return propertyNumber;
    }// end getPropertyNumber

    public float getRentalIncome() {
        return rentalIncome;
    }// end getRentalIncome

    public int getPropertyID() {
        return propertyID;
    }// end getPropertyID


    public static int generatePropertyID(){
        Random r= new Random();
        int r1 = r.nextInt(1000000); // up to a million stock IDs are possible

        for (Property property : userProperty) {
            if (property.getPropertyID()==r1) {
                return generatePropertyID(); // recursion and prevents 2 investment object having the same ID
            }// end if
        }// end for checks all stock objects

        int generatedID = r1;

        return generatedID;
    }// end generateSpendingID


    public static void writeNewPropertyToFile(Property newProperty){

        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Properties.txt");

        // text to file
        try {
            FileWriter myWriter = new FileWriter(filename, true);

            myWriter.write("\n"+ "--NEW Property START--"); // so the program can find the beginning of that property

            myWriter.write("\n"+ newProperty.getName());
            myWriter.write("\n"+ newProperty.getPropertyID());
            myWriter.write("\n"+ newProperty.getCurrency());
            myWriter.write("\n"+ newProperty.getInvestmentPosition());
            myWriter.write("\n"+ newProperty.getInvestmentType());

            myWriter.write("\n"+ newProperty.getDayPurchased());
            myWriter.write("\n"+ newProperty.getMonthPurchased());
            myWriter.write("\n"+ newProperty.getYearPurchased());

            myWriter.write("\n"+ newProperty.getCurrentValue());
            myWriter.write("\n"+ newProperty.getPurchasePrice());
            myWriter.write("\n"+ newProperty.getSellPrice());
            myWriter.write("\n"+ newProperty.getTax());

            myWriter.write("\n"+ newProperty.getPropertyCountry());
            myWriter.write("\n"+ newProperty.getPropertyTown());
            myWriter.write("\n"+ newProperty.getPropertyStreet());
            myWriter.write("\n"+ newProperty.getPropertyNumber());
            myWriter.write("\n"+ newProperty.getRentalIncome());

            myWriter.write("\n"+ "--NEW Property END--"); // so the program can find the end of that property

            myWriter.close();
            System.out.println("Successfully appended to the file");

        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }// end try catch

    }// end writeNewIncomeToFile method



    // Read all of loggedIn user's property investments and put them into a LinkedList
    public static void ReadProperty(){
        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Properties.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals("--NEW Property START--")) {

                    String propertyName = reader.readLine();
                    int propertyID = Integer.parseInt(reader.readLine());
                    String propertyCurrency = reader.readLine();
                    String investmentPosition = reader.readLine();
                    String investmentType = reader.readLine();

                    int purchaseDay = Integer.parseInt(reader.readLine());
                    int purchaseMonth = Integer.parseInt(reader.readLine());
                    int purchaseYear = Integer.parseInt(reader.readLine());

                    float currentValue = Float.parseFloat(reader.readLine());
                    float purchasePrice = Float.parseFloat(reader.readLine());
                    float sellPrice = Float.parseFloat(reader.readLine());
                    float tax = Float.parseFloat(reader.readLine());

                    String propertyCountry = reader.readLine();
                    String propertyTown = reader.readLine();
                    String propertyStreet = reader.readLine();
                    String propertyNumber = reader.readLine();

                    float rentalIncome = Float.parseFloat(reader.readLine());



                    Property newProperty = new Property(propertyName, propertyID, propertyCurrency, investmentPosition,
                            investmentType, purchaseDay, purchaseMonth, purchaseYear, currentValue, purchasePrice, sellPrice,
                            tax, propertyCountry, propertyTown, propertyStreet, propertyNumber, rentalIncome);

                    userProperty.add(newProperty);

                }// end if for if a --NEW Property START-- has been found
            }// end while

        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

       currentUser.setUserProperty(userProperty); // updates linked list for the user


    }// end ReadProperty method

    public static void updatePropertyFile() { // for property removal
        User currentUser = User.currentUser;
        if (currentUser == null) return;

        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath, "Properties.txt");

        try (FileWriter myWriter = new FileWriter(filename, false)) { // overwrite not append
            for (Property property : userProperty) {
                myWriter.write("\n"+ "--NEW Property START--"); // so the program can find the beginning of that property

                myWriter.write("\n"+ property.getName());
                myWriter.write("\n"+ property.getPropertyID());
                myWriter.write("\n"+ property.getCurrency());
                myWriter.write("\n"+ property.getInvestmentPosition());
                myWriter.write("\n"+ property.getInvestmentType());

                myWriter.write("\n"+ property.getDayPurchased());
                myWriter.write("\n"+ property.getMonthPurchased());
                myWriter.write("\n"+ property.getYearPurchased());

                myWriter.write("\n"+ property.getCurrentValue());
                myWriter.write("\n"+ property.getPurchasePrice());
                myWriter.write("\n"+ property.getSellPrice());
                myWriter.write("\n"+ property.getTax());

                myWriter.write("\n"+ property.getPropertyCountry());
                myWriter.write("\n"+ property.getPropertyTown());
                myWriter.write("\n"+ property.getPropertyStreet());
                myWriter.write("\n"+ property.getPropertyNumber());
                myWriter.write("\n"+ property.getRentalIncome());

                myWriter.write("\n"+ "--NEW Property END--"); // so the program can find the end of that property
            }// end for

            System.out.println("Property file updated.");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

    }// end updateIncomeFile method



}// end Property class
