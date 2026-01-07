import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUI extends JFrame {

    private JTextField itemField, qtyField, priceField, amountField;
    private JTextArea billArea;
    private Orders orders;

    public GUI() {

        super("Restaurant Billing System");
        orders = new Orders();

        setLayout(new FlowLayout());
        getContentPane().setBackground(Color.LIGHT_GRAY);

        add(new JLabel("Item Name:"));
        itemField = new JTextField(10);
        add(itemField);

        add(new JLabel("Quantity:"));
        qtyField = new JTextField(5);
        add(qtyField);

        add(new JLabel("Unit Price:"));
        priceField = new JTextField(5);
        add(priceField);

        add(new JLabel("Amount:"));
        amountField = new JTextField(7);
        amountField.setEditable(false);   // user cannot edit
        add(amountField);

        JButton calcBtn = new JButton("Calculate Amount");
        add(calcBtn);

        JButton addBtn = new JButton("Add Item");
        add(addBtn);

        billArea = new JTextArea(15, 25);
        billArea.setEditable(false);
        add(new JScrollPane(billArea));

        JButton saveBtn = new JButton("Save Bill");
        add(saveBtn);

        // ===== Calculate Button =====
        calcBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                int qty = Integer.parseInt(qtyField.getText());
                double price = Double.parseDouble(priceField.getText());

                double amount = qty * price;
                amountField.setText(String.valueOf(amount));
            }
        });

        // ===== Add Button =====
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                String item = itemField.getText();
                int qty = Integer.parseInt(qtyField.getText());
                double price = Double.parseDouble(priceField.getText());

                Entity e = new Entity(item, qty, price);
                orders.addOrder(e);

                billArea.append(item + "  x" + qty +
                        "  @Tk " + price +
                        "  = Tk " + e.getTotal() + "\n");

                billArea.append("-------------------------\n");

                itemField.setText("");
                qtyField.setText("");
                priceField.setText("");
                amountField.setText("");
            }
        });

        // ===== Save Button =====
        saveBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                String billText = billArea.getText() +
                        "\nGrand Total = Tk " + orders.getGrandTotal();

                billArea.append("\nGrand Total = Tk " + orders.getGrandTotal());
                FileHandler.saveBill(billText);
            }
        });

        setSize(360, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
