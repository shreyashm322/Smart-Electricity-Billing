package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CalculateBill extends JFrame implements ActionListener {

    Choice meternumber, cmonth;
    JTextField tfunits;
    JButton submit;

    public CalculateBill() {

        setSize(500, 400);
        setLocation(400, 200);
        setLayout(null);

        JLabel heading = new JLabel("Calculate Electricity Bill");
        heading.setBounds(100, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(heading);

        JLabel lblmeter = new JLabel("Meter Number");
        lblmeter.setBounds(50, 80, 120, 20);
        add(lblmeter);

        meternumber = new Choice();
        meternumber.setBounds(200, 80, 200, 20);
        add(meternumber);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM customer");
            while(rs.next()){
                meternumber.add(rs.getString("meter_no"));
            }
        } catch(Exception e){
            e.printStackTrace();
        }

        JLabel lblunits = new JLabel("Units Consumed");
        lblunits.setBounds(50, 120, 120, 20);
        add(lblunits);

        tfunits = new JTextField();
        tfunits.setBounds(200, 120, 200, 20);
        add(tfunits);

        JLabel lblmonth = new JLabel("Month");
        lblmonth.setBounds(50, 160, 120, 20);
        add(lblmonth);

        cmonth = new Choice();
        cmonth.setBounds(200, 160, 200, 20);
        cmonth.add("January");
        cmonth.add("February");
        cmonth.add("March");
        cmonth.add("April");
        cmonth.add("May");
        cmonth.add("June");
        cmonth.add("July");
        cmonth.add("August");
        cmonth.add("September");
        cmonth.add("October");
        cmonth.add("November");
        cmonth.add("December");
        add(cmonth);

        submit = new JButton("Submit");
        submit.setBounds(180, 220, 120, 30);
        submit.addActionListener(this);
        add(submit);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        String meter = meternumber.getSelectedItem();
        String month = cmonth.getSelectedItem();
        int units = Integer.parseInt(tfunits.getText());

        int totalbill = 0;

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM tax");

            if(rs.next()){
                int costPerUnit = rs.getInt("cost_per_unit");
                int meterRent = rs.getInt("meter_rent");
                int serviceCharge = rs.getInt("service_charge");
                int serviceTax = rs.getInt("service_tax");
                int swachh = rs.getInt("swachh_bharat_cess");
                int fixed = rs.getInt("fixed_tax");

                totalbill = (units * costPerUnit) + meterRent +
                        serviceCharge + serviceTax + swachh + fixed;
            }

            String query = "INSERT INTO bill (meter_no, month, units, totalbill, status) VALUES('"
                    + meter + "','" + month + "','" + units + "','" + totalbill + "','Not Paid')";

            c.s.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Bill Generated Successfully");

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new CalculateBill();
    }
}
