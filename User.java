import java.io.*;
import java.util.LinkedList;
import java.nio.file.*;


public class User {


    public static LinkedList<User> usersList = new LinkedList<>();



    public LinkedList<Income> userIncome;
    public LinkedList<Accounts> userAccounts;
    public LinkedList<Spending> userSpending;

    //investments linkedLists
    public LinkedList<Stock> userStocks;
    public LinkedList<Property> userProperty;
    public LinkedList<CustomInvestment> userCustomInvestments;


    public static User currentUser;


    String firstName;
    String lastName;
    String username;
    String password;




    public User(String firstName, String lastName, String username, String password, LinkedList<Income> userIncome,
                LinkedList<Accounts> userAccounts, LinkedList<Spending> userSpending, LinkedList<Stock> userStocks,
                LinkedList<Property> userProperty, LinkedList<CustomInvestment> userCustomInvestments){
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;

        this.userIncome = userIncome;
        this.userAccounts = userAccounts;
        this.userSpending = userSpending;

        this.userStocks = userStocks;
        this.userProperty = userProperty;
        this.userCustomInvestments = userCustomInvestments;
    }// end User constructor

    //accessor methods:
    public String getFirstName() {
        return firstName;
    }// end getFirstName
    public String getLastName() {
        return lastName;
    }// end getLastName
    public String getUsername() {
        return username;
    }// end getUsername
    public String getPassword() {
        return password;
    }// end getPassword



    //modifier methods:
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }// end setFirstName

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }// end setLastName


    public void setPassword(String password) {
        this.password = password;
    }// end setPassword

    public void setUserIncome(LinkedList<Income> userIncome) {
        this.userIncome = userIncome;
    }// end setUserIncome

    public void setUserAccounts(LinkedList<Accounts> userAccounts) {
        this.userAccounts = userAccounts;
    }// end setUserAccounts

    public void setUserSpending(LinkedList<Spending> userSpending) {
        this.userSpending = userSpending;
    }// end setUserSpending

    public void setUserStocks(LinkedList<Stock> userStocks) {
        this.userStocks = userStocks;
    }// end setUserStocks

    public void setUserProperty(LinkedList<Property> userProperty) {
        this.userProperty = userProperty;
    }// end setUserProperty

    public void setUserCustomInvestments(LinkedList<CustomInvestment> userCustomInvestments) {
        this.userCustomInvestments = userCustomInvestments;
    }// end setUserCustomInvestments

    public static User findUserByUsername(String username) {
        for (User user : usersList) {
            if (user.getUsername().equals(username)) {
                return user;
            }// if User username = Inputted username
        }// end for loop searching for user in the list of users
        return null; // not found
    }// end findUserByUsername method

    public static boolean checkLogin(String username, String inputPassword) {
        System.out.println(username); // debugging
        System.out.println(usersList); // debugging

        User user = findUserByUsername(username);
        System.out.println(user); // debugging

        if (user == null) {
            return false; // user not found
        }// end if user not found
        if (inputPassword.equals(user.getPassword())){
            currentUser = user;
        }// end if password correct set current user to user

        return inputPassword.equals(user.getPassword()); // return a true or false weather the user entered the correct password or not
    }// end checkLogin



    public static void writeNewUserToFile(User user){
        // text to file
        try {
            FileWriter myWriter = new FileWriter("ProgramData\\Users.txt", true);

            myWriter.write("\n"+ "--NEW USER START--"); // so the program can find the beginning of that user
            myWriter.write("\n"+ user.getFirstName());
            myWriter.write("\n"+ user.getLastName());
            myWriter.write("\n"+ user.getUsername());
            myWriter.write("\n"+ user.getPassword());
            myWriter.write("\n"+ "--NEW USER END--"); // so the program can find the end of that user

            myWriter.close();
            System.out.println("Successfully appended to the file");

        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }// end try catch


    }// end WriteNewUserToFile method


    public static void readUsersFile(){
        try (BufferedReader reader = new BufferedReader(new FileReader("ProgramData\\Users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals("--NEW USER START--")) {
                    String firstName = reader.readLine();
                    String lastName = reader.readLine();
                    String username = reader.readLine();
                    String password = reader.readLine();

                    // only stores first name, lats name, username and password in Users.txt
                    // so other attributes are left as null to be set once the user has logged in to also save on performance
                    User user = new User(firstName, lastName, username, password, null,null,
                            null, null, null, null);

                    usersList.add(user);
                }// end if for if a --NEW USER START-- has been found
            }// end while

        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

    }// end readUsersFile

    public static void createUserFiles(String username) {
        //creates the directory object which is named the username of the user
        File directory = new File("ProgramData",username);

        if (!directory.exists()) { // if it already exists then doesn't create
            boolean created = directory.mkdir(); //creates the directory
            if (created) {
                System.out.println("User Directory created successfully");
            } else {
                System.out.println("User Failed to create directory");
            }// end if else
        } else {
            System.out.println("User Directory already exists");
        }// end if else

        // creates required files for the new user for the program to run correctly in the new user folder:
        String folderPath = "ProgramData\\" + username;
        File incomeFilename = new File(folderPath,"Income.txt"); //creates a income file for the user
        try {
            FileWriter myWriter = new FileWriter(incomeFilename, true);
            myWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }// end try catch

        File accountsFilename = new File(folderPath,"Accounts.txt"); //creates a income file for the user
        try {
            FileWriter myWriter = new FileWriter(accountsFilename, true);
            myWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }// end try catch

        File spendingFilename = new File(folderPath,"Spending.txt"); //creates a spending file for the user
        try {
            FileWriter myWriter = new FileWriter(spendingFilename, true);
            myWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }// end try catch

        File stocksFilename = new File(folderPath,"Stocks.txt"); //creates a stocks file for the user
        try {
            FileWriter myWriter = new FileWriter(stocksFilename, true);
            myWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }// end try catch

        File propertyFilename = new File(folderPath,"Properties.txt"); //creates a stocks file for the user
        try {
            FileWriter myWriter = new FileWriter(propertyFilename, true);
            myWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }// end try catch

        File customInvestmentsFilename = new File(folderPath,"CustomInvestments.txt"); //creates a custom Investments file for the user
        try {
            FileWriter myWriter = new FileWriter(customInvestmentsFilename, true);
            myWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }// end try catch

    }// end CreateUserFile method



    public static void setUserLoggedIn(User currentUser){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("ProgramData\\isLoggedIn.txt"))) {
            writer.write(currentUser.getFirstName()+"\n");
            writer.write(currentUser.getLastName()+"\n");
            writer.write(currentUser.getUsername()+"\n");
            writer.write(currentUser.getPassword()+"\n");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch
    }// end setUserLoggedIn method

    //overwrites the lines to nothing if remember me user logs out
    public static void clearUserLoggedIn() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("ProgramData\\isLoggedIn.txt"))) {
            // 4 blank lines:
            writer.write("\n");
            writer.write("\n");
            writer.write("\n");
            writer.write("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch
    }// end clearUserLoggedIn method


    public static void deleteUser() throws IOException {
        User currentUser = User.currentUser;
        String username = currentUser.getUsername();
        Path directory = Paths.get("ProgramData",username);

        Files.walk(directory)
                .sorted((a, b) -> b.compareTo(a))   // delete files in the folder first then deletes empty folder
                .forEach(path -> {
                    try {
                        Files.delete(path);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }// end try catch
                });

        System.out.println("Directory deleted Successfully");
    }// end deleteAccountFolder

    public static void updateUserFile() { // for User removal
        File filename = new File("ProgramData\\Users.txt");

        try (FileWriter myWriter = new FileWriter(filename, false)) { // overwrite
            for (User user : usersList) {
                myWriter.write("\n"+ "--NEW USER START--"); // so the program can find the beginning of that user
                myWriter.write("\n"+ user.getFirstName());
                myWriter.write("\n"+ user.getLastName());
                myWriter.write("\n"+ user.getUsername());
                myWriter.write("\n"+ user.getPassword());
                myWriter.write("\n"+ "--NEW USER END--"); // so the program can find the end of that user
            }// end for
            System.out.println("User file updated.");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

    }// end updateIncomeFile method


}// end User Class
