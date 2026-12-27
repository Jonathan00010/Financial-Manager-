import javax.swing.*;
import java.io.*;
import java.util.*;

public class Accounts {


    String accountName;
    String accountType;
    String accountCurrency;




    public static LinkedList<Accounts> userAccount = new LinkedList<>();


    public static String[][] accountHistory;


    public Accounts(String accountName, String accountType, String accountCurrency){
        this.accountName = accountName;
        this.accountType = accountType;
        this.accountCurrency = accountCurrency;
    }// end Accounts constructor

    //accessor methods:
    public String getAccountName() {
        return accountName;
    }// end getAccountName

    public String getAccountType() {
        return accountType;
    }// end getAccountType

    public String getAccountCurrency() {
        return accountCurrency;
    }// end getAccountCurrency




    // to Strings
    @Override
    public String toString() {
        return accountName; // what gets displayed
    }// end toString


    public static void writeNewAccountToFile(Accounts newAccount){

        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Accounts.txt");
        //System.out.println(User.currentUser);

        // text to file
        try {
            FileWriter myWriter = new FileWriter(filename, true);

            myWriter.write("\n"+ "--NEW Account START--"); // so the program can find the beginning of that account
            myWriter.write("\n"+ newAccount.getAccountName());
            myWriter.write("\n"+ newAccount.getAccountType());
            myWriter.write("\n"+ newAccount.getAccountCurrency());
            myWriter.write("\n"+ "--NEW Account END--"); // so the program can find the end of that account

            myWriter.close();
            System.out.println("Successfully appended to the file");

        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }// end try catch


    }// end writeNewAccountToFile method


    // Read all of loggedIn user's accounts and put them into a LinkedList
    public static void ReadAccounts(){
        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath,"Accounts.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals("--NEW Account START--")) { // if new account line found read new 6 lines under it to create a new account

                    String accountName = reader.readLine();
                    String accountType = reader.readLine();
                    String accountCurrency = reader.readLine();

                    Accounts newAccount = new Accounts(accountName, accountType, accountCurrency);
                    userAccount.add(newAccount);

                }// end if for if a --NEW Account START-- has been found
            }// end while

        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

        currentUser.setUserAccounts(userAccount); // updates linked list for the user


    }// end ReadSpendings method

    public static void updateAccountsFile() { // for account removal
        User currentUser = User.currentUser;
        if (currentUser == null) return;

        String folderPath = "ProgramData\\" + currentUser.getUsername();
        File filename = new File(folderPath, "Accounts.txt");

        try (FileWriter writer = new FileWriter(filename, false)) { // overwrite file
            for (Accounts account : userAccount) {
                writer.write("--NEW Account START--\n");
                writer.write(account.getAccountName() + "\n");
                writer.write(account.getAccountType() + "\n");
                writer.write(account.getAccountCurrency() + "\n");
                writer.write("--NEW Account END--\n");
            }
            System.out.println("Accounts file updated.");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch
    }// end updateAccountsFile method

    public static Accounts findAccountByAccountName(String accountName) {
        for (Accounts account : userAccount) {
            if (account.getAccountName().equals(accountName)) {
                return account;
            }// if Account name = Inputted name
        }// end for loop searching for Accounts in the list of accounts
        return null; // not found
    }// end findAccountByAccountName method









    public static void updateAccountHistoryFile(Accounts account, String[][] historyArray){

        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        String file = account.getAccountName()+"AccountHistory.txt";
        File filename = new File(folderPath,file);


        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, false))) {
            for (String[] row : historyArray) {
                writer.write("--NEW HistoryItem START--");
                writer.newLine();

                for (String item : row) {
                    writer.write(item);
                    writer.newLine();
                }// end for

                writer.write("--NEW HistoryItem END--");
                writer.newLine();
            }// end for
            System.out.println("History saved to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

    }// end accountHistoryFile method

    public static void newAccountHistoryItem(Accounts account, Income newIncome, Spending newSpending) {

        int oldLen = (accountHistory == null) ? 0 : accountHistory.length; // length of old array

        // puts the exsiting history in a holder 2D array
        String[][] holder = new String[oldLen][9];
        for (int i = 0; i < oldLen; i++) {
            if (accountHistory[i] != null) {
                for (int j = 0; j < Math.min(9, accountHistory[i].length); j++) {
                    holder[i][j] = accountHistory[i][j];
                }// end for
            }// end if
        }// end for

        // then makes a new version of account History with 1 more row
        accountHistory = new String[oldLen + 1][9];
        for (int i = 0; i < oldLen; i++) {
            System.arraycopy(holder[i], 0, accountHistory[i], 0, 9); // copies array into a holder array to expand
        }// end for

        int newRow = oldLen; // new entry row

        // calculate old balance
        float prevBal = 0f;
        if (oldLen > 0 && holder[oldLen - 1][7] != null && !holder[oldLen - 1][7].isEmpty()) {
            try {
                prevBal = Float.parseFloat(holder[oldLen - 1][7]);
            } catch (NumberFormatException ignored) {}
        }// end if

        if (newIncome != null) {
            accountHistory[newRow][0] = "Income";
            accountHistory[newRow][1] = newIncome.getIncomeName();
            accountHistory[newRow][2] = "+" + newIncome.getIncomeAmount();
            accountHistory[newRow][3] = newIncome.getIncomeAccount();
            accountHistory[newRow][4] = Integer.toString(newIncome.getIncomeDay());
            accountHistory[newRow][5] = Integer.toString(newIncome.getIncomeMonth());
            accountHistory[newRow][6] = Integer.toString(newIncome.getIncomeYear());
            accountHistory[newRow][7] = Float.toString((float)(Math.round((prevBal + newIncome.getIncomeAmount()) * 100.0) / 100.0));
            accountHistory[newRow][8] = Integer.toString((newIncome.getIncomeID()));
        }// end if

        if (newSpending != null) {
            accountHistory[newRow][0] = "Expenditure";
            accountHistory[newRow][1] = newSpending.getSpendingName();
            accountHistory[newRow][2] = "-" + newSpending.getSpendingAmount();
            accountHistory[newRow][3] = newSpending.getSpendingAccount();
            accountHistory[newRow][4] = Integer.toString(newSpending.getSpendingDay());
            accountHistory[newRow][5] = Integer.toString(newSpending.getSpendingMonth());
            accountHistory[newRow][6] = Integer.toString(newSpending.getSpendingYear());
            accountHistory[newRow][7] = Float.toString((float) (Math.round((prevBal - newSpending.getSpendingAmount()) * 100.0) / 100.0));
            accountHistory[newRow][8] = Integer.toString((newSpending.getSpendingID()));
        }// end if

        System.out.println(Arrays.deepToString(accountHistory)); //debugging

        //save the updated array to the file
        updateAccountHistoryFile(account, accountHistory);
    }// end newAccountHistoryItem

    public static void readAccountHistory(Accounts account){
        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        String file = account.getAccountName()+"AccountHistory.txt";
        File filename = new File(folderPath,file);

        int itemCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.equals("--NEW HistoryItem START--")) {
                    itemCount++;
                }// end if  ( if line found +1 to the count )
            }// end while

        } catch (IOException e) {
            e.printStackTrace();
        }// end try catch

        // makes a new array for the requested account to match the size of the amount of items in the history
        accountHistory = new String[itemCount][9];

        for (int i =0; i<itemCount;) {
            try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().equals("--NEW HistoryItem START--")) { // if new account line found read new 6 lines under it to create a new account

                        String itemType = reader.readLine();
                        String itemName = reader.readLine();
                        String itemAmount = reader.readLine();
                        String itemAccount = reader.readLine();

                        String itemDay = reader.readLine();
                        String itemMonth = reader.readLine();
                        String itemYear = reader.readLine();

                        String itemBalance = reader.readLine();

                        String itemID = reader.readLine();

                        while ((line = reader.readLine()) != null && !line.trim().equals("--NEW HistoryItem END--")) {
                            // Do nothing
                        }// end while for making sure the file reader cursor moves past --NEW Account END--.

                        accountHistory[i][0] = itemType;
                        accountHistory[i][1] = itemName;
                        accountHistory[i][2] = itemAmount;
                        accountHistory[i][3] = itemAccount;
                        accountHistory[i][4] = itemDay;
                        accountHistory[i][5] = itemMonth;
                        accountHistory[i][6] = itemYear;
                        accountHistory[i][7] = itemBalance;
                        accountHistory[i][8] = itemID;
                        i++;


                    }// end if for if a --NEW HistoryItem  START-- has been found
                }// end while

            } catch (IOException e) {
                e.printStackTrace();
            }// end try catch
        }// end for

        sortAccountHistory();
        recomputeBalancesInPlace(accountHistory);

    }// end readAccountHistory method

    public static void sortAccountHistory(){
        Arrays.sort(accountHistory, new Comparator<String[]>() {
            @Override
            public int compare(String[] a, String[] b) {
                int yearA = Integer.parseInt(a[6]);
                int monthA = Integer.parseInt(a[5]);
                int dayA = Integer.parseInt(a[4]);

                int yearB = Integer.parseInt(b[6]);
                int monthB = Integer.parseInt(b[5]);
                int dayB = Integer.parseInt(b[4]);

                // Sort by year then month then day
                if (yearA != yearB) return Integer.compare(yearA, yearB);
                if (monthA != monthB) return Integer.compare(monthA, monthB);
                return Integer.compare(dayA, dayB);

            }// end compare
        }); // end array sort

    }// end sortAccountHistory

    public static void createAccountHistoryFile(Accounts account, float startingBalance){
        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        String file = account.getAccountName()+"AccountHistory.txt";
        File filename = new File(folderPath,file);

        try {
            FileWriter writer = new FileWriter(filename, true);

            writer.write("--NEW HistoryItem START--\n");
            writer.write("Starting Balance\n");
            writer.write("N/A\n");
            writer.write(Float.toString(startingBalance) + "\n");
            writer.write(account+"\n");
            writer.write("0\n");
            writer.write("0\n");
            writer.write("0\n");
            writer.write(Float.toString(startingBalance) + "\n");
            writer.write("N/A\n");
            writer.write("--NEW HistoryItem  END--\n");

            writer.close();
            System.out.println("Successfully appended to the file");

        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }// end try catch

    }// end createAccountHistoryFile


    public static void deleteAccountHistoryFile(Accounts account){

        User currentUser = User.currentUser;
        String folderPath = "ProgramData\\" + currentUser.getUsername();
        String file = account.getAccountName()+"AccountHistory.txt";
        File filename = new File(folderPath,file);

        if (filename.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("Failed to delete the file or file does not exist.");
        }
    }// end deleteAccountHistoryFile

    // deleting an income
    public static void removeIncomeAccountHistoryItem(Income incomeToDelete){
        if (incomeToDelete == null) return;
        Accounts acc = Accounts.findAccountByAccountName(incomeToDelete.getIncomeAccount());
        removeHistoryRowById(acc, Integer.toString(incomeToDelete.getIncomeID()), "Income");
    }// end removeIncomeAccountHistoryItem


    // deleting an expenditure
    public static void removeExpenditureAccountHistoryItem(Spending spendingToDelete){
        if (spendingToDelete == null) return;
        Accounts acc = Accounts.findAccountByAccountName(spendingToDelete.getSpendingAccount());
        removeHistoryRowById(acc, Integer.toString(spendingToDelete.getSpendingID()), "Expenditure");
    }// end removeExpenditureAccountHistoryItem

    private static void removeHistoryRowById(Accounts account, String id, String expectedType) {
        Accounts.readAccountHistory(account);
        if (accountHistory == null || accountHistory.length == 0 || id == null) return;

        int hit = -1;
        for (int r = 0; r < accountHistory.length; r++) {
            String[] row = accountHistory[r];
            if (row == null || row.length < 9) continue;
            boolean typeOk = expectedType == null || expectedType.equalsIgnoreCase(row[0]);
            if (typeOk && id.equals(row[8])) { hit = r; break; }
        }// end for
        if (hit == -1) return;

        // rebuild without that row
        String[][] newHist = new String[accountHistory.length - 1][9];
        for (int r = 0, w = 0; r < accountHistory.length; r++) {
            if (r == hit) continue;
            newHist[w] = new String[9];
            System.arraycopy(accountHistory[r], 0, newHist[w], 0, Math.min(9, accountHistory[r].length));
            w++;
        }// end for

        // recalculate running balances
        recomputeBalancesInPlace(newHist);

        // set accountHistory to the updated list
        accountHistory = (newHist.length == 0) ? null : newHist;
        updateAccountHistoryFile(account, accountHistory);
    }// end removeHistoryrowByID

    private static void recomputeBalancesInPlace(String[][] accountHistory) {
        float running = 0;
        for (int i = 0; i < accountHistory.length; i++) {
            String[] row = accountHistory[i];
            if (row == null || row.length < 8) continue;

            String type = row[0] == null ? "" : row[0];
            String amtS  = row[2] == null ? "" : row[2];
            String clean = amtS.startsWith("+") ? amtS.substring(1) : amtS;

            float delta = 0f;
            try {
                float v = Float.parseFloat(clean);
                delta = "Expenditure".equalsIgnoreCase(type) ? -Math.abs(v) : Math.abs(v);
            } catch (NumberFormatException ex) {
                // if number format Exception ignore it
            }// end try catch

            running = Math.round((running + delta) * 100f) / 100f;
            row[7] = Float.toString(running);
        }// end for
    }// end recomputeBalancesInplace method






    public static float getTotalAccountsValue(String toCurrency){
        float sum = 0;
        if (Transfer.fetchRates() == true) {
            for (Accounts a : userAccount) {
                String accountCurrency = a.getAccountCurrency();
                readAccountHistory(a);
                int length = accountHistory.length;
                float value = Float.parseFloat(accountHistory[length - 1][7]);
                value = (float) Transfer.convert(value, accountCurrency, toCurrency);
                sum += value;
            }// end for
        }else{
            JOptionPane.showMessageDialog(null, "Cannot get exchange rates (check Internet connection)", "API connection Failed", JOptionPane.ERROR_MESSAGE);
        }// end if else
        return (float) (Math.round(sum * 100.0) / 100.0);
    }// end getTotalAccountsValue



    

}// end Accounts class
