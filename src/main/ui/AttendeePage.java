// One page with two sections: Browse & Register, and My Registrations
package ui;

import model.Event;
import model.Organizer;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AttendeePage extends JPanel {
    private final JustTicketsMain app;
    private final AppState state;

    private static final String BROWSE = "browse";
    private static final String MINE = "mine";

    private CardLayout inner = new CardLayout();
    private JPanel innerCards = new JPanel(inner);

    private DefaultListModel<Event> allModel = new DefaultListModel<>();
    private JList<Event> allList = new JList<>(allModel);
    private JComboBox<String> orgFilter = new JComboBox<>();

    private DefaultListModel<Event> myModel = new DefaultListModel<>();
    private JList<Event> myList = new JList<>(myModel);

    public AttendeePage(JustTicketsMain app, AppState state) {
        this.app = app;
        this.state = state;
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Attendee Dashboard"));

        JButton signOut = new JButton("Sign out");
        signOut.addActionListener(e -> {
            state.currentCustomer = null;
            state.pendingRole = null;
            app.showPage(JustTicketsMain.LANDING);
        });

        top.add(Box.createHorizontalStrut(10));
        top.add(signOut);
        add(top, BorderLayout.NORTH);

        JPanel left = new JPanel(new GridLayout(3, 1, 4, 8));

        JButton bBrowse = new JButton("Browse & Register");
        bBrowse.addActionListener(e -> {
            refreshBrowse();
            inner.show(innerCards, BROWSE);
        });

        JButton bMine = new JButton("My Registrations");
        bMine.addActionListener(e -> {
            refreshMine();
            inner.show(innerCards, MINE);
        });

        JButton back = new JButton("Back");
        back.addActionListener(e -> {
            app.showPage(JustTicketsMain.LANDING);
        });

        left.add(bBrowse);
        left.add(bMine);
        left.add(back);
        add(left, BorderLayout.WEST);

        innerCards.add(browsePanel(), BROWSE);
        innerCards.add(minePanel(), MINE);
        add(innerCards, BorderLayout.CENTER);
    }

    private JPanel browsePanel() {
        JPanel p = new JPanel(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Organizer:"));
        top.add(orgFilter);
        p.add(top, BorderLayout.NORTH);

        p.add(new JScrollPane(allList), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        JButton register = new JButton("Register");
        register.addActionListener(e -> {
            onRegister();
        });
        bottom.add(register);
        p.add(bottom, BorderLayout.SOUTH);

        return p;
    }

    private JPanel minePanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.add(new JScrollPane(myList), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        JButton drop = new JButton("Unregister");
        drop.addActionListener(e -> {
            onUnregister();
        });
        bottom.add(drop);
        p.add(bottom, BorderLayout.SOUTH);

        return p;
    }

    private void onRegister() {
        if (state.currentCustomer == null) {
            JOptionPane.showMessageDialog(this, "Not logged in.");
            return;
        }

        Event event = allList.getSelectedValue();
        if (event == null) {
            JOptionPane.showMessageDialog(this, "Select an event.");
            return;
        }

        boolean ok = state.register(state.currentCustomer, event);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Registered!");
        } else {
            JOptionPane.showMessageDialog(this, "Already registered or event full.");
        }

        refreshMine();
    }

    private void onUnregister() {
        if (state.currentCustomer == null) {
            return;
        }

        Event event = myList.getSelectedValue();
        if (event == null) {
            return;
        }

        state.unregister(state.currentCustomer, event);
        refreshMine();
    }

    // === refresh ===
    public void refreshAll() {
        refreshBrowse();
        refreshMine();
    }

    private void refreshBrowse() {
        orgFilter.removeAllItems();
        orgFilter.addItem("All");

        for (Organizer o : state.allOrganizers()) {
            orgFilter.addItem(o.getName());
        }

        allModel.clear();

        String sel = (String) orgFilter.getSelectedItem();
        List<Event> all = state.allEvents();

        for (Event event : all) {
            Organizer owner = state.ownerOf(event);
            boolean show = false;

            if (sel == null) {
                show = true;
            } else {
                if (sel.equals("All")) {
                    show = true;
                } else {
                    if (owner != null) {
                        if (owner.getName().equals(sel)) {
                            show = true;
                        }
                    }
                }
            }

            if (show) {
                allModel.addElement(event);
            }
        }
    }

    private void refreshMine() {
        myModel.clear();

        if (state.currentCustomer == null) {
            return;
        }

        for (Event event : state.registrationsOf(state.currentCustomer)) {
            myModel.addElement(event);
        }
    }
}
