import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Temprature extends JFrame{
    Temprature(){

        this.setSize(500,200);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(null);
    
        JLabel ll=new JLabel("Enter Temp :");
        JLabel ll2=new JLabel("Get Temp :");
        JTextField l1=new JTextField();
        JTextField l2=new JTextField("0");
        JButton b1=new JButton("Convert");
        l2.setEditable(false);
        String []s={"C","F","K"};
        JComboBox<String> jj=new JComboBox<>(s);
        JComboBox<String> jj2=new JComboBox<>(s);
        ll.setBounds(20,30,75,30);
        l1.setBounds(95,30,75,30);
        jj.setBounds(185,30,50,30);

        ll2.setBounds(250,30,75,30);
        l2.setBounds(320,30,75,30);
        jj2.setBounds(410,30,50,30);
        b1.setBounds(200,100,100,30);

        b1.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double input = Double.parseDouble(l1.getText());
                    String from = jj.getSelectedItem().toString();
                    String to = jj2.getSelectedItem().toString();
                    double result = 0;

                    if (from.equals(to)) {
                        result = input;
                    } 
                    else if (from.equals("C") && to.equals("F")) {
                        result = (input * 9 / 5) + 32;
                    } 
                    else if (from.equals("F") && to.equals("C")) {
                        result = (input - 32) * 5 / 9;
                    } 
                    else if (from.equals("C") && to.equals("K")) {
                        result = input + 273.15;
                    } 
                    else if (from.equals("K") && to.equals("C")) {
                        result = input - 273.15;
                    } 
                    else if (from.equals("F") && to.equals("K")) {
                        result = (input - 32) * 5 / 9 + 273.15;
                    } 
                    else if (from.equals("K") && to.equals("F")) {
                        result = (input - 273.15) * 9 / 5 + 32;
                    }

                    l2.setText(String.format("%.2f", result));
                }
                catch(Exception A){
                    JOptionPane.showMessageDialog(b1,"ENTER NUMBER");
                }

                
            }
        });

        this.add(ll);
        this.add(ll2);
        this.add(l1);
        this.add(l2);
        this.add(jj);
        this.add(jj2);
        this.add(b1);
        this.setVisible(true);
        

        
    }
    
}
