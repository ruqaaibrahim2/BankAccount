import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Main {

    static ArrayList<BankAccount> list = new ArrayList<>();

    public static void main(String[] args) {

        list.add(new BankAccount(1, "User", 1000));

        // Login UI
        JFrame login = new JFrame("Login");
        login.setSize(300,200);
        login.setLayout(null);

        JTextField user = new JTextField();
        user.setBounds(80,30,120,25);

        JPasswordField pass = new JPasswordField();
        pass.setBounds(80,70,120,25);

        JButton btn = new JButton("Login");
        btn.setBounds(90,110,100,30);

        login.add(new JLabel("User")).setBounds(20,30,60,25);
        login.add(user);
        login.add(new JLabel("Pass")).setBounds(20,70,60,25);
        login.add(pass);
        login.add(btn);

        login.setVisible(true);

        // Login action
        btn.addActionListener(e -> {
            if(user.getText().equals("ruqaa") &&
                    new String(pass.getPassword()).equals("1975")) {

                login.dispose();
                openBank(list.get(0));

            } else {
                JOptionPane.showMessageDialog(null,"Wrong login");
            }
        });
    }

    static void openBank(BankAccount acc) {

        JFrame f = new JFrame("Bank");
        f.setSize(350,250);
        f.setLayout(null);

        JTextField amount = new JTextField();
        amount.setBounds(100,20,120,25);

        JButton dep = new JButton("Deposit");
        dep.setBounds(30,70,100,30);

        JButton wit = new JButton("Withdraw");
        wit.setBounds(150,70,100,30);

        JButton bal = new JButton("Balance");
        bal.setBounds(90,120,120,30);

        JLabel res = new JLabel("");
        res.setBounds(30,170,250,25);

        f.add(new JLabel("Amount")).setBounds(20,20,80,25);
        f.add(amount);
        f.add(dep);
        f.add(wit);
        f.add(bal);
        f.add(res);

        // Deposit
        dep.addActionListener(e -> {
            try {
                double a = Double.parseDouble(amount.getText());
                acc.deposit(a);
                res.setText("Deposited");
            } catch(Exception ex) {
                res.setText("Invalid input");
            }
        });

        // Withdraw
        wit.addActionListener(e -> {
            try {
                double a = Double.parseDouble(amount.getText());
                acc.withdraw(a);
                res.setText("Withdraw done");
            } catch(Exception ex) {
                res.setText(ex.getMessage());
            }
        });

        // Balance
        bal.addActionListener(e -> {
            res.setText("Balance: " + acc.getBalance());
        });

        f.setVisible(true);
    }
}
