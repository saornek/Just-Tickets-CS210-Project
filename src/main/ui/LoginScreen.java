package ui;

import model.*;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class LoginScreen extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton backButton;
    private JLabel errorLabel;
    private String role;

    private Map<String, String> userPasswords;
    private Map<String, User> usersByName;

    public LoginScreen(String role) {
        this.role = role;
        setTitle(role + " Login");
        setSize(400, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Back button aligned right
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        backButton = new JButton("Back");
        topPanel.add(backButton);
        add(topPanel, BorderLayout.NORTH);

        // Username, Password, Button aligned center
        JPanel formPanel = new JPanel(new GridBagLayout());
        add(formPanel, BorderLayout.CENTER);

        setupUsers();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel usernameLabel = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(usernameLabel, gbc);

        usernameField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 0;
        formPanel.add(usernameField, gbc);

        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(passwordLabel, gbc);

        passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(passwordField, gbc);

        loginButton = new JButton("Login");
        gbc.gridx = 1;
        gbc.gridy = 2;
        formPanel.add(loginButton, gbc);

        errorLabel = new JLabel(" ");
        errorLabel.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(errorLabel, gbc);

        // Button action listeners
        loginButton.addActionListener(e -> attemptLogin());
        backButton.addActionListener(e -> goBack());
    }

    // Setup Sample Users
    // Temporary solution for now.
    private void setupUsers() {
        userPasswords = new HashMap<>();
        usersByName = new HashMap<>();

        if ("Organizer".equalsIgnoreCase(role)) {
            Organizer org1 = new Organizer("Natasha");
            Organizer org2 = new Organizer("Charlie");

            usersByName.put("Natasha", new OrganizerUser(org1));
            usersByName.put("Charlie", new OrganizerUser(org2));

            userPasswords.put("Natasha", "organizerPass");
            userPasswords.put("Charlie", "organizerPass");

        } else if ("Customer".equalsIgnoreCase(role)) {
            Customer cust1 = new Customer("Bob");

            usersByName.put("Bob", new CustomerUser(cust1));
            userPasswords.put("Bob", "customerPass");
        }
    }

    private void attemptLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (!usersByName.containsKey(username)) {
            errorLabel.setText("User not found");
            return;
        }

        String correctPassword = userPasswords.get(username);
        if (!correctPassword.equals(password)) {
            errorLabel.setText("Invalid password");
            return;
        }

        // Move onto new screen.
        User user = usersByName.get(username);
        ThirdScreen screen = new ThirdScreen(user, this);
        screen.setVisible(true);
        this.dispose();
    }

    // Go back to previous page.
    private void goBack() {
        JustTicketsMain mainScreen = new JustTicketsMain();
        mainScreen.setVisible(true);
        this.dispose();
    }
}