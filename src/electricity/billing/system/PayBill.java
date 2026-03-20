package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class PayBill extends JFrame implements ActionListener {

    Choice cmonth;
    JButton pay, back;
    String meter;

    JLabel labelunits, labeltotalbill, labelstatus, labelname;

    PayBill(String meter) {

        this.meter = meter;
        setLayout(null);
        setBounds(300, 150, 900, 600);

        JLabel heading = new JLabel("Electricity Bill");
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        heading.setBounds(120, 5, 400, 30);
        add(heading);

        // Meter Number
        addLabel("Meter Number", 35, 80);
        JLabel meternumber = new JLabel(meter);
        meternumber.setBounds(300, 80, 200, 20);
        add(meternumber);

        // Name
        addLabel("Name", 35, 140);
        labelname = new JLabel();
        labelname.setBounds(300, 140, 200, 20);
        add(labelname);

        // Month
        addLabel("Month", 35, 200);
        cmonth = new Choice();
        cmonth.setBounds(300, 200, 200, 20);

        String months[] = {
                "January","February","March","April","May","June",
                "July","August","September","October","November","December"
        };

        for(String m : months){
            cmonth.add(m);
        }
        add(cmonth);

        // Units
        addLabel("Units", 35, 260);
        labelunits = new JLabel();
        labelunits.setBounds(300, 260, 200, 20);
        add(labelunits);

        // Total Bill
        addLabel("Total Bill", 35, 320);
        labeltotalbill = new JLabel();
        labeltotalbill.setBounds(300, 320, 200, 20);
        add(labeltotalbill);

        // Status
        addLabel("Status", 35, 380);
        labelstatus = new JLabel();
        labelstatus.setBounds(300, 380, 200, 20);
        labelstatus.setForeground(Color.RED);
        add(labelstatus);

        // Load customer name
        loadCustomerName();

        // Load bill for default selected month
        loadBillData();

        // When month changes
        cmonth.addItemListener(ae -> loadBillData());

        // Buttons
        pay = new JButton("Pay");
        pay.setBounds(100, 460, 100, 25);
        pay.addActionListener(this);
        add(pay);

        back = new JButton("Back");
        back.setBounds(230, 460, 100, 25);
        back.addActionListener(this);
        add(back);

        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    // Reusable Label Method
    private void addLabel(String text, int x, int y){
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 200, 20);
        add(label);
    }

    // Load Customer Name
    private void loadCustomerName(){
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(
                    "SELECT * FROM customer WHERE meter_no = '"+meter+"'"
            );

            if(rs.next()) {
                labelname.setText(rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Load Bill Data Based On Selected Month
    private void loadBillData(){
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(
                    "SELECT * FROM bill WHERE meter_no = '"+meter+
                            "' AND month = '"+cmonth.getSelectedItem()+"'"
            );

            if(rs.next()) {
                labelunits.setText(rs.getString("units"));
                labeltotalbill.setText(rs.getString("totalbill"));  // Make sure column name matches DB
                labelstatus.setText(rs.getString("status"));
            } else {
                labelunits.setText("");
                labeltotalbill.setText("");
                labelstatus.setText("No Bill Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Button Actions
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == pay) {

            String amount = labeltotalbill.getText();

            if(amount.equals("")) {
                JOptionPane.showMessageDialog(null, "No bill available!");
                return;
            }

            setVisible(false);
            new PayBillSimulation(meter, amount);

        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args){
        new PayBill("123456");
    }
}
