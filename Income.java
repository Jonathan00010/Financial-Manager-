import java.io.*;
import java.util.LinkedList;
import java.util.Random;

public class Income {

    // idea : setup recurring incomes

    String incomeName;
    Float incomeAmount;
    String incomeAccount; // what account does the income go into

    int incomeDay;
    int incomeMonth;
    int incomeYear;


    int incomeID; //unique integer for each Income object

    public static int generateIncomeID(){
        Random r= new Random();
        int r1 = r.nextInt(1000000); // up to a million Income IDs are possible

        for (Income income : userIncome) {
            if (income.getIncomeID()==r1) {
                return generateIncomeID(); // recursion and prevents 2 Income object having the same ID
            }// end if
        }// end for checks all Income objects

        int generatedID = r1;

        return generatedID;
    }// end generateSpendingID


    public static LinkedList<Income> userIncome = new LinkedList<>();


    public Income(String incomeName, Float incomeAmount, String incomeAccount,
                  int incomeDay, int incomeMonth, int incomeYear, int incomeID) {

        this.incomeName = incomeName; // the type of the income
        this.incomeAmount = incomeAmount; // the value of this income
        this.incomeAccount = incomeAccount;

        this.incomeDay = incomeDay;
        this.incomeMonth = incomeMonth;
        this.incomeYear = incomeYear;

        this.incomeID = incomeID;

    }// end Income constructor

    //accessor methods:
    public String getIncomeName() {
        return incomeName;
    }// end getIncomeName
    public String getIncomeAccount() {
        return incomeAccount;
    }// end getIncomeAccount
    public Float getIncomeAmount() {
        return (float) (Math.round(incomeAmount * 100.0) / 100.0);
    }// end getIncomeAmount
    public int getIncomeDay() {
        return incomeDay;
    }// end getIncomeDay
    public int getIncomeMonth() {
        return incomeMonth;
    }// end getIncomeMonth
    public int getIncomeYear() {
        return incomeYear;
    }// end getIncomeYear
    public int getIncomeID() {
        return incomeID;
    }// end getincomeID





    public static void writeNewIncomeToFile(Income newIncome){

        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Income.txt");

        // text to file
        try {
            FileWriter myWriter = new FileWriter(filename, true);

            myWriter.write("\n"+ "--NEW Income START--"); // so the program can find the beginning of that income
            myWriter.write("\n"+ newIncome.getIncomeName());
            myWriter.write("\n"+ newIncome.getIncomeAmount());
            myWriter.write("\n"+ newIncome.getIncomeAccount());
            myWriter.write("\n"+ newIncome.getIncomeDay());
            myWriter.write("\n"+ newIncome.getIncomeMonth());
            myWriter.write("\n"+ newIncome.getIncomeYear());
            myWriter.write("\n"+ newIncome.getIncomeID());
            myWriter.write("\n"+ "--NEW Income END--"); // so the program can find the end of that income

            myWriter.close();
            System.out.println("Successfully appended to the file");

        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }// end try catch

    }// end writeNewIncomeToFile method


    // Read all of loggedIn user's Incomes and put them into a LinkedList
    public static void ReadIncomes(){
        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Income.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals("--NEW Income START--")) {

                    String incomeName = reader.readLine();
                    float incomeAmount = Float.parseFloat(reader.readLine());
                    String incomeAccount = reader.readLine();

                    int incomeDay = Integer.parseInt(reader.readLine());
                    int incomeMonth = Integer.parseInt(reader.readLine());
                    int incomeYear = Integer.parseInt(reader.readLine());

                    int incomeID = Integer.parseInt(reader.readLine());


                    Income newIncome = new Income(incomeName, incomeAmount, incomeAccount, incomeDay, incomeMonth, incomeYear, incomeID);
                    userIncome.add(newIncome);

                }// end if for if a --NEW income START-- has been found
            }// end while

        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

        currentUser.setUserIncome(userIncome); // updates linked list for the user


    }// end ReadIncomes method


    public static void updateIncomesFile() { // for Income removal
        User currentUser = User.currentUser;
        if (currentUser == null) return;

        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath, "Income.txt");

        try (FileWriter writer = new FileWriter(filename, false)) { // overwrite
            for (Income income : userIncome) {
                writer.write("--NEW Income START--\n");
                writer.write(income.getIncomeName() + "\n");
                writer.write(income.getIncomeAmount() + "\n");
                writer.write(income.getIncomeAccount() + "\n");
                writer.write(income.getIncomeDay() + "\n");
                writer.write(income.getIncomeMonth() + "\n");
                writer.write(income.getIncomeYear() + "\n");
                writer.write(income.getIncomeID() + "\n");
                writer.write("--NEW Income END--\n");
            }// end for
            System.out.println("Income file updated.");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

    }// end updateIncomeFile method

}// end income class
