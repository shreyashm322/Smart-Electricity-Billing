package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class GenerateBill extends JFrame {

    String meter;

    GenerateBill(String meter) {
        this.meter = meter;

        setSize(500, 750);
        setLocation(550, 30);
        setLayout(new BorderLayout());

        JTextArea area = new JTextArea();
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(area), BorderLayout.CENTER);

        try {
            Conn c = new Conn();

            // Get unpaid bill
            ResultSet rs = c.s.executeQuery(
                    "select * from bill where meter_no = '" + meter + "' and status = 'Not Paid'"
            );

            if (rs.next()) {

                int units = rs.getInt("units");

                // ===== GET TAX DETAILS =====
                ResultSet taxRs = c.s.executeQuery("select * from tax");

                int costPerUnit = 0;
                int meterRent = 0;
                int serviceCharge = 0;
                int serviceTax = 0;
                int swachhCess = 0;
                int fixedTax = 0;

                if (taxRs.next()) {
                    costPerUnit = taxRs.getInt("cost_per_unit");
                    meterRent = taxRs.getInt("meter_rent");
                    serviceCharge = taxRs.getInt("service_charge");
                    serviceTax = taxRs.getInt("service_tax");
                    swachhCess = taxRs.getInt("swachh_bharat_cess");
                    fixedTax = taxRs.getInt("fixed_tax");
                }

                // ===== CALCULATIONS =====
                int energyCharge = units * costPerUnit;

                int totalBill = energyCharge
                        + meterRent
                        + serviceCharge
                        + serviceTax
                        + swachhCess
                        + fixedTax;

                // ===== GET REWARD =====
                ResultSet rs2 = c.s.executeQuery(
                        "select reward_discount from customer where meter_no = '" + meter + "'"
                );

                int reward = 0;
                if (rs2.next()) {
                    reward = rs2.getInt("reward_discount");
                }

                int finalAmount = totalBill - reward;

                if (finalAmount < 0) {
                    finalAmount = 0;
                }

                // ===== DISPLAY BILL =====
                area.setText("========== ELECTRICITY BILL ==========\n");
                area.append("\nMeter No: " + meter);
                area.append("\nUnits Consumed: " + units);
                area.append("\n\n----- Charges Details -----");
                area.append("\nEnergy Charge (Units x Cost): ₹" + energyCharge);
                area.append("\nMeter Rent: ₹" + meterRent);
                area.append("\nService Charge: ₹" + serviceCharge);
                area.append("\nService Tax: ₹" + serviceTax);
                area.append("\nSwachh Bharat Cess: ₹" + swachhCess);
                area.append("\nFixed Tax: ₹" + fixedTax);
                area.append("\n--------------------------------------");
                area.append("\nTotal Amount: ₹" + totalBill);
                area.append("\nReward Discount: ₹" + reward);
                area.append("\n======================================");
                area.append("\nFinal Payable Amount: ₹" + finalAmount);

                // Reset reward after use
                c.s.executeUpdate(
                        "update customer set reward_discount = 0 where meter_no = '" + meter + "'"
                );

            } else {
                area.setText("No unpaid bill found for Meter No: " + meter);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }
}