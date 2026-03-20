package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Project extends JFrame implements ActionListener{

    String atype, meter;

    Project(String atype, String meter) {
        this.atype = atype;
        this.meter = meter;
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/elect1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1550, 850, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        JMenuBar mb = new JMenuBar();
        setJMenuBar(mb);

        // ================= MASTER MENU =================
        JMenu master = new JMenu("Master");
        master.setForeground(Color.BLUE);

        JMenuItem newcustomer = new JMenuItem("New Customer");
        newcustomer.setFont(new Font("monospaced", Font.PLAIN, 12));
        newcustomer.setBackground(Color.WHITE);
        newcustomer.addActionListener(this);
        master.add(newcustomer);

        JMenuItem customerdetails = new JMenuItem("Customer Details");
        customerdetails.setFont(new Font("monospaced", Font.PLAIN, 12));
        customerdetails.setBackground(Color.WHITE);
        customerdetails.addActionListener(this);
        master.add(customerdetails);

        JMenuItem depositdetails = new JMenuItem("Deposit Details");
        depositdetails.setFont(new Font("monospaced", Font.PLAIN, 12));
        depositdetails.setBackground(Color.WHITE);
        depositdetails.addActionListener(this);
        master.add(depositdetails);

        JMenuItem calculatebill = new JMenuItem("Calculate Bill");
        calculatebill.setFont(new Font("monospaced", Font.PLAIN, 12));
        calculatebill.setBackground(Color.WHITE);
        calculatebill.addActionListener(this);
        master.add(calculatebill);

        // ===== ✅ DELETE CUSTOMER ADDED HERE =====
        JMenuItem deletecustomer = new JMenuItem("Delete Customer");
        deletecustomer.setFont(new Font("monospaced", Font.PLAIN, 12));
        deletecustomer.setBackground(Color.WHITE);
        deletecustomer.addActionListener(this);
        master.add(deletecustomer);
        // ===========================================

        // ================= INFORMATION MENU =================
        JMenu info = new JMenu("Information");
        info.setForeground(Color.RED);

        JMenuItem updateinformation = new JMenuItem("Update Information");
        updateinformation.addActionListener(this);
        info.add(updateinformation);

        JMenuItem viewinformation = new JMenuItem("View Information");
        viewinformation.addActionListener(this);
        info.add(viewinformation);

        // ================= USER MENU =================
        JMenu user = new JMenu("User");
        user.setForeground(Color.BLUE);

        JMenuItem paybill = new JMenuItem("Pay Bill");
        paybill.addActionListener(this);
        user.add(paybill);

        JMenuItem billdetails = new JMenuItem("Bill Details");
        billdetails.addActionListener(this);
        user.add(billdetails);

        // ================= REPORT MENU =================
        JMenu report = new JMenu("Report");
        report.setForeground(Color.RED);

        JMenuItem generatebill = new JMenuItem("Generate Bill");
        generatebill.addActionListener(this);
        report.add(generatebill);

        // ================= UTILITY MENU =================
        JMenu utility = new JMenu("Utility");
        utility.setForeground(Color.BLUE);

        JMenuItem notepad = new JMenuItem("Notepad");
        notepad.addActionListener(this);
        utility.add(notepad);

        JMenuItem calculator = new JMenuItem("Calculator");
        calculator.addActionListener(this);
        utility.add(calculator);

        // ================= EXIT MENU =================
        JMenu mexit = new JMenu("Exit");
        mexit.setForeground(Color.RED);

        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(this);
        mexit.add(exit);

        // Show menu based on user type
        if (atype.equals("Admin")) {
            mb.add(master);
        } else {
            mb.add(info);
            mb.add(user);
            mb.add(report);
        }

        mb.add(utility);
        mb.add(mexit);

        setLayout(new FlowLayout());
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        String msg = ae.getActionCommand();

        if (msg.equals("New Customer")) {
            new NewCustomer();

        } else if (msg.equals("Customer Details")) {
            new CustomerDetails();

        } else if (msg.equals("Deposit Details")) {
            new DepositDetails();

        } else if (msg.equals("Calculate Bill")) {
            new CalculateBill();

        } else if (msg.equals("Delete Customer")) {   // ✅ ADDED
            new electricity.billing.system.DeleteCustomer();

        } else if (msg.equals("View Information")) {
            new ViewInformation(meter);

        } else if (msg.equals("Update Information")) {
            new UpdateInformation(meter);

        } else if (msg.equals("Bill Details")) {
            new BillDetails(meter);

        } else if (msg.equals("Pay Bill")) {
            new PayBill(meter);

        } else if (msg.equals("Generate Bill")) {
            new GenerateBill(meter);

        } else if (msg.equals("Notepad")) {
            try {
                Runtime.getRuntime().exec("notepad.exe");
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (msg.equals("Calculator")) {
            try {
                Runtime.getRuntime().exec("calc.exe");
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (msg.equals("Exit")) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new Project("Admin", "");
    }
}