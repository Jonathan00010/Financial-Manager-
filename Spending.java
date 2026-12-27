import java.io.*;
import java.util.LinkedList;
import java.util.Random;

public class Spending {

    // idea : setup recurring expenditures

    String spendingName;
    Float spendingAmount;
    String spendingAccount; // what account did you spend the money from



    int spendingDay;
    int spendingMonth;
    int spendingYear;

    int spendingID; //unique integer for each Spending object


    //float annualSpending;
    //float monthlySpending;


    public static LinkedList<Spending> userSpending = new LinkedList<>();

    public Spending(String spendingName, Float spendingAmount, String spendingAccount,
                    int spendingDay, int spendingMonth, int spendingYear, int spendingID) {

        this.spendingAccount = spendingAccount;
        this.spendingAmount = spendingAmount;
        this.spendingName = spendingName;


        this.spendingDay = spendingDay;
        this.spendingMonth = spendingMonth;
        this.spendingYear = spendingYear;

        this.spendingID = spendingID;
    }// end Spending Constructor

    //accessor methods:
    public String getSpendingName() {
        return spendingName;
    }// end getSpendingName
    public Float getSpendingAmount() {
        return (float) (Math.round(spendingAmount * 100.0) / 100.0);
    }// end getSpendingAmount
    public String getSpendingAccount() {
        return spendingAccount;
    }// end getSpendingAccount
    public int getSpendingDay() {
        return spendingDay;
    }// end getSpending Day
    public int getSpendingMonth() {
        return spendingMonth;
    }// end getSpendingMonth
    public int getSpendingYear() {
        return spendingYear;
    }// end getSpendingYear
    public int getSpendingID() {
        return spendingID;
    }// end getSpendingID


    public static int generateSpendingID(){
        Random r= new Random();
        int r1 = r.nextInt(1000000); // up to a million Spending IDs are possible

        for (Spending spending : userSpending) {
            if (spending.getSpendingID()==r1) {
                return generateSpendingID(); // recursion and prevents 2 spending object having the same ID
            }// end if
        }// end for checks all spending objects

        int generatedID = r1;

        return generatedID;
    }// end generateSpendingID

    public static void writeNewSpendingToFile(Spending newSpending){

        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Spending.txt");
        //System.out.println(User.currentUser);

        // text to file
        try {
            FileWriter myWriter = new FileWriter(filename, true);

            myWriter.write("\n"+ "--NEW Spending START--"); // so the program can find the beginning of that user
            myWriter.write("\n"+ newSpending.getSpendingName());
            myWriter.write("\n"+ newSpending.getSpendingAmount());
            myWriter.write("\n"+ newSpending.getSpendingAccount());
            myWriter.write("\n"+ newSpending.getSpendingDay());
            myWriter.write("\n"+ newSpending.getSpendingMonth());
            myWriter.write("\n"+ newSpending.getSpendingYear());
            myWriter.write("\n"+ newSpending.getSpendingID());
            myWriter.write("\n"+ "--NEW Spending END--"); // so the program can find the end of that user

            myWriter.close();
            System.out.println("Successfully appended to the file");

        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }// end try catch



    }// end writeNewSpendingToFile method


    // Read all of loggedIn user's Spending's and put them into a LinkedList
    public static void ReadSpendings(){
        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Spending.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals("--NEW Spending START--")) {

                    String spendingName = reader.readLine();
                    float spendingAmount = Float.parseFloat(reader.readLine());
                    String spendingAccount = reader.readLine();

                    int spendingDay = Integer.parseInt(reader.readLine());
                    int spendingMonth = Integer.parseInt(reader.readLine());
                    int spendingYear = Integer.parseInt(reader.readLine());

                    int spendingID = Integer.parseInt(reader.readLine());


                    Spending newSpending = new Spending(spendingName, spendingAmount, spendingAccount, spendingDay, spendingMonth, spendingYear, spendingID);
                    userSpending.add(newSpending);

                }// end if for if a --NEW spending START-- has been found
            }// end while

        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

        currentUser.setUserSpending(userSpending); // updates linked list for the user


    }// end ReadSpendings method


    public static void updateSpendingsFile() { // for spending removal
        User currentUser = User.currentUser;
        if (currentUser == null) return;

        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath, "Spending.txt");

        try (FileWriter myWriter = new FileWriter(filename, false)) { // overwrite
            for (Spending spending : userSpending) {

                myWriter.write("\n"+ "--NEW Spending START--"); // so the program can find the beginning of that expenditure
                myWriter.write("\n"+ spending.getSpendingName());
                myWriter.write("\n"+ spending.getSpendingAmount());
                myWriter.write("\n"+ spending.getSpendingAccount());
                myWriter.write("\n"+ spending.getSpendingDay());
                myWriter.write("\n"+ spending.getSpendingMonth());
                myWriter.write("\n"+ spending.getSpendingYear());
                myWriter.write("\n"+ spending.getSpendingID());
                myWriter.write("\n"+ "--NEW Spending END--"); // so the program can find the end of that expenditure;

            }// end for
            System.out.println("Spending file updated.");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

    }// end updateSpendingFile method



}// end Spending class
