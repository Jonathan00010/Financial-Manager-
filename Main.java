
import javax.swing.*;
import java.io.*;


public class Main {

    public static void main(String[] args) {



        createProgramDataFolder(); // checks if a ProgramData directory has been created and if not it creates it
        createUsersFile(); // checks if a Users.txt file has been created and if not it creates it

        // reads Users.txt file
        User.readUsersFile();  // add Users to User List from file to linked list

        loggedIn(); // checks if user is already logged in


        //System.out.println("userlist:"+User.usersList); // debugging


    }// end main method


    // ProgramData stores all information which needs saving for the relaunch of the program
    public static void createProgramDataFolder() {
        File directory = new File("ProgramData"); //creates the directory object

        if (!directory.exists()) { // if it already exists then doesn't create
            boolean created = directory.mkdir(); //creates the directory

            if (created) {
                System.out.println("ProgramData directory created successfully");
            } else {
                System.out.println("ProgramData failed to create directory");
            }// end if else

        } else {
            System.out.println("ProgramData Directory already exists");
        }// end if else
    }// end CreateProgramDataFile method

    public static void createUsersFile(){ // creates Users.txt and the isLoggedIn file

        try {
            FileWriter myWriter = new FileWriter("ProgramData\\Users.txt", true);
            myWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }// end try catch

        try {
            FileWriter myWriter = new FileWriter("ProgramData\\isLoggedIn.txt", true);
            myWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }// end try catch


    }// end createUsersFile method

    public static void loggedIn() {
        String firstName = null;
        String lastName = null;
        String username = null;
        String password = null;


        File loginFile = new File("ProgramData\\isLoggedIn.txt");
        // gets remember me user details or null if no remember me user
        try (BufferedReader reader = new BufferedReader(new FileReader(loginFile))) {
            firstName = reader.readLine(); // reads the users firstname
            lastName = reader.readLine(); // reads the users lastname
            username = reader.readLine(); // reads the username
            password = reader.readLine(); // reads the password
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch


        // check if it has the stored credentials
        boolean hasStoredUser = username != null && !username.isBlank() && password != null && !password.isBlank();


        GUI gui = new GUI();   // creates the GUI either way

        if (hasStoredUser && User.checkLogin(username, password)) { // if it has it then do log in procces
            System.out.println("login successful");
            GUI.dashboardWelcomeLabel.setText("Hello, " + User.currentUser.getFirstName());

            //load user data

            // Income
            Income.userIncome.clear();
            Income.ReadIncomes();
            gui.populateIncomeList();

            //accounts
            Accounts.userAccount.clear();
            Accounts.ReadAccounts();
            gui.populateAccountsList();

            // spending :
            Spending.userSpending.clear();
            Spending.ReadSpendings();
            gui.populateSpendingList();

            //investments:
            Stock.userStocks.clear();
            Stock.ReadStocks();

            Property.userProperty.clear();
            Property.ReadProperty();

            CustomInvestment.userCustomInvestments.clear();
            CustomInvestment.ReadCustomInvestments();

            gui.populateInvestmentsList();

            gui.showMainCard("Dashboard");
        } else {
            // no saved login go to login panel
            gui.showMainCard("Login");
        }// end if else
    }// end loggedIn method


}// end Main