package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

public class PayBillSimulation extends JFrame implements ActionListener {

    String meter, amount;

    JComboBox<String> paymentMethod;
    JTextField upiField, cardField, cvvField, expiryField, accField;
    JLabel upiLabel, cardLabel, cvvLabel, expiryLabel, accLabel;

    JButton payButton, cancelButton;

    PayBillSimulation(String meter, String amount) {

        this.meter = meter;
        this.amount = amount;

        setTitle("Electricity Payment");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel heading = new JLabel("Pay Electricity Bill");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(120, 20, 300, 30);
        add(heading);

        JLabel meterLabel = new JLabel("Meter Number:");
        meterLabel.setBounds(80, 80, 150, 25);
        add(meterLabel);

        JLabel meterValue = new JLabel(meter);
        meterValue.setBounds(250, 80, 150, 25);
        add(meterValue);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(80, 120, 150, 25);
        add(amountLabel);

        JLabel amountValue = new JLabel("₹ " + amount);
        amountValue.setForeground(new Color(0,128,0));
        amountValue.setBounds(250, 120, 150, 25);
        add(amountValue);

        JLabel methodLabel = new JLabel("Payment Method:");
        methodLabel.setBounds(80, 160, 150, 25);
        add(methodLabel);

        paymentMethod = new JComboBox<>();
        paymentMethod.addItem("Select");
        paymentMethod.addItem("UPI");
        paymentMethod.addItem("Credit Card");
        paymentMethod.addItem("Debit Card");
        paymentMethod.addItem("Net Banking");
        paymentMethod.setBounds(250, 160, 150, 25);
        add(paymentMethod);

        // ===== UPI =====
        upiLabel = new JLabel("UPI ID:");
        upiLabel.setBounds(80, 210, 150, 25);
        add(upiLabel);

        upiField = new JTextField();
        upiField.setBounds(250, 210, 150, 25);
        add(upiField);

        // ===== CARD =====
        cardLabel = new JLabel("Card Number:");
        cardLabel.setBounds(80, 210, 150, 25);
        add(cardLabel);

        cardField = new JTextField();
        cardField.setBounds(250, 210, 150, 25);
        add(cardField);

        cvvLabel = new JLabel("CVV:");
        cvvLabel.setBounds(80, 250, 150, 25);
        add(cvvLabel);

        cvvField = new JTextField();
        cvvField.setBounds(250, 250, 150, 25);
        add(cvvField);

        expiryLabel = new JLabel("Expiry (MM/YY):");
        expiryLabel.setBounds(80, 290, 150, 25);
        add(expiryLabel);

        expiryField = new JTextField();
        expiryField.setBounds(250, 290, 150, 25);
        add(expiryField);

        // ===== NET BANKING =====
        accLabel = new JLabel("Account Number:");
        accLabel.setBounds(80, 210, 150, 25);
        add(accLabel);

        accField = new JTextField();
        accField.setBounds(250, 210, 150, 25);
        add(accField);

        // Hide all fields initially
        hideAllFields();

        paymentMethod.addActionListener(e -> showFields());

        payButton = new JButton("Pay Now");
        payButton.setBounds(120, 380, 120, 40);
        payButton.setBackground(new Color(0,123,255));
        payButton.setForeground(Color.WHITE);
        payButton.addActionListener(this);
        add(payButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(260, 380, 120, 40);
        cancelButton.addActionListener(e -> setVisible(false));
        add(cancelButton);

        setVisible(true);
    }

    private void hideAllFields() {
        upiLabel.setVisible(false);
        upiField.setVisible(false);

        cardLabel.setVisible(false);
        cardField.setVisible(false);
        cvvLabel.setVisible(false);
        cvvField.setVisible(false);
        expiryLabel.setVisible(false);
        expiryField.setVisible(false);

        accLabel.setVisible(false);
        accField.setVisible(false);
    }

    private void showFields() {
        hideAllFields();

        String method = (String) paymentMethod.getSelectedItem();

        if (method.equals("UPI")) {
            upiLabel.setVisible(true);
            upiField.setVisible(true);
        }

        if (method.equals("Credit Card") || method.equals("Debit Card")) {
            cardLabel.setVisible(true);
            cardField.setVisible(true);
            cvvLabel.setVisible(true);
            cvvField.setVisible(true);
            expiryLabel.setVisible(true);
            expiryField.setVisible(true);
        }

        if (method.equals("Net Banking")) {
            accLabel.setVisible(true);
            accField.setVisible(true);
        }
    }

    public void actionPerformed(ActionEvent ae) {

        String method = (String) paymentMethod.getSelectedItem();

        // ===== Validation =====
        if(method.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please select payment method!");
            return;
        }

        if(method.equals("UPI") && upiField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter UPI ID!");
            return;
        }

        if((method.equals("Credit Card") || method.equals("Debit Card")) &&
                (cardField.getText().isEmpty() || cvvField.getText().isEmpty() || expiryField.getText().isEmpty())) {
            JOptionPane.showMessageDialog(this, "Enter complete card details!");
            return;
        }

        if(method.equals("Net Banking") && accField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter account number!");
            return;
        }

        // ===== Insert Payment =====
        String date = new Date().toString();
        String status = "Paid";
        String transactionId = "TXN" + System.currentTimeMillis();

        try {
            Conn c = new Conn();

            String query = "INSERT INTO payment VALUES('" + transactionId + "','"
                    + meter + "','" + amount + "','"
                    + date + "','" + method + "','"
                    + status + "')";

            c.s.executeUpdate(query);

            JOptionPane.showMessageDialog(this,
                    "Payment Successful!\nTransaction ID: " + transactionId);

            setVisible(false);
            new electricity.billing.system.Receipt(transactionId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
