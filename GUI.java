import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.*;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.NumberFormatter;
import java.text.NumberFormat;



public class GUI extends JFrame{
    private final JPanel cardPanel;
    private final JPanel mainCards;

     public static JLabel dashboardWelcomeLabel;


    // login
    private final JTextField usernameField;
    private final JPasswordField passwordField;
    private final JCheckBox rememberMeCheckBox;
    private final JCheckBox showPasswordCheckBox;
    private final JButton loginButton;

    //signup
    private final JTextField firstNameField;
    private final JTextField lastNameField;
    private final JTextField signUpUsernameField;
    private final JPasswordField signUpPasswordField;
    private final JCheckBox signUpRememberMeCheckBox;
    private final JCheckBox signUpShowPasswordCheckBox;
    private final JButton signupButton;

    //IncomePanel
    private JPanel incomePanel;
    private JPanel incomeListPanel;
    private JScrollPane incomeScrollPane;

    //AccountPanel
    private JPanel accountsPanel;
    private JPanel accountListPanel;
    private JScrollPane accountScrollPane;

    //SpendingPanel
    private JPanel spendingPanel;
    private JPanel spendingListPanel;
    private JScrollPane spendingScrollPane;

    // accountDetailPanel
    private JPanel openAccountPanel;

    //investmentPanel
    private JPanel investmentPanel;
    private JPanel investmentListPanel;
    private JScrollPane investmentScrollPane;






    public GUI(){
        setTitle("Financial Manager");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // sets the frame size to the max for the screen of the user
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // makes close button work
        setLocationRelativeTo(null);

        mainCards = new JPanel(new CardLayout());

        // login panel
        JPanel loginPanel = new JPanel(null); // creates a new login panel
        loginPanel.setBackground(Color.white); // sets the background colour to white

        // Title
        JLabel titleLabel = new JLabel("Log In"); // name of label
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36)); // font
        titleLabel.setBounds(600, 30, 200, 50); // sets the position of the label on the screen
        loginPanel.add(titleLabel); // adds the title to the login panel

        // Username
        JLabel usernameLabel = new JLabel("Username or Email Address");
        usernameLabel.setBounds(450, 100, 400, 25);
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        loginPanel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(450, 130, 400, 40);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 16));
        loginPanel.add(usernameField);


        // Password
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(450, 190, 400, 25);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        loginPanel.add(passwordLabel);

            passwordField = new JPasswordField();
            passwordField.setBounds(450, 220, 400, 40);
            passwordField.setFont(new Font("Arial", Font.PLAIN, 16));
            loginPanel.add(passwordField);

        // Show Password
        showPasswordCheckBox = new JCheckBox("Show Password");
        showPasswordCheckBox.setFocusPainted(false);
        showPasswordCheckBox.setBounds(710, 265, 140, 20);
        showPasswordCheckBox.setFont(new Font("Arial", Font.PLAIN, 14));
        showPasswordCheckBox.setBackground(new Color(255, 255, 255, 255));
        showPasswordCheckBox.addActionListener(e -> {
            passwordField.setEchoChar(showPasswordCheckBox.isSelected() ? (char) 0 : '•');
        });
        loginPanel.add(showPasswordCheckBox);

        // Remember Me
        rememberMeCheckBox = new JCheckBox("Remember Me");
        rememberMeCheckBox.setFocusPainted(false);
        rememberMeCheckBox.setBounds(450, 265, 150, 20);
        rememberMeCheckBox.setFont(new Font("Arial", Font.PLAIN, 14));
        rememberMeCheckBox.setBackground(new Color(255, 255, 255, 255));
        rememberMeCheckBox.setOpaque(true);
        loginPanel.add(rememberMeCheckBox);

        // Login button
        loginButton = new JButton("Log In");
        loginButton.setBounds(450, 300, 400, 45);
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBackground(new Color(30, 144, 255));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        loginPanel.add(loginButton);


        // go to Sign up button
        JButton goToSignUpButton = new JButton("Sign up");
        goToSignUpButton.setBounds(573, 360, 160, 25);
        goToSignUpButton.setBackground(new Color(255, 255, 255, 255));
        goToSignUpButton.setBorderPainted(false);
        goToSignUpButton.setContentAreaFilled(false);
        goToSignUpButton.setFocusPainted(false);
        goToSignUpButton.setForeground(Color.BLUE);
        goToSignUpButton.setFont(new Font("Arial", Font.PLAIN, 14));
        goToSignUpButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginPanel.add(goToSignUpButton);














        // signup Panel


        JPanel signupPanel = new JPanel(null);
        signupPanel.setBackground(Color.white);

        // Signup Title
        JLabel signUpTitleLabel = new JLabel("Sign Up");
        signUpTitleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        signUpTitleLabel.setBounds(580, 30, 200, 50);
        signupPanel.add(signUpTitleLabel);

        // Signup first Name
        JLabel firstNameLabel = new JLabel("First Name:");
        firstNameLabel.setBounds(450, 100, 200, 25);
        firstNameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        signupPanel.add(firstNameLabel);

        firstNameField = new JTextField();
        firstNameField.setBounds(450, 130, 200, 40);
        firstNameField.setFont(new Font("Arial", Font.PLAIN, 16));
        signupPanel.add(firstNameField);

        // Signup last Name
        JLabel lastNameLabel = new JLabel("Last Name:");
        lastNameLabel.setBounds(650, 100, 200, 25);
        lastNameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        signupPanel.add(lastNameLabel);

        lastNameField = new JTextField();
        lastNameField.setBounds(650, 130, 200, 40);
        lastNameField.setFont(new Font("Arial", Font.PLAIN, 16));
        signupPanel.add(lastNameField);

        // Signup Username
        JLabel signUpUsernameLabel = new JLabel("Username or Email Address:");
        signUpUsernameLabel.setBounds(450, 190, 400, 25);
        signUpUsernameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        signupPanel.add(signUpUsernameLabel);

        signUpUsernameField = new JTextField();
        signUpUsernameField.setBounds(450, 220, 400, 40);
        signUpUsernameField.setFont(new Font("Arial", Font.PLAIN, 16));
        signupPanel.add(signUpUsernameField);

        // SignUp Password
        JLabel signUpPasswordLabel = new JLabel("Password:");
        signUpPasswordLabel.setBounds(450, 280, 400, 25);
        signUpPasswordLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        signupPanel.add(signUpPasswordLabel);

        signUpPasswordField = new JPasswordField();
        signUpPasswordField.setBounds(450, 310, 400, 40);
        signUpPasswordField.setFont(new Font("Arial", Font.PLAIN, 16));
        signupPanel.add(signUpPasswordField);

        // Show Password
        signUpShowPasswordCheckBox = new JCheckBox("Show Password");
        signUpShowPasswordCheckBox.setFocusPainted(false);
        signUpShowPasswordCheckBox.setBounds(710, 355, 140, 20);
        signUpShowPasswordCheckBox.setFont(new Font("Arial", Font.PLAIN, 14));
        signUpShowPasswordCheckBox.setBackground(new Color(255, 255, 255, 255));
        signUpShowPasswordCheckBox.addActionListener(e -> {
            signUpPasswordField.setEchoChar(signUpShowPasswordCheckBox.isSelected() ? (char) 0 : '•');
        });
        signupPanel.add(signUpShowPasswordCheckBox);

        // Remember Me
        signUpRememberMeCheckBox = new JCheckBox("Remember Me");
        signUpRememberMeCheckBox.setFocusPainted(false);
        signUpRememberMeCheckBox.setBounds(450, 355, 150, 20);
        signUpRememberMeCheckBox.setFont(new Font("Arial", Font.PLAIN, 14));
        signUpRememberMeCheckBox.setBackground(new Color(255, 255, 255, 255));
        signUpRememberMeCheckBox.setOpaque(true);
        signupPanel.add(signUpRememberMeCheckBox);


        // SignUp button
        signupButton = new JButton("Sign Up");
        signupButton.setBounds(450, 390, 400, 45);
        signupButton.setFont(new Font("Arial", Font.BOLD, 16));
        signupButton.setBackground(new Color(30, 144, 255));
        signupButton.setForeground(Color.WHITE);
        signupButton.setBorderPainted(false);
        signupButton.setFocusPainted(false);
        signupPanel.add(signupButton);

        // go to log in button
        JButton goToLogInButton = new JButton("Log In");
        goToLogInButton.setBounds(570, 450, 160, 25);
        goToLogInButton.setBackground(new Color(255, 255, 255, 255));
        goToLogInButton.setBorderPainted(false);
        goToLogInButton.setContentAreaFilled(false);
        goToLogInButton.setFocusPainted(false);
        goToLogInButton.setForeground(Color.BLUE);
        goToLogInButton.setFont(new Font("Arial", Font.PLAIN, 14));
        goToLogInButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signupPanel.add(goToLogInButton);













        // creates Dashboard panel
        JPanel DashboardPanel = new JPanel(new BorderLayout());


        // Create the sidebar


        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBackground(Color.GRAY);
        sidebarPanel.setPreferredSize(new Dimension(160, 0));

        // Create the buttons for the sidebar
        Dimension buttonSize = new Dimension(140, 40); // keeps all the buttons the same size


        JButton dashboardButton = new JButton("Dashboard");
        dashboardButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        dashboardButton.setMaximumSize(buttonSize);
        dashboardButton.setFocusPainted(false);
        dashboardButton.setBackground(new Color(70, 130, 180));
        dashboardButton.setForeground(Color.WHITE);
        dashboardButton.setFont(new Font("Arial", Font.BOLD, 16));
        dashboardButton.setMargin(new Insets(10, 20, 10, 20));


        JButton settingsButton = new JButton("Settings");
        settingsButton.setMaximumSize(buttonSize);
        settingsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        settingsButton.setFocusPainted(false);
        settingsButton.setBackground(new Color(70, 130, 180));
        settingsButton.setForeground(Color.WHITE);
        settingsButton.setFont(new Font("Arial", Font.BOLD, 16));
        settingsButton.setMargin(new Insets(10, 20, 10, 20));

        JButton investmentsButton = new JButton("Investments");
        investmentsButton.setMaximumSize(buttonSize);
        investmentsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        investmentsButton.setFocusPainted(false);
        investmentsButton.setBackground(new Color(70, 130, 180));
        investmentsButton.setForeground(Color.WHITE);
        investmentsButton.setFont(new Font("Arial", Font.BOLD, 16));
        investmentsButton.setMargin(new Insets(10, 20, 10, 20));

        JButton spendingButton = new JButton("Spending");
        spendingButton.setMaximumSize(buttonSize);
        spendingButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        spendingButton.setFocusPainted(false);
        spendingButton.setBackground(new Color(70, 130, 180));
        spendingButton.setForeground(Color.WHITE);
        spendingButton.setFont(new Font("Arial", Font.BOLD, 16));
        spendingButton.setMargin(new Insets(10, 20, 10, 20));

        JButton incomeButton = new JButton("Income");
        incomeButton.setMaximumSize(buttonSize);
        incomeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        incomeButton.setFocusPainted(false);
        incomeButton.setBackground(new Color(70, 130, 180));
        incomeButton.setForeground(Color.WHITE);
        incomeButton.setFont(new Font("Arial", Font.BOLD, 16));
        incomeButton.setMargin(new Insets(10, 20, 10, 20));

        JButton accountsButton = new JButton("Accounts");
        accountsButton.setMaximumSize(buttonSize);
        accountsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        accountsButton.setFocusPainted(false);
        accountsButton.setBackground(new Color(70, 130, 180));
        accountsButton.setForeground(Color.WHITE);
        accountsButton.setFont(new Font("Arial", Font.BOLD, 16));
        accountsButton.setMargin(new Insets(10, 20, 10, 20));

        JButton logoutButton = new JButton("Logout");
        logoutButton.setMaximumSize(buttonSize);
        logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutButton.setFocusPainted(false);
        logoutButton.setBackground(new Color(70, 130, 180));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 16));
        logoutButton.setMargin(new Insets(10, 20, 10, 20));


        // Add the buttons to the sidebar
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(dashboardButton);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(settingsButton);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(investmentsButton);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(spendingButton);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(incomeButton);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(accountsButton);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(logoutButton);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(Box.createVerticalGlue());


        cardPanel = new JPanel(new CardLayout()); // Main panel with CardLayout

        // Add the different menu options to the card panel

        cardPanel.add(dashboard(), "Dashboard");
        cardPanel.add(settings(), "Settings");
        cardPanel.add(investments(), "Investments");
        cardPanel.add(spending(), "Spending");
        cardPanel.add(income(), "Income");
        cardPanel.add(accounts(), "Accounts");


        DashboardPanel.add(sidebarPanel, BorderLayout.WEST);
        DashboardPanel.add(cardPanel, BorderLayout.CENTER);

        mainCards.add(loginPanel, "Login");
        mainCards.add(signupPanel, "Signup");
        mainCards.add(DashboardPanel, "Dashboard");

        add(mainCards);


        // Actions

        // main cards
        goToSignUpButton.addActionListener(e -> {
            showMainCard("Signup");
            setTitle("Financial Manager Signup");
        });

        // Switch to Login panel from Signup panel
        goToLogInButton.addActionListener(e -> {
            showMainCard("Login");
            setTitle("Financial Manager Login");
        });


        // On successful Login or Signup, go to Main Menu
        loginButton.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();



            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username and password cannot be empty.");
                return;
            }// end if password or username is empty


            if (User.checkLogin(username, password)) {
                System.out.println("login successful");
                dashboardWelcomeLabel.setText("Hello, " + User.currentUser.getFirstName());

                if(rememberMeCheckBox.isSelected()){
                    User.setUserLoggedIn(User.currentUser);
                }// end if
            } else {
                JOptionPane.showMessageDialog(this, "Username or password Incorrect");
                return;
            }// end if else

            // update Incomes for the logged in user
            Income.userIncome.clear();
            Income.ReadIncomes();
            populateIncomeList();

            // updates Accounts for the logged in user
            Accounts.userAccount.clear();
            Accounts.ReadAccounts();
            populateAccountsList();

            //update Spending for the logged in user
            Spending.userSpending.clear();
            Spending.ReadSpendings();
            populateSpendingList();

            // update Investments for the logged in user
            Stock.userStocks.clear();
            Stock.ReadStocks();

            Property.userProperty.clear();
            Property.ReadProperty();

            CustomInvestment.userCustomInvestments.clear();
            CustomInvestment.ReadCustomInvestments();

            populateInvestmentsList();

            showMainCard("Dashboard");
            setTitle("Financial Manager Dashboard");

            // clear all fields
            usernameField.setText("");
            passwordField.setText("");
            rememberMeCheckBox.setSelected(false);
            showPasswordCheckBox.setSelected(false);

            lastNameField.setText("");
            firstNameField.setText("");
            signUpUsernameField.setText("");
            signUpPasswordField.setText("");
            signUpRememberMeCheckBox.setSelected(false);
            signUpShowPasswordCheckBox.setSelected(false);

        });
        signupButton.addActionListener(e -> {

            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String username = signUpUsernameField.getText().trim();
            String password = new String(signUpPasswordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Must fill all required fields as they cannot be empty.");
                return;
            }// end if password or username or firstname or lastname is empty

            // checks all users to see if username is already taken
            if (User.findUserByUsername(username)== null) {
                System.out.println("signup successful");

            } else {
                JOptionPane.showMessageDialog(this, "This Username is already taken");
                return;
            }// end if else

            User newuser = new User(firstName,lastName,username,password, null, null, null, null, null, null);

            User.createUserFiles(username);
            User.usersList.add(newuser);
            User.writeNewUserToFile(newuser);
            User.currentUser = newuser;
            dashboardWelcomeLabel.setText("Hello, " + User.currentUser.getFirstName());

            showMainCard("Dashboard");
            setTitle("Financial Manager Dashboard");
            if(signUpRememberMeCheckBox.isSelected()){
                User.setUserLoggedIn(User.currentUser);
            }// end if

            // clears all fields
            lastNameField.setText("");
            firstNameField.setText("");
            signUpUsernameField.setText("");
            signUpPasswordField.setText("");
            signUpRememberMeCheckBox.setSelected(false);
            signUpShowPasswordCheckBox.setSelected(false);

            usernameField.setText("");
            passwordField.setText("");
            rememberMeCheckBox.setSelected(false);
            showPasswordCheckBox.setSelected(false);
        });

        // show cards (these are not main cards)
        dashboardButton.addActionListener(e -> showCard("Dashboard"));
        settingsButton.addActionListener(e -> showCard("Settings"));
        investmentsButton.addActionListener(e -> showCard("Investments"));
        spendingButton.addActionListener(e -> showCard("Spending"));
        incomeButton.addActionListener(e -> showCard("Income"));
        accountsButton.addActionListener(e -> showCard("Accounts"));

        // logout button to main card login
        logoutButton.addActionListener(e -> {
            User.clearUserLoggedIn();
            showMainCard("Login");
            setTitle("Financial Manager Login");
        });

        setVisible(true);

    }// end GUI constructor



    private JPanel dashboard(){
        JPanel dashboardPanel = new JPanel();
        dashboardPanel.setBackground(Color.white);
        dashboardPanel.add(new JLabel("Welcome to the Dashboard"));

        dashboardWelcomeLabel = new JLabel();
        dashboardPanel.add(dashboardWelcomeLabel);


        return dashboardPanel;

    }// end Dashboard method

    private JPanel settings(){
        JPanel settingsPanel = new JPanel(null);
        settingsPanel.setBackground(Color.white);

        JLabel titleLabel = new JLabel("Welcome to the settings menu");
        titleLabel.setBounds(100, 20, 250, 30);
        settingsPanel.add(titleLabel);



        JButton changeFirstNameButton = new JButton("Change First Name");
        changeFirstNameButton.setBounds(100,100,150,50);
        settingsPanel.add(changeFirstNameButton);

        JButton changeLastNameButton = new JButton("Change Last Name");
        changeLastNameButton.setBounds(300,100,150,50);
        settingsPanel.add(changeLastNameButton);

        JButton changePasswordButton = new JButton("Change Password");
        changePasswordButton.setBounds(500,100,150,50);
        settingsPanel.add(changePasswordButton);

        JButton deleteUserButton = new JButton("Delete User");
        deleteUserButton.setBounds(170,200,150,50);
        settingsPanel.add(deleteUserButton);



        ActionListener deleteUserAction = e -> {
            JTextField passwordField = new JTextField(10);

            JPanel deleteUserPanel = new JPanel();
            deleteUserPanel.setLayout(new BoxLayout(deleteUserPanel, BoxLayout.Y_AXIS));
            deleteUserPanel.add(createInputRow("Enter your password to confirm:", passwordField));

            boolean validInput = false;

            int JOptionPaneResult = 0;

            while (!validInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, deleteUserPanel, "Warning this will delete this user", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if

                String userPassword = User.currentUser.getPassword();
                if (!passwordField.getText().equals(userPassword)) {
                    JOptionPane.showMessageDialog(null, "Incorrect Password.", "Incorrect Password", JOptionPane.ERROR_MESSAGE);
                }else{
                    validInput = true;
                }// end if else

            }// end while

            if (JOptionPaneResult == JOptionPane.OK_OPTION) {
                int index = User.usersList.indexOf(User.currentUser);
                User.usersList.remove(index);
                User.updateUserFile();
                User.clearUserLoggedIn();
                showMainCard("Login");
                setTitle("Financial Manager Login");
                try {
                    User.deleteUser();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }

            }// end if
        };
        deleteUserButton.addActionListener(deleteUserAction);






        ActionListener changeFirstNameAction = e -> {
            JTextField newFirstNameField = new JTextField(10);
            JTextField passwordField = new JTextField(10);

            JPanel changeFirstNamePanel = new JPanel();
            changeFirstNamePanel.setLayout(new BoxLayout(changeFirstNamePanel, BoxLayout.Y_AXIS));
            changeFirstNamePanel.add(createInputRow("Enter your new First name:", newFirstNameField));
            changeFirstNamePanel.add(createInputRow("Enter your password to confirm:", passwordField));

            boolean validInput = false;

            int JOptionPaneResult = 0;

            while (!validInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, changeFirstNamePanel, "This will chge the first Name of the current User", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if

                String userPassword = User.currentUser.getPassword();
                if (!passwordField.getText().equals(userPassword)) {
                    JOptionPane.showMessageDialog(null, "Incorrect Password.", "Incorrect Password", JOptionPane.ERROR_MESSAGE);
                }else if(newFirstNameField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The Name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validInput = true;
                }// end if else

            }// end while

            if (JOptionPaneResult == JOptionPane.OK_OPTION) {
                User currentUser = User.currentUser;
                currentUser.setFirstName(newFirstNameField.getText());
                User.updateUserFile();

            }// end if
        };
        changeFirstNameButton.addActionListener(changeFirstNameAction);



        ActionListener changeLastNameAction = e -> {
            JTextField newLastNameField = new JTextField(10);
            JTextField passwordField = new JTextField(10);

            JPanel changeLastNamePanel = new JPanel();
            changeLastNamePanel.setLayout(new BoxLayout(changeLastNamePanel, BoxLayout.Y_AXIS));
            changeLastNamePanel.add(createInputRow("Enter your new Last name:", newLastNameField));
            changeLastNamePanel.add(createInputRow("Enter your password to confirm:", passwordField));

            boolean validInput = false;

            int JOptionPaneResult = 0;

            while (!validInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, changeLastNamePanel, "This will chnage the first Name of the current User", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if

                String userPassword = User.currentUser.getPassword();
                if (!passwordField.getText().equals(userPassword)) {
                    JOptionPane.showMessageDialog(null, "Incorrect Password.", "Incorrect Password", JOptionPane.ERROR_MESSAGE);
                }else if(newLastNameField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The Last Name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validInput = true;
                }// end if else

            }// end while

            if (JOptionPaneResult == JOptionPane.OK_OPTION) {
                User currentUser = User.currentUser;
                currentUser.setLastName(newLastNameField.getText());
                User.updateUserFile();

            }// end if
        };
        changeLastNameButton.addActionListener(changeLastNameAction);




        ActionListener changePasswordAction = e -> {
            JTextField newPasswordField = new JTextField(10);
            JTextField passwordField = new JTextField(10);

            JPanel changePasswordPanel = new JPanel();
            changePasswordPanel.setLayout(new BoxLayout(changePasswordPanel, BoxLayout.Y_AXIS));
            changePasswordPanel.add(createInputRow("Enter your new password:", newPasswordField));
            changePasswordPanel.add(createInputRow("Enter your old password to confirm:", passwordField));

            boolean validInput = false;

            int JOptionPaneResult = 0;

            while (!validInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, changePasswordPanel, "This will chnage the first Name of the current User", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if

                String userPassword = User.currentUser.getPassword();
                if (!passwordField.getText().equals(userPassword)) {
                    JOptionPane.showMessageDialog(null, "Incorrect Password.", "Incorrect Password", JOptionPane.ERROR_MESSAGE);
                }else if(newPasswordField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The password cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validInput = true;
                }// end if else

            }// end while

            if (JOptionPaneResult == JOptionPane.OK_OPTION) {
                User currentUser = User.currentUser;
                currentUser.setPassword(newPasswordField.getText());
                User.updateUserFile();

            }// end if
        };
        changePasswordButton.addActionListener(changePasswordAction);



        return settingsPanel;

    }// end settings method

    private JPanel investments(){
        investmentPanel = new JPanel();
        investmentPanel.setLayout(null);
        investmentPanel.setBackground(Color.white);

        JLabel titleLabel = new JLabel("Welcome to the investments menu");
        titleLabel.setBounds(100, 20, 250, 30);
        investmentPanel.add(titleLabel);

        JButton propertyButton = new JButton("<html>Add new Property<br>Investment</html>");
        propertyButton.setBounds(100,70,100,50);
        investmentPanel.add(propertyButton);

        JButton stockButton = new JButton("<html>Add new Stock<br>Investment</html>");
        stockButton.setBounds(250,70,100,50);
        investmentPanel.add(stockButton);

        JButton customInvestmentButton = new JButton("<html>Add new Custom<br>Investment</html>");
        customInvestmentButton.setBounds(400,70,100,50);
        investmentPanel.add(customInvestmentButton);

        investmentListPanel = new JPanel();
        investmentListPanel.setLayout(new BoxLayout(investmentListPanel, BoxLayout.Y_AXIS));
        investmentListPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        investmentScrollPane = new JScrollPane(investmentListPanel);
        investmentScrollPane.setBounds(100,150,1250,600); // list size
        investmentScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        investmentScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        investmentPanel.add(investmentScrollPane);

        //stock
        ActionListener newStockAction = e -> {

            JTextField nameField = new JTextField(10);

            JTextField stockSymbolField = new JTextField(10);


            // doesn't allow none float values :
            NumberFormat format = NumberFormat.getNumberInstance();
            format.setGroupingUsed(false);
            NumberFormatter formatter = new NumberFormatter(format);
            formatter.setValueClass(Double.class);
            formatter.setAllowsInvalid(true);   // Allow temporary invalid input
            formatter.setCommitsOnValidEdit(true);
            formatter.setMinimum(0.0);    // doesn't allow negative numbers
            formatter.setMaximum(Double.MAX_VALUE);

            JFormattedTextField currentValueField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField purchasePriceField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField sellPriceField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField taxField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField numberOfSharesField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField marketCapField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);



            // Day ComboBox
            JComboBox<Integer> dayCombo = new JComboBox<>();
            for (int i = 1; i <= 31; i++) {
                dayCombo.addItem(i);
            }// end for

            // Month ComboBox
            JComboBox<Integer> monthCombo = new JComboBox<>();
            for (int i = 1; i <= 12; i++) {
                monthCombo.addItem(i);
            }// end for

            // Year ComboBox
            JComboBox<Integer> yearCombo = new JComboBox<>();
            for (int year = 2000; year <= 2030; year++) {
                yearCombo.addItem(year);
            }// end for

            LinkedList<String> CurrencyOptionList = new LinkedList<>();
            CurrencyOptionList.add("EUR");
            CurrencyOptionList.add("USD");
            CurrencyOptionList.add("GBP");
            CurrencyOptionList.add("CAD");
            String[] options = CurrencyOptionList.toArray(new String[0]);
            JComboBox<String> CurrencyComboBox = new JComboBox<>(options);

            LinkedList<String> positionOptionList = new LinkedList<>();
            positionOptionList.add("Open");
            positionOptionList.add("Closed");
            String[] options2 = positionOptionList.toArray(new String[0]);
            JComboBox<String> positionComboBox = new JComboBox<>(options2);



            JPanel newStockPanel = new JPanel();
            newStockPanel.setLayout(new BoxLayout(newStockPanel, BoxLayout.Y_AXIS));
            newStockPanel.add(createInputRow("Enter Stock Name:", nameField));
            newStockPanel.add(createInputRow("Enter Stock Symbol:", stockSymbolField));
            newStockPanel.add(createInputRow("Select a Currency:", CurrencyComboBox));
            newStockPanel.add(createInputRow("What is the position of the Investment", positionComboBox));

            newStockPanel.add(createInputRow("Day of Purchase:", dayCombo));
            newStockPanel.add(createInputRow("Month of Purchase:", monthCombo));
            newStockPanel.add(createInputRow("Year of Purchase:", yearCombo));

            newStockPanel.add(createInputRow("Enter Current Value:", currentValueField));
            newStockPanel.add(createInputRow("Enter the price you purchased the stock at:", purchasePriceField));
            newStockPanel.add(createInputRow("Enter the price you sold the stock at:", sellPriceField));
            newStockPanel.add(createInputRow("Enter any tax costs:", taxField));
            newStockPanel.add(createInputRow("Enter the number of shares owned:", numberOfSharesField));
            newStockPanel.add(createInputRow("Enter the share market cap:", marketCapField));


            boolean validNewStockInput = false;

            int JOptionPaneResult = 0;

            while (!validNewStockInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, newStockPanel, "New Stock Investment", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if

                if (nameField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "The stock name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else if(stockSymbolField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The stock symbol cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validNewStockInput = true;
                }// end if else

                try {
                    float currentValue = Float.parseFloat(currentValueField.getText());
                    float purchasePrice = Float.parseFloat(purchasePriceField.getText());
                    float sellPrice = Float.parseFloat(sellPriceField.getText());
                    float tax = Float.parseFloat(taxField.getText());
                    float numberOfShares = Float.parseFloat(numberOfSharesField.getText());
                    double marketCap = Double.parseDouble(marketCapField.getText());
                } catch (NumberFormatException ex) {
                    validNewStockInput = false;
                    JOptionPane.showMessageDialog(null, "Make sure all fields are filled with correct formats", "Input Error", JOptionPane.ERROR_MESSAGE);
                }// end try catch

            }// end while

            if (JOptionPaneResult == JOptionPane.OK_OPTION) {
                String stockName = nameField.getText();
                String stockSymbol = stockSymbolField.getText();
                String selectedCurrency = CurrencyComboBox.getSelectedItem().toString();
                String selectedInvestmentPosition = positionComboBox.getSelectedItem().toString();

                int selectedDay = (int) dayCombo.getSelectedItem();
                int selectedMonth = (int) monthCombo.getSelectedItem();
                int selectedYear = (int) yearCombo.getSelectedItem();

                float currentValue = Float.parseFloat(currentValueField.getText());
                float purchasePrice = Float.parseFloat(purchasePriceField.getText());
                float sellPrice = Float.parseFloat(sellPriceField.getText());
                float tax = Float.parseFloat(taxField.getText());
                float numberOfShares = Float.parseFloat(numberOfSharesField.getText());
                double marketCap = Double.parseDouble(marketCapField.getText());

                int generatedInvestmentID = Stock.generateStockID();
                String investmentType = "Stock";

                Stock newStock = new Stock(stockName, generatedInvestmentID, selectedCurrency, selectedInvestmentPosition,
                        investmentType, selectedDay, selectedMonth, selectedYear, currentValue, purchasePrice, sellPrice,
                        tax, marketCap, stockSymbol, numberOfShares);

                Stock.userStocks.add(newStock);
                Stock.writeNewStockToFile(newStock);
                populateInvestmentsList();


            }// end if

        };
        stockButton.addActionListener(newStockAction);

        // property
        ActionListener newPropertyAction = e -> {

            JTextField nameField = new JTextField(10);

            // doesn't allow none float values :
            NumberFormat format = NumberFormat.getNumberInstance();
            format.setGroupingUsed(false);
            NumberFormatter formatter = new NumberFormatter(format);
            formatter.setValueClass(Double.class);
            formatter.setAllowsInvalid(true);   // Allow temporary invalid input
            formatter.setCommitsOnValidEdit(true);
            formatter.setMinimum(0.0);    // doesn't allow negative numbers
            formatter.setMaximum(Double.MAX_VALUE);

            JFormattedTextField currentValueField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField purchasePriceField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField sellPriceField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField taxField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JTextField propertyCountryField = new JTextField(10);
            JTextField propertyTownField = new JTextField(10);
            JTextField propertyStreetField = new JTextField(10);
            JTextField propertyNumberField = new JTextField(10);

            JFormattedTextField rentalIncomeField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            // Day ComboBox
            JComboBox<Integer> dayCombo = new JComboBox<>();
            for (int i = 1; i <= 31; i++) {
                dayCombo.addItem(i);
            }// end for

            // Month ComboBox
            JComboBox<Integer> monthCombo = new JComboBox<>();
            for (int i = 1; i <= 12; i++) {
                monthCombo.addItem(i);
            }// end for

            // Year ComboBox
            JComboBox<Integer> yearCombo = new JComboBox<>();
            for (int year = 2000; year <= 2030; year++) {
                yearCombo.addItem(year);
            }// end for

            LinkedList<String> CurrencyOptionList = new LinkedList<>();
            CurrencyOptionList.add("EUR");
            CurrencyOptionList.add("USD");
            CurrencyOptionList.add("GBP");
            CurrencyOptionList.add("CAD");
            String[] options = CurrencyOptionList.toArray(new String[0]);
            JComboBox<String> CurrencyComboBox = new JComboBox<>(options);

            LinkedList<String> positionOptionList = new LinkedList<>();
            positionOptionList.add("Open");
            positionOptionList.add("Closed");
            String[] options2 = positionOptionList.toArray(new String[0]);
            JComboBox<String> positionComboBox = new JComboBox<>(options2);



            JPanel newPropertyPanel = new JPanel();
            newPropertyPanel.setLayout(new BoxLayout(newPropertyPanel, BoxLayout.Y_AXIS));
            newPropertyPanel.add(createInputRow("Enter Property Name:", nameField));
            newPropertyPanel.add(createInputRow("Enter Current Value:", currentValueField));
            newPropertyPanel.add(createInputRow("Select the Currency of the value:", CurrencyComboBox));
            newPropertyPanel.add(createInputRow("What is the position of the Property", positionComboBox));

            newPropertyPanel.add(createInputRow("Day of Purchase:", dayCombo));
            newPropertyPanel.add(createInputRow("Month of Purchase:", monthCombo));
            newPropertyPanel.add(createInputRow("Year of Purchase:", yearCombo));


            newPropertyPanel.add(createInputRow("Enter the price you purchased the property at:", purchasePriceField));
            newPropertyPanel.add(createInputRow("Enter the price you sold the property at:", sellPriceField));
            newPropertyPanel.add(createInputRow("Enter any tax costs:", taxField));

            newPropertyPanel.add(createInputRow("Enter the Country of where the property is located:", propertyCountryField));
            newPropertyPanel.add(createInputRow("Enter the Town of where the property is located", propertyTownField));
            newPropertyPanel.add(createInputRow("Enter the Street of where the property is located:", propertyStreetField));
            newPropertyPanel.add(createInputRow("Enter the property number:", propertyNumberField));

            newPropertyPanel.add(createInputRow("Enter the value of any rental income:", rentalIncomeField));



            boolean validNewPropertyInput = false;

            int JOptionPaneResult = 0;

            while (!validNewPropertyInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, newPropertyPanel, "New Property Investment", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if

                if (nameField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "The Property name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);

                }else if(propertyCountryField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The Property Country cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else if(propertyTownField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The Property Town cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else if(propertyStreetField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The Property Street cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else if(propertyNumberField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The Property Number cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validNewPropertyInput = true;
                }// end if else

                try {
                    float currentValue = Float.parseFloat(currentValueField.getText());
                    float purchasePrice = Float.parseFloat(purchasePriceField.getText());
                    float sellPrice = Float.parseFloat(sellPriceField.getText());
                    float tax = Float.parseFloat(taxField.getText());
                    float rentalIncome = Float.parseFloat(rentalIncomeField.getText());
                } catch (NumberFormatException ex) {
                    validNewPropertyInput = false;
                    JOptionPane.showMessageDialog(null, "Make sure all fields are filled with correct formats", "Input Error", JOptionPane.ERROR_MESSAGE);
                }// end try catch

            }// end while


            if (JOptionPaneResult == JOptionPane.OK_OPTION) {
                String propertyName = nameField.getText();
                String selectedCurrency = CurrencyComboBox.getSelectedItem().toString();
                String selectedInvestmentPosition = positionComboBox.getSelectedItem().toString();

                int selectedDay = (int) dayCombo.getSelectedItem();
                int selectedMonth = (int) monthCombo.getSelectedItem();
                int selectedYear = (int) yearCombo.getSelectedItem();

                float currentValue = Float.parseFloat(currentValueField.getText());
                float purchasePrice = Float.parseFloat(purchasePriceField.getText());
                float sellPrice = Float.parseFloat(sellPriceField.getText());
                float tax = Float.parseFloat(taxField.getText());

                String propertyCountry = propertyCountryField.getText();
                String propertyTown = propertyTownField.getText();
                String propertyStreet = propertyStreetField.getText();
                String propertyNumber = propertyNumberField.getText();

                float rentalIncome = Float.parseFloat(rentalIncomeField.getText());


                int generatedInvestmentID = Property.generatePropertyID();
                String investmentType = "Property";

                Property newProperty = new Property(propertyName, generatedInvestmentID, selectedCurrency, selectedInvestmentPosition,
                        investmentType, selectedDay, selectedMonth, selectedYear, currentValue, purchasePrice, sellPrice,
                        tax, propertyCountry, propertyTown, propertyStreet, propertyNumber, rentalIncome);

                Property.userProperty.add(newProperty);
                Property.writeNewPropertyToFile(newProperty);
                populateInvestmentsList();
            }// end if

        };
        propertyButton.addActionListener(newPropertyAction);

        // customInvestment
        ActionListener newCustomInvestmentAction = e -> {
            JTextField nameField = new JTextField(10);

            // doesn't allow none float values :
            NumberFormat format = NumberFormat.getNumberInstance();
            format.setGroupingUsed(false);
            NumberFormatter formatter = new NumberFormatter(format);
            formatter.setValueClass(Double.class);
            formatter.setAllowsInvalid(true);   // Allow temporary invalid input
            formatter.setCommitsOnValidEdit(true);
            formatter.setMinimum(0.0);    // doesn't allow negative numbers
            formatter.setMaximum(Double.MAX_VALUE);

            JFormattedTextField currentValueField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField purchasePriceField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField sellPriceField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JFormattedTextField taxField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);

            JTextField descriptionField = new JTextField(10);

            JFormattedTextField extraCostsField = new JFormattedTextField(formatter);
            currentValueField.setColumns(10);


            // Day ComboBox
            JComboBox<Integer> dayCombo = new JComboBox<>();
            for (int i = 1; i <= 31; i++) {
                dayCombo.addItem(i);
            }// end for

            // Month ComboBox
            JComboBox<Integer> monthCombo = new JComboBox<>();
            for (int i = 1; i <= 12; i++) {
                monthCombo.addItem(i);
            }// end for

            // Year ComboBox
            JComboBox<Integer> yearCombo = new JComboBox<>();
            for (int year = 2000; year <= 2030; year++) {
                yearCombo.addItem(year);
            }// end for

            LinkedList<String> CurrencyOptionList = new LinkedList<>();
            CurrencyOptionList.add("EUR");
            CurrencyOptionList.add("USD");
            CurrencyOptionList.add("GBP");
            CurrencyOptionList.add("CAD");
            String[] options = CurrencyOptionList.toArray(new String[0]);
            JComboBox<String> CurrencyComboBox = new JComboBox<>(options);

            LinkedList<String> positionOptionList = new LinkedList<>();
            positionOptionList.add("Open");
            positionOptionList.add("Closed");
            String[] options2 = positionOptionList.toArray(new String[0]);
            JComboBox<String> positionComboBox = new JComboBox<>(options2);



            JPanel newCustomInvestmentPanel = new JPanel();
            newCustomInvestmentPanel.setLayout(new BoxLayout(newCustomInvestmentPanel, BoxLayout.Y_AXIS));
            newCustomInvestmentPanel.add(createInputRow("Enter Custom Investment Name:", nameField));
            newCustomInvestmentPanel.add(createInputRow("Enter Current Value:", currentValueField));
            newCustomInvestmentPanel.add(createInputRow("Select the Currency of the value:", CurrencyComboBox));
            newCustomInvestmentPanel.add(createInputRow("What is the position of the Custom Investment", positionComboBox));

            newCustomInvestmentPanel.add(createInputRow("Day of Purchase:", dayCombo));
            newCustomInvestmentPanel.add(createInputRow("Month of Purchase:", monthCombo));
            newCustomInvestmentPanel.add(createInputRow("Year of Purchase:", yearCombo));


            newCustomInvestmentPanel.add(createInputRow("Enter the price you purchased the Custom Investment at:", purchasePriceField));
            newCustomInvestmentPanel.add(createInputRow("Enter the price you sold the Custom Investment at:", sellPriceField));
            newCustomInvestmentPanel.add(createInputRow("Enter any tax costs:", taxField));

            newCustomInvestmentPanel.add(createInputRow("Enter the description of the custom Investment", descriptionField));
            newCustomInvestmentPanel.add(createInputRow("Enter any extra costs annually for this custom Investment", extraCostsField));




            boolean validNewCustomInvestmentInput = false;

            int JOptionPaneResult = 0;

            while (!validNewCustomInvestmentInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, newCustomInvestmentPanel, "New custom Investment", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if

                if (nameField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "The custom Investment name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);

                }else if(currentValueField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The value cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else if(descriptionField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "The description cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validNewCustomInvestmentInput = true;
                }// end if else

                try {
                    float currentValue = Float.parseFloat(currentValueField.getText());
                    float purchasePrice = Float.parseFloat(purchasePriceField.getText());
                    float sellPrice = Float.parseFloat(sellPriceField.getText());
                    float tax = Float.parseFloat(taxField.getText());
                } catch (NumberFormatException ex) {
                    validNewCustomInvestmentInput = false;
                    JOptionPane.showMessageDialog(null, "Make sure all fields are filled with correct formats", "Input Error", JOptionPane.ERROR_MESSAGE);
                }// end try catch

            }// end while

            if (JOptionPaneResult == JOptionPane.OK_OPTION) {
                String customInvestmentName = nameField.getText();
                String selectedCurrency = CurrencyComboBox.getSelectedItem().toString();
                String selectedInvestmentPosition = positionComboBox.getSelectedItem().toString();

                int selectedDay = (int) dayCombo.getSelectedItem();
                int selectedMonth = (int) monthCombo.getSelectedItem();
                int selectedYear = (int) yearCombo.getSelectedItem();

                float currentValue = Float.parseFloat(currentValueField.getText());
                float purchasePrice = Float.parseFloat(purchasePriceField.getText());
                float sellPrice = Float.parseFloat(sellPriceField.getText());
                float tax = Float.parseFloat(taxField.getText());

                String description = descriptionField.getText();


                double extraCosts = Double.parseDouble(extraCostsField.getText());


                int generatedInvestmentID = CustomInvestment.generateCustomInvestmentID();
                String investmentType = "Custom Investment";

                CustomInvestment newCustomInvestment = new CustomInvestment(customInvestmentName, generatedInvestmentID, selectedCurrency, selectedInvestmentPosition,
                        investmentType, selectedDay, selectedMonth, selectedYear, currentValue, purchasePrice, sellPrice,
                        tax, extraCosts, description);

                CustomInvestment.userCustomInvestments.add(newCustomInvestment);
                CustomInvestment.writeNewCustomInvestmentToFile(newCustomInvestment);
                populateInvestmentsList();
            }// end if
        };
        customInvestmentButton.addActionListener(newCustomInvestmentAction);

        return investmentPanel;

    }// end Investments method







    private JPanel spending(){
        spendingPanel = new JPanel();
        spendingPanel.setLayout(null);
        spendingPanel.setBackground(Color.white);

        // Title label
        JLabel titleLabel = new JLabel("Welcome to the spending menu");
        titleLabel.setBounds(100, 20, 250, 30);
        spendingPanel.add(titleLabel);

        // Add new expenditure button outside of list
        JButton addNewButton1 = new JButton("Add new Expenditure");
        addNewButton1.setBounds(100, 60, 200, 30);
        spendingPanel.add(addNewButton1);


        spendingListPanel = new JPanel();
        spendingListPanel.setLayout(new BoxLayout(spendingListPanel, BoxLayout.Y_AXIS));
        spendingListPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        spendingScrollPane = new JScrollPane(spendingListPanel);
        spendingScrollPane.setBounds(100,100,800,500); // list size
        spendingScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        spendingScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        spendingPanel.add(spendingScrollPane);



        // ActionListener for adding a new expenditure
        ActionListener addNewSpendingAction = e -> {

            JTextField nameField = new JTextField(10);

            // doesn't allow none float values :
            NumberFormat format = NumberFormat.getNumberInstance();
            format.setGroupingUsed(false);
            NumberFormatter formatter = new NumberFormatter(format);
            formatter.setValueClass(Double.class);
            formatter.setAllowsInvalid(true);   // Allow temporary invalid input
            formatter.setCommitsOnValidEdit(true);
            formatter.setMinimum(0.0);    // doesn't allow negative numbers
            formatter.setMaximum(Double.MAX_VALUE);

            JFormattedTextField valueField = new JFormattedTextField(formatter);
            valueField.setColumns(10);


            JComboBox<Accounts> spendingAccountComboBox = new JComboBox<>(
                    Accounts.userAccount.toArray(new Accounts[0])
            );


            // Day ComboBox
            JComboBox<Integer> dayCombo = new JComboBox<>();
            for (int i = 1; i <= 31; i++) {
                dayCombo.addItem(i);
            }// end for

            // Month ComboBox
            JComboBox<Integer> monthCombo = new JComboBox<>();
            for (int i = 1; i <= 12; i++) {
                monthCombo.addItem(i);
            }// end for

            // Year ComboBox
            JComboBox<Integer> yearCombo = new JComboBox<>();
            for (int year = 2000; year <= 2030; year++) {
                yearCombo.addItem(year);
            }// end for


            JPanel addSpendingPanel = new JPanel();
            addSpendingPanel.setLayout(new BoxLayout(addSpendingPanel, BoxLayout.Y_AXIS));
            addSpendingPanel.add(createInputRow("Name of Expenditure:", nameField));
            addSpendingPanel.add(createInputRow("Select an Account for the Expenditure:",spendingAccountComboBox));

            addSpendingPanel.add(Box.createVerticalStrut(10));
            addSpendingPanel.add(new JLabel("What time did you Spend this?"));
            addSpendingPanel.add(Box.createVerticalStrut(10));

            addSpendingPanel.add(createInputRow("Select a Day:", dayCombo));
            addSpendingPanel.add(createInputRow("Select a Month:", monthCombo));
            addSpendingPanel.add(createInputRow("Select a Year:", yearCombo));

            addSpendingPanel.add(Box.createVerticalStrut(10));
            addSpendingPanel.add(new JLabel("The value will be the currency of the selected Account"));
            addSpendingPanel.add(Box.createVerticalStrut(10));
            addSpendingPanel.add(createInputRow("Enter the value of the expenditure :", valueField));

            boolean validAccountInput = false;

            int JOptionPaneResult = 0;

            while (!validAccountInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, addSpendingPanel, "New Expenditure", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if

                if (nameField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Expenditure name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);

                }else if(spendingAccountComboBox.getSelectedItem() == null){
                    JOptionPane.showMessageDialog(null, "An Account for the Expenditure must be selected", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validAccountInput = true;
                }// end if else

                try {
                    float spendingAmount = Float.parseFloat(valueField.getText());
                }catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(null, "Expenditure Value must be a number", "Input Error", JOptionPane.ERROR_MESSAGE);
                    validAccountInput = false;
                }// end try catch

            }// end while

            if (JOptionPaneResult == JOptionPane.OK_OPTION) {
                String spendingName = nameField.getText();
                String selectedSpendingAccount = spendingAccountComboBox.getSelectedItem().toString();
                float spendingAmount = Float.parseFloat(valueField.getText());

                /*
                System.out.println("name: " + nameField.getText());
                System.out.println("account selected: " + spendingAccountComboBox.getSelectedItem());
                System.out.println("value: " + valueField.getText());
                */


                int selectedDay = (int) dayCombo.getSelectedItem();
                int selectedMonth = (int) monthCombo.getSelectedItem();
                int selectedYear = (int) yearCombo.getSelectedItem();

                int generatedSpendingID = Spending.generateSpendingID();

                Spending newSpending = new Spending(spendingName, spendingAmount, selectedSpendingAccount,  selectedDay, selectedMonth, selectedYear, generatedSpendingID);
                Spending.writeNewSpendingToFile(newSpending);
                Spending.userSpending.add(newSpending);
                User.currentUser.setUserSpending(Spending.userSpending); // updates user spending linked list for current user
                populateSpendingList(); // update on GUI

                //update account to take away new spending from the total account value
                Accounts selectedAccount = Accounts.findAccountByAccountName(spendingAccountComboBox.getSelectedItem().toString());
                Accounts.updateAccountsFile();
                populateAccountsList();

                Accounts.readAccountHistory(selectedAccount);
                Accounts.newAccountHistoryItem(selectedAccount, null, newSpending);


            }// end if


        }; // end ActionListener

        addNewButton1.addActionListener(addNewSpendingAction);


        return spendingPanel;


    }// end Spending method










    private JPanel income() {
        incomePanel = new JPanel();
        incomePanel.setLayout(null);
        incomePanel.setBackground(Color.white);

        // Title label
        JLabel titleLabel = new JLabel("Welcome to the income menu");
        titleLabel.setBounds(100, 20, 250, 30);
        incomePanel.add(titleLabel);

        // Add new Income Stream button outside of list
        JButton addNewButton1 = new JButton("Add new Income Stream");
        addNewButton1.setBounds(100, 60, 200, 30);
        incomePanel.add(addNewButton1);


        incomeListPanel = new JPanel();
        incomeListPanel.setLayout(new BoxLayout(incomeListPanel, BoxLayout.Y_AXIS));
        incomeListPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        incomeScrollPane = new JScrollPane(incomeListPanel);
        incomeScrollPane.setBounds(100,100,800,500); // list size
        incomeScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        incomeScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        incomePanel.add(incomeScrollPane);



        // Shared ActionListener for both buttons
        ActionListener addNewIncomeAction = e -> {

            JTextField nameField = new JTextField(10);

            // doesn't allow none float values :
            NumberFormat format = NumberFormat.getNumberInstance();
            format.setGroupingUsed(false);
            NumberFormatter formatter = new NumberFormatter(format);
            formatter.setValueClass(Double.class);
            formatter.setAllowsInvalid(true);   // Allow temporary invalid input
            formatter.setCommitsOnValidEdit(true);
            formatter.setMinimum(0.0);    // doesn't allow negative numbers
            formatter.setMaximum(Double.MAX_VALUE);

            JFormattedTextField valueField = new JFormattedTextField(formatter);
            valueField.setColumns(10);


            // account comboBox
            JComboBox<Accounts> IncomeAccountComboBox = new JComboBox<>(
                    Accounts.userAccount.toArray(new Accounts[0])
            );




            // Day ComboBox
            JComboBox<Integer> dayCombo = new JComboBox<>();
            for (int i = 1; i <= 31; i++) {
                dayCombo.addItem(i);
            }// end for

            // Month ComboBox
            JComboBox<Integer> monthCombo = new JComboBox<>();
            for (int i = 1; i <= 12; i++) {
                monthCombo.addItem(i);
            }// end for

            // Year ComboBox
            JComboBox<Integer> yearCombo = new JComboBox<>();
            for (int year = 2000; year <= 2030; year++) {
                yearCombo.addItem(year);
            }// end for


            JPanel addIncomePanel = new JPanel();
            addIncomePanel.setLayout(new BoxLayout(addIncomePanel, BoxLayout.Y_AXIS));
            addIncomePanel.add(createInputRow("Name of Income:", nameField));
            addIncomePanel.add(createInputRow("Select an Account for the Income:", IncomeAccountComboBox));
            addIncomePanel.add(Box.createVerticalStrut(10));
            addIncomePanel.add(new JLabel("What time did you receive this income?"));
            addIncomePanel.add(Box.createVerticalStrut(10));


            addIncomePanel.add(createInputRow("Select a Day:", dayCombo));
            addIncomePanel.add(createInputRow("Select a Month:", monthCombo));
            addIncomePanel.add(createInputRow("Select a Year:", yearCombo));

            addIncomePanel.add(Box.createVerticalStrut(10));
            addIncomePanel.add(new JLabel("The value will be the currency of the selected Account"));
            addIncomePanel.add(Box.createVerticalStrut(10));
            addIncomePanel.add(createInputRow("Enter the Income value:", valueField));

            boolean validAccountInput = false;

            int JOptionPaneResult = 0;

            while (!validAccountInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, addIncomePanel, "New income", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if

                if (nameField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Income name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);

                }else if(IncomeAccountComboBox.getSelectedItem() == null){
                    JOptionPane.showMessageDialog(null, "An Account for the Income must be selected", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validAccountInput = true;
                }// end if else

                try {
                    float incomeAmount = Float.parseFloat(valueField.getText());
                }catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(null, "Income Value must be a number", "Input Error", JOptionPane.ERROR_MESSAGE);
                    validAccountInput = false;
                }// end try catch

            }// end while

            if (JOptionPaneResult == JOptionPane.OK_OPTION) {

                String incomeName = nameField.getText();
                String selectedIncomeAccount = IncomeAccountComboBox.getSelectedItem().toString();
                float incomeAmount = Float.parseFloat(valueField.getText());


                int selectedDay = (int) dayCombo.getSelectedItem();
                int selectedMonth = (int) monthCombo.getSelectedItem();
                int selectedYear = (int) yearCombo.getSelectedItem();

                int generatedIncomeID = Income.generateIncomeID();

                System.out.println("name: " + nameField.getText());
                System.out.println("account selected: " + IncomeAccountComboBox.getSelectedItem());
                System.out.println("value: " + valueField.getText());

                Income newIncome = new Income(incomeName, incomeAmount, selectedIncomeAccount, selectedDay, selectedMonth, selectedYear, generatedIncomeID);
                Income.writeNewIncomeToFile(newIncome);
                Income.userIncome.add(newIncome);
                User.currentUser.setUserIncome(Income.userIncome); // updates user Income linked list for current user
                populateIncomeList(); // update on GUI

                //update account to add new income to the total
                Accounts selectedAccount = Accounts.findAccountByAccountName(IncomeAccountComboBox.getSelectedItem().toString());

                Accounts.updateAccountsFile(); // update accounts file to match new value
                populateAccountsList(); //update the accounts list to show new value

                Accounts.readAccountHistory(selectedAccount);
                Accounts.newAccountHistoryItem(selectedAccount, newIncome, null);


            }// end if


        }; // end ActionListener

        addNewButton1.addActionListener(addNewIncomeAction);


        return incomePanel;
    }// end income met>hod







    private JPanel accounts() {
        accountsPanel = new JPanel();
        accountsPanel.setLayout(null);
        accountsPanel.setBackground(Color.white);

        // Title label
        JLabel titleLabel = new JLabel("Welcome to the account menu");
        titleLabel.setBounds(100, 20, 250, 30);
        accountsPanel.add(titleLabel);


        // Add new Account button outside of list
        JButton addNewAccountsButton1 = new JButton("Add new Account");
        addNewAccountsButton1.setBounds(100, 60, 200, 30);
        accountsPanel.add(addNewAccountsButton1);

        // new transfer button
        JButton transferButton = new JButton("Transfer");
        transferButton.setBounds(400, 60, 200, 30);
        accountsPanel.add(transferButton);

        JButton getTotalAccountValue = new JButton("Get Total Accounts Value");
        getTotalAccountValue.setBounds(700, 60, 200, 30);
        accountsPanel.add(getTotalAccountValue);


        accountListPanel = new JPanel();
        accountListPanel.setLayout(new BoxLayout(accountListPanel, BoxLayout.Y_AXIS));
        accountListPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        accountScrollPane = new JScrollPane(accountListPanel);
        accountScrollPane.setBounds(100,100,800,500); // list size
        accountScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        accountScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        accountsPanel.add(accountScrollPane);




        // ActionListener button to create new account
        ActionListener addNewAccountAction = e -> {

            JTextField nameField = new JTextField(10);

            // doesn't allow none float values :
            NumberFormat format = NumberFormat.getNumberInstance();
            format.setGroupingUsed(false);
            NumberFormatter formatter = new NumberFormatter(format);
            formatter.setValueClass(Double.class);
            formatter.setAllowsInvalid(true);   // Allow temporary invalid input
            formatter.setCommitsOnValidEdit(true);
            formatter.setMinimum(0.0);    // doesn't allow negative numbers
            formatter.setMaximum(Double.MAX_VALUE);

            JFormattedTextField valueField = new JFormattedTextField(formatter);
            valueField.setColumns(20);
            JFormattedTextField appreciationField = new JFormattedTextField(formatter);
            appreciationField.setColumns(20);
            JFormattedTextField depreciationField = new JFormattedTextField(formatter);
            depreciationField.setColumns(20);



            LinkedList<String> accountTypesOptionList = new LinkedList<>();
            accountTypesOptionList.add("Debit");
            accountTypesOptionList.add("Online");
            accountTypesOptionList.add("Credit");
            accountTypesOptionList.add("Savings");
            accountTypesOptionList.add("Debt");
            String[] accountTypesOptions = accountTypesOptionList.toArray(new String[0]);
            JComboBox<String> accountTypesComboBox = new JComboBox<>(accountTypesOptions);

            LinkedList<String> CurrencyOptionList = new LinkedList<>();
            CurrencyOptionList.add("EUR");
            CurrencyOptionList.add("USD");
            CurrencyOptionList.add("GBP");
            CurrencyOptionList.add("CAD");
            String[] options = CurrencyOptionList.toArray(new String[0]);
            JComboBox<String> CurrencyComboBox = new JComboBox<>(options);




            JPanel addAccountPanel = new JPanel();
            addAccountPanel.setLayout(new BoxLayout(addAccountPanel, BoxLayout.Y_AXIS));
            addAccountPanel.add(createInputRow("Enter Account Name:", nameField));
            addAccountPanel.add(createInputRow("Select an Account Type:", accountTypesComboBox));
            addAccountPanel.add(createInputRow("Select a Currency Type:", CurrencyComboBox));
            addAccountPanel.add(createInputRow("Enter Account Value:", valueField));

            boolean validAccountInput = false;

            int JOptionPaneResult = 0;

            while (!validAccountInput) {
                 JOptionPaneResult = JOptionPane.showConfirmDialog(null, addAccountPanel, "New Account", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if
                Accounts isAccountNameAlreadyInUse = Accounts.findAccountByAccountName(nameField.getText());

                if (nameField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Account name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);

                }else if(isAccountNameAlreadyInUse != null){
                    JOptionPane.showMessageDialog(null, "This account Name is already in use!", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validAccountInput = true;
                }// end if else

                try {
                    float enteredAccountValue = Float.parseFloat(valueField.getText());
                }catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(null, "Account Value must be a number", "Input Error", JOptionPane.ERROR_MESSAGE);
                    validAccountInput = false;
                }// end try catch
                
            }// end while

            if (JOptionPaneResult == JOptionPane.OK_OPTION) {

                String enteredAccountName = nameField.getText();
                String selectedAccountType = accountTypesComboBox.getSelectedItem().toString();
                String selectedAccountCurrency = CurrencyComboBox.getSelectedItem().toString();

                float enteredAccountValue = Float.parseFloat(valueField.getText());



                System.out.println("Account Name: " + nameField.getText());
                System.out.println("account type selected: " + accountTypesComboBox.getSelectedItem());
                System.out.println("account currency selected: " + CurrencyComboBox.getSelectedItem());
                System.out.println("account value: " + valueField.getText());



                Accounts newAccount = new Accounts(enteredAccountName, selectedAccountType, selectedAccountCurrency);
                Accounts.writeNewAccountToFile(newAccount);
                Accounts.userAccount.add(newAccount);
                User.currentUser.setUserAccounts(Accounts.userAccount); // updates user Income linked list for current user
                populateAccountsList(); // update on GUI

                Accounts.createAccountHistoryFile(newAccount, enteredAccountValue);



            }// end if


        }; // end ActionListener

        addNewAccountsButton1.addActionListener(addNewAccountAction);

        ActionListener transferButtonAction = e -> {
            JComboBox<Accounts> accountTransferFromComboBox = new JComboBox<>(
                    Accounts.userAccount.toArray(new Accounts[0])
            );

            JComboBox<Accounts> accountTransferToComboBox = new JComboBox<>(
                    Accounts.userAccount.toArray(new Accounts[0])
            );


            NumberFormat format = NumberFormat.getNumberInstance();
            format.setGroupingUsed(false);
            NumberFormatter formatter = new NumberFormatter(format);
            formatter.setValueClass(Double.class);
            formatter.setAllowsInvalid(true);   // Allow temporary invalid input
            formatter.setCommitsOnValidEdit(true);
            formatter.setMinimum(0.0);    // doesn't allow negative numbers
            formatter.setMaximum(Double.MAX_VALUE);

            JFormattedTextField valueField = new JFormattedTextField(formatter);
            valueField.setColumns(20);

            // Day ComboBox
            JComboBox<Integer> dayCombo = new JComboBox<>();
            for (int i = 1; i <= 31; i++) {
                dayCombo.addItem(i);
            }// end for

            // Month ComboBox
            JComboBox<Integer> monthCombo = new JComboBox<>();
            for (int i = 1; i <= 12; i++) {
                monthCombo.addItem(i);
            }// end for

            // Year ComboBox
            JComboBox<Integer> yearCombo = new JComboBox<>();
            for (int year = 2000; year <= 2030; year++) {
                yearCombo.addItem(year);
            }// end for

            JPanel newTransferPanel = new JPanel();
            newTransferPanel.setLayout(new BoxLayout(newTransferPanel, BoxLayout.Y_AXIS));
            newTransferPanel.add(createInputRow("Transfer from Account:",accountTransferFromComboBox));
            newTransferPanel.add(createInputRow("Transfer to Account:",accountTransferToComboBox));
            newTransferPanel.add(createInputRow("Select a Day:", dayCombo));
            newTransferPanel.add(createInputRow("Select a Month:", monthCombo));
            newTransferPanel.add(createInputRow("Select a Year:", yearCombo));

            newTransferPanel.add(createInputRow("Value of transfer (from account Currency)", valueField));

            boolean validTransferInput = false;

            int JOptionPaneResult = 0;

            while (!validTransferInput) {
                JOptionPaneResult = JOptionPane.showConfirmDialog(null, newTransferPanel, "New Transfer", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (JOptionPaneResult == JOptionPane.CANCEL_OPTION || JOptionPaneResult == JOptionPane.CLOSED_OPTION) { // if cancel then exit loop
                    return;
                }// end if


                if (valueField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Value cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }else{
                    validTransferInput = true;
                }// end if else

            }// end while
            if (JOptionPaneResult == JOptionPane.OK_OPTION) {
                int selectedDay = (int) dayCombo.getSelectedItem();
                int selectedMonth = (int) monthCombo.getSelectedItem();
                int selectedYear = (int) yearCombo.getSelectedItem();

                int generatedIncomeID = Income.generateIncomeID();
                int generatedSpendingID = Income.generateIncomeID();

                String selectedTransferFromAccount = accountTransferFromComboBox.getSelectedItem().toString();
                String selectedTransferToAccount = accountTransferToComboBox.getSelectedItem().toString();

                Accounts fromAccount = Accounts.findAccountByAccountName(selectedTransferFromAccount);
                Accounts toAccount = Accounts.findAccountByAccountName(selectedTransferToAccount);

                float enteredValue = Float.parseFloat(valueField.getText());

                if (Transfer.fetchRates() == true) {
                    float Value = (float) Transfer.convert(enteredValue, fromAccount.getAccountCurrency(), toAccount.getAccountCurrency());

                    Income newIncome = new Income("Transfer From: " + selectedTransferFromAccount, Value, selectedTransferToAccount, selectedDay, selectedMonth, selectedYear, generatedIncomeID);

                    Spending newSpending = new Spending("Transfer To: " + selectedTransferToAccount, enteredValue, selectedTransferFromAccount, selectedDay, selectedMonth, selectedYear, generatedSpendingID);

                    Accounts.readAccountHistory(toAccount);
                    Accounts.newAccountHistoryItem(toAccount, newIncome, null);

                    Accounts.readAccountHistory(fromAccount);
                    Accounts.newAccountHistoryItem(fromAccount, null, newSpending);
                    JOptionPane.showMessageDialog(this, "Successful Transfer");

                } else{
                    JOptionPane.showMessageDialog(null, "Cannot get exchange rates (check Internet connection)", "API connection Failed", JOptionPane.ERROR_MESSAGE);
                }// end if else

            }// end if


        };

        transferButton.addActionListener(transferButtonAction);

        ActionListener getTotalAccountValueAction = e -> {
            JPanel getTotalAccountValuePanel = new JPanel(new GridLayout(0, 1, 5, 5));
            float sumUSD = Accounts.getTotalAccountsValue("USD");
            float sumEUR = Accounts.getTotalAccountsValue("EUR");
            float sumCAD = Accounts.getTotalAccountsValue("USD");
            float sumGBP = Accounts.getTotalAccountsValue("GBP");

            JLabel TotalValueLabelUSD = new JLabel("Value in USD: " + String.valueOf(sumUSD));
            JLabel TotalValueLabelEUR = new JLabel("Value in EUR: " + String.valueOf(sumEUR));
            JLabel TotalValueLabelCAD = new JLabel("Value in CAD: " + String.valueOf(sumCAD));
            JLabel TotalValueLabelGBP = new JLabel("Value in GBP: " + String.valueOf(sumGBP));
            getTotalAccountValuePanel.add(TotalValueLabelUSD);
            getTotalAccountValuePanel.add(TotalValueLabelEUR);
            getTotalAccountValuePanel.add(TotalValueLabelCAD);
            getTotalAccountValuePanel.add(TotalValueLabelGBP);
            JOptionPane.showConfirmDialog(null, getTotalAccountValuePanel, "Total Accounts Value", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        };

        getTotalAccountValue.addActionListener(getTotalAccountValueAction);



        return accountsPanel;
    }// end accounts method





    // Call this after user logs in
    // to save loading in all data for all users from all income txt files
    public void populateIncomeList() {
        //System.out.println(Income.userIncome.get(0).getIncomeName()); //debugging
        incomeListPanel.removeAll(); // clear old entries if any

        for (int i = 0; i < Income.userIncome.size(); i++) {
            JPanel itemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

            int day = Income.userIncome.get(i).getIncomeDay();
            int month = Income.userIncome.get(i).getIncomeMonth();
            int year = Income.userIncome.get(i).getIncomeYear();

            String formattedDateTime = String.format(
                    "%02d/%02d/%d", day, month, year
            );


            itemPanel.add(new JLabel(" Name of Income: "+ Income.userIncome.get(i).getIncomeName()));
            itemPanel.add(new JLabel(" Amount: " + Income.userIncome.get(i).getIncomeAmount()));
            itemPanel.add(new JLabel(" Account: " + Income.userIncome.get(i).getIncomeAccount()));
            itemPanel.add(new JLabel(" Date: " + formattedDateTime));


            JButton removeButton = new JButton("Remove");

            int index = i;
            removeButton.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to remove this income? \nIt will also be deleted from the account History",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    Income incomeToDelete = Income.userIncome.get(index);
                    Accounts.removeIncomeAccountHistoryItem(incomeToDelete);


                    // Remove from list
                    Income.userIncome.remove(index);

                    // Update current user's incomes
                    User.currentUser.setUserIncome(Income.userIncome);

                    // update the file to match
                    Income.updateIncomesFile();

                    // Refresh GUI
                    populateIncomeList();


                }// end if
            });

            itemPanel.add(removeButton);

            incomeListPanel.add(itemPanel);
        }// end for

        // Refresh GUI
        incomeListPanel.revalidate();
        incomeListPanel.repaint();
        incomeScrollPane.revalidate();
        incomeScrollPane.repaint();


    }// end populateIncomeList method

    public void populateAccountsList(){
        accountListPanel.removeAll(); // clear old entries if any

        for (int i = 0; i < Accounts.userAccount.size(); i++) {
            JPanel itemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));


            itemPanel.add(new JLabel("Account Name: "+ Accounts.userAccount.get(i).getAccountName()));
            itemPanel.add(new JLabel("Currency: " + Accounts.userAccount.get(i).getAccountCurrency()));

            JButton openButton = new JButton("Open");
            JButton removeButton = new JButton("Remove");

            int index = i;
            openButton.addActionListener(e -> { // open button actionListener
                Accounts account = Accounts.userAccount.get(index); // selected account
                String panelName = "AccountDetail" + index; // unique panel name


                Accounts.readAccountHistory(account); // read history to keep uptodate

                // If a panel with the same name already exists it is removed first
                Component toRemove = null;
                for (Component c : cardPanel.getComponents()) {
                    if (panelName.equals(c.getName())) {
                        toRemove = c;
                        break;
                    }// end if
                }// end for

                if (toRemove != null) {
                    cardPanel.remove(toRemove);
                }// end if

                // new account panel
                JPanel accountPanel = accountDetailPanel(account);
                accountPanel.setName(panelName);

                cardPanel.add(accountPanel, panelName);

                // refreshes panel
                cardPanel.revalidate();
                cardPanel.repaint();

                showCard(panelName);
            }); //end actionListener


            removeButton.addActionListener(e -> {
                Accounts accountToRemove = Accounts.userAccount.get(index);

                int confirm = JOptionPane.showConfirmDialog(null,
                        "Are you sure you want to remove this account?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    // Remove from list
                    Accounts.userAccount.remove(accountToRemove);

                    // Update current user accounts
                    User.currentUser.setUserAccounts(Accounts.userAccount);

                    // Overwrite file
                    Accounts.updateAccountsFile();
                    // Refresh GUI
                    populateAccountsList();

                    Accounts.deleteAccountHistoryFile(accountToRemove);
                }// end if

            }); // end remove action listener

            itemPanel.add(openButton);
            itemPanel.add(removeButton);

            accountListPanel.add(itemPanel);

        }// end for

        // Refresh GUI
        accountListPanel.revalidate();
        accountListPanel.repaint();
        accountScrollPane.revalidate();
        accountScrollPane.repaint();

    }// end populateAccountsList method


    public void populateSpendingList(){
        spendingListPanel.removeAll(); // clear old entries if any

        for (int i = 0; i < Spending.userSpending.size(); i++) {
            JPanel itemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

            int day = Spending.userSpending.get(i).getSpendingDay();
            int month = Spending.userSpending.get(i).getSpendingMonth();
            int year = Spending.userSpending.get(i).getSpendingYear();


            String formattedDateTime = String.format(
                    "%02d/%02d/%d", day, month, year
            );

            itemPanel.add(new JLabel("Name of expenditure: "+ Spending.userSpending.get(i).getSpendingName()));
            itemPanel.add(new JLabel("Amount: " + Spending.userSpending.get(i).getSpendingAmount()));
            itemPanel.add(new JLabel("Account: " + Spending.userSpending.get(i).getSpendingAccount()));
            itemPanel.add(new JLabel(" Date: " + formattedDateTime));

            JButton removeButton = new JButton("Remove");

            int index = i;
            removeButton.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to remove this expenditure?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    Spending spendingToDelete = Spending.userSpending.get(index);
                    Accounts.removeExpenditureAccountHistoryItem(spendingToDelete);

                    Spending.userSpending.remove(index);

                    // Update current user's Spendings
                    User.currentUser.setUserSpending(Spending.userSpending);

                    // update the file to match
                    Spending.updateSpendingsFile();

                    // Refresh GUI
                    populateSpendingList();
                }// end if
            }); // end actionListener

            itemPanel.add(removeButton);

            spendingListPanel.add(itemPanel);
        }// end for

        // Refresh GUI
        spendingListPanel.revalidate();
        spendingListPanel.repaint();
        spendingScrollPane.revalidate();
        spendingScrollPane.repaint();

    }// end populateSpendingList


    public void populateInvestmentsList(){
        investmentListPanel.removeAll(); // clear old entries if any

        for (int i = 0; i < Stock.userStocks.size(); i++) {
            JPanel itemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

            int day = Stock.userStocks.get(i).getDayPurchased();
            int month = Stock.userStocks.get(i).getMonthPurchased();
            int year = Stock.userStocks.get(i).getYearPurchased();


            String formattedDateTime = String.format(
                    "%02d/%02d/%d", day, month, year
            );

            itemPanel.add(new JLabel("Name of Investment: "+ Stock.userStocks.get(i).getName()));
            itemPanel.add(new JLabel("Investment Type: "+ Stock.userStocks.get(i).getInvestmentType()));
            itemPanel.add(new JLabel("Investment Position: "+ Stock.userStocks.get(i).getInvestmentPosition()));
            itemPanel.add(new JLabel("Current Value: "+ Stock.userStocks.get(i).getCurrentValue()));
            itemPanel.add(new JLabel("Purchase Price: "+ Stock.userStocks.get(i).getPurchasePrice()));
            itemPanel.add(new JLabel("Price sold at: "+ Stock.userStocks.get(i).getSellPrice()));

            itemPanel.add(new JLabel(" Date Purchased: " + formattedDateTime));

            JButton removeButton = new JButton("Remove");

            int index = i;
            removeButton.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to remove this Stock Investment?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


                if (confirm == JOptionPane.YES_OPTION) {
                    //Stock stockToDelete = Stock.userStocks.get(index);

                    Stock.userStocks.remove(index);

                    // Update current user's Stocks
                    User.currentUser.setUserStocks(Stock.userStocks);

                    // update the file to match
                    Stock.updateStocksFile();

                    // Refresh GUI
                    populateInvestmentsList();
                }// end if


            }); // end actionListener

            itemPanel.add(removeButton);

            investmentListPanel.add(itemPanel);
        }// end for

        for (int i = 0; i < Property.userProperty.size(); i++) {
            JPanel itemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

            int day = Property.userProperty.get(i).getDayPurchased();
            int month = Property.userProperty.get(i).getMonthPurchased();
            int year = Property.userProperty.get(i).getYearPurchased();


            String formattedDateTime = String.format(
                    "%02d/%02d/%d", day, month, year
            );

            itemPanel.add(new JLabel("Name of Investment: "+ Property.userProperty.get(i).getName()));
            itemPanel.add(new JLabel("Investment Type: "+ Property.userProperty.get(i).getInvestmentType()));
            itemPanel.add(new JLabel("Investment Position: "+ Property.userProperty.get(i).getInvestmentPosition()));
            itemPanel.add(new JLabel("Current Value: "+ Property.userProperty.get(i).getCurrentValue()));
            itemPanel.add(new JLabel("Purchase Price: "+ Property.userProperty.get(i).getPurchasePrice()));
            itemPanel.add(new JLabel("Price sold at: "+ Property.userProperty.get(i).getSellPrice()));

            itemPanel.add(new JLabel(" Date Purchased: " + formattedDateTime));

            JButton removeButton = new JButton("Remove");

            int index = i;
            removeButton.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to remove this Investment?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


                if (confirm == JOptionPane.YES_OPTION) {

                    Property.userProperty.remove(index);

                    // Update current user's Stocks
                    User.currentUser.setUserProperty(Property.userProperty);

                    // update the file to match
                    Property.updatePropertyFile();

                    // Refresh GUI
                    populateInvestmentsList();
                }// end if


            }); // end actionListener

            itemPanel.add(removeButton);

            investmentListPanel.add(itemPanel);
        }// end for

        for (int i = 0; i < CustomInvestment.userCustomInvestments.size(); i++) {
            JPanel itemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

            int day = CustomInvestment.userCustomInvestments.get(i).getDayPurchased();
            int month = CustomInvestment.userCustomInvestments.get(i).getMonthPurchased();
            int year = CustomInvestment.userCustomInvestments.get(i).getYearPurchased();


            String formattedDateTime = String.format(
                    "%02d/%02d/%d", day, month, year
            );

            itemPanel.add(new JLabel("Name of Investment: "+ CustomInvestment.userCustomInvestments.get(i).getName()));
            itemPanel.add(new JLabel("Investment Type: "+ CustomInvestment.userCustomInvestments.get(i).getInvestmentType()));
            itemPanel.add(new JLabel("Investment Position: "+ CustomInvestment.userCustomInvestments.get(i).getInvestmentPosition()));
            itemPanel.add(new JLabel("Current Value: "+ CustomInvestment.userCustomInvestments.get(i).getCurrentValue()));
            itemPanel.add(new JLabel("Purchase Price: "+ CustomInvestment.userCustomInvestments.get(i).getPurchasePrice()));
            itemPanel.add(new JLabel("Price sold at: "+ CustomInvestment.userCustomInvestments.get(i).getSellPrice()));

            itemPanel.add(new JLabel(" Date Purchased: " + formattedDateTime));

            JButton removeButton = new JButton("Remove");

            int index = i;
            removeButton.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to remove this Investment?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


                if (confirm == JOptionPane.YES_OPTION) {
                    CustomInvestment.userCustomInvestments.remove(index);

                    // Update current user's Stocks
                    User.currentUser.setUserCustomInvestments(CustomInvestment.userCustomInvestments);

                    // update the file to match
                    CustomInvestment.updateCustomInvestmentsFile();

                    // Refresh GUI
                    populateInvestmentsList();
                }// end if


            }); // end actionListener

            itemPanel.add(removeButton);

            investmentListPanel.add(itemPanel);
        }// end for

        // Refresh GUI
        investmentListPanel.revalidate();
        investmentListPanel.repaint();
        investmentScrollPane.revalidate();
        investmentScrollPane.repaint();
    }// end populateInvestmentsList method



    // to fix alignment issues when creating new accounts
    private JPanel createInputRow(String labelText, JComponent inputField) {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.X_AXIS));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(400, 25)); // sets fixed label width for alignment

        row.add(label);
        row.add(Box.createHorizontalStrut(10)); // small gap
        row.add(inputField);

        return row;
    }// end create InputRow



    private JPanel accountDetailPanel(Accounts account) {
        openAccountPanel = new JPanel(new BorderLayout());

        System.out.println(Arrays.deepToString(Accounts.accountHistory));

        String[] columnNames = {"Type","Name","Value","date","Balance"};

        DefaultTableModel model =
                new DefaultTableModel(columnNames, 0);

        if (Accounts.accountHistory != null) {
            for (String[] row : Accounts.accountHistory) {

                if (row != null && row.length >= 8) {
                    String date = String.format("%02d/%02d/%04d",
                            Integer.parseInt(row[4]),
                            Integer.parseInt(row[5]),
                            Integer.parseInt(row[6])
                    );
                    String[] selectedColumns = {
                            row[0],  // Type
                            row[1],  // Name
                            row[2],  // Value
                            date, //date
                            row[7]   // Balance
                    };

                    model.addRow(selectedColumns);
                }// end if
            }// end for
        }// end if


        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);
        openAccountPanel.add(scrollPane, BorderLayout.CENTER);

        return openAccountPanel;
    }// end accountDetailPanel






    // show the card with the given name
    private void showCard(String name) {
        CardLayout cl = (CardLayout) cardPanel.getLayout();
        cl.show(cardPanel, name);
    }// end showcard method


    public void showMainCard(String name) {
        CardLayout cl = (CardLayout) mainCards.getLayout();
        cl.show(mainCards, name);
    }// end showMainCard method




}// end GUI class
