package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Receipt extends JFrame {

    Receipt(String transactionId) {

        setLayout(null);

        JLabel heading = new JLabel("Payment Receipt");
        heading.setBounds(150, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        try {
            Conn c = new Conn();
            String query = "SELECT * FROM payment WHERE transaction_id = '" + transactionId + "'";
            ResultSet rs = c.s.executeQuery(query);

            if (rs.next()) {

                addLabel("Transaction ID:", rs.getString("transaction_id"), 80);
                addLabel("Meter Number:", rs.getString("meter_no"), 120);
                addLabel("Amount:", "₹ " + rs.getString("amount"), 160);
                addLabel("Date:", rs.getString("payment_date"), 200);
                addLabel("Payment Method:", rs.getString("payment_method"), 240);
                addLabel("Status:", rs.getString("status"), 280);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        setSize(450, 400);
        setLocation(450, 200);
        setVisible(true);
    }

    private void addLabel(String title, String value, int y) {
        JLabel l1 = new JLabel(title);
        l1.setBounds(50, y, 150, 25);
        add(l1);

        JLabel l2 = new JLabel(value);
        l2.setBounds(200, y, 200, 25);
        add(l2);
    }
}