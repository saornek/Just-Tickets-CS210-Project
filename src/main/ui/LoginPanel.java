// A Simple Login: type a name, go to your dashboard depending on role.

package ui;

import javax.swing.*;
import java.awt.*;

// Login UI
public class LoginPanel extends JPanel {
    private final JTextField nameField = new JTextField(20);

    public LoginPanel(JustTicketsMain app, AppState state) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Login", JLabel.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.add(new JLabel("Name:"));
        form.add(nameField);
        add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton back = new JButton("Back");
        JButton go = new JButton("Continue");

        back.addActionListener(e -> app.showPage(JustTicketsMain.LANDING));
        go.addActionListener(e -> onLogin(app, state));

        buttons.add(back); 
        buttons.add(go);
        add(buttons, BorderLayout.SOUTH);
    }

    // Login Credential Validation
    private void onLogin(JustTicketsMain app, AppState state) {
        String name = nameField.getText().trim();
        if (name.isEmpty()) { 
            JOptionPane.showMessageDialog(this, "Please enter a name.");
            return; 
        }

        if (state.pendingRole == AppState.Role.ORGANIZER) {
            state.loginOrganizer(name);
            app.showPage(JustTicketsMain.ORG);
        } else if (state.pendingRole == AppState.Role.ATTENDEE) {
            state.loginCustomer(name);
            app.showPage(JustTicketsMain.ATT);
        } else {
            JOptionPane.showMessageDialog(this, "Please pick a role first.");
        }
    }
}