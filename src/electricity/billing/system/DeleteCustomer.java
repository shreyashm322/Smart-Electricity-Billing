package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteCustomer extends JFrame implements ActionListener {

    Choice meterChoice;
    JTextField tfname, tfemail, tfphone, tfaddress, tfcity, tfstate;
    JButton delete, cancel;

    DeleteCustomer() {

        setTitle("Delete Customer");
        setSize(450, 400);
        setLocation(600, 200);
        setLayout(null);

        JLabel heading = new JLabel("Delete Customer");
        heading.setBounds(130, 10, 200, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(heading);

        JLabel meterLabel = new JLabel("Select Meter No:");
        meterLabel.setBounds(30, 60, 120, 25);
        add(meterLabel);

        meterChoice = new Choice();
        meterChoice.setBounds(150, 60, 200, 25);
        add(meterChoice);

        // Load meter numbers
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select meter_no from customer");
            while (rs.next()) {
                meterChoice.add(rs.getString("meter_no"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Labels and TextFields
        addLabelAndField("Name:", 100);
        tfname = createTextField(100);

        addLabelAndField("Email:", 130);
        tfemail = createTextField(130);

        addLabelAndField("Phone:", 160);
        tfphone = createTextField(160);

        addLabelAndField("Address:", 190);
        tfaddress = createTextField(190);

        addLabelAndField("City:", 220);
        tfcity = createTextField(220);

        addLabelAndField("State:", 250);
        tfstate = createTextField(250);

        // Disable editing
        tfname.setEditable(false);
        tfemail.setEditable(false);
        tfphone.setEditable(false);
        tfaddress.setEditable(false);
        tfcity.setEditable(false);
        tfstate.setEditable(false);

        // Fetch data when meter selected
        meterChoice.addItemListener(e -> fetchCustomerDetails());

        delete = new JButton("Delete");
        delete.setBounds(80, 300, 100, 30);
        delete.addActionListener(this);
        add(delete);

        cancel = new JButton("Cancel");
        cancel.setBounds(220, 300, 100, 30);
        cancel.addActionListener(this);
        add(cancel);

        // Load first customer data automatically
        fetchCustomerDetails();

        setVisible(true);
    }

    private void addLabelAndField(String labelText, int y) {
        JLabel label = new JLabel(labelText);
        label.setBounds(30, y, 100, 25);
        add(label);
    }

    private JTextField createTextField(int y) {
        JTextField tf = new JTextField();
        tf.setBounds(150, y, 200, 25);
        add(tf);
        return tf;
    }

    private void fetchCustomerDetails() {
        try {
            Conn c = new Conn();
            String meter = meterChoice.getSelectedItem();

            ResultSet rs = c.s.executeQuery(
                    "select * from customer where meter_no = '" + meter + "'"
            );

            if (rs.next()) {
                tfname.setText(rs.getString("name"));
                tfemail.setText(rs.getString("email"));
                tfphone.setText(rs.getString("phone"));
                tfaddress.setText(rs.getString("address"));
                tfcity.setText(rs.getString("city"));
                tfstate.setText(rs.getString("state"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == delete) {

            String meter = meterChoice.getSelectedItem();

            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to delete this customer?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                try {
                    Conn c = new Conn();

                    c.s.executeUpdate("delete from bill where meter_no = '" + meter + "'");
                    c.s.executeUpdate("delete from customer where meter_no = '" + meter + "'");

                    JOptionPane.showMessageDialog(null, "Customer Deleted Successfully");
                    setVisible(false);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        } else {
            setVisible(false);
        }
    }
}