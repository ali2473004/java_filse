
package hmi;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Fenetre extends JFrame {
    private static final Icon Ok = null;

    public Fenetre()
    {
        this.setTitle("Titre de la fenêtre ");
        this.setSize(700, 400);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        JPanel pan = new JPanel();
        pan.setBackground(Color.black);
        pan.setPreferredSize(new Dimension(700, 180));

    
        Font font1 = new Font("Garamond", Font.ITALIC, 20);
        JLabel label = new JLabel();
        label.setFont(font1);
        label.setForeground(Color.white);
        label.setPreferredSize(new Dimension(150, 25));
        label.setText("Message");
        label.setHorizontalAlignment(JLabel.CENTER);

        pan.add(label);

        JTextField textfield = new JTextField(15);
        textfield.setText("Algeria");
        textfield.setHorizontalAlignment(JTextField.CENTER);
        pan.add(textfield);

        JButton bouton = new JButton("Ok");
        bouton.setPreferredSize(new Dimension(150, 50));
        bouton.setToolTipText("Click_OK");
        pan.add(bouton);
         
        JPanel pan2 = new JPanel();
        pan2.setBackground(Color.blue);
        pan2.setPreferredSize(new Dimension(700, 180));

        JTextField textfield1 = new JTextField(10);
        textfield1.setPreferredSize(new Dimension(150, 50));
        textfield1.setForeground(Color.black);
        textfield1.setText("");
        pan2.add(textfield1);
        
        
        Font font2=new Font("Garamond", Font.ITALIC, 20);
        JLabel label1=new JLabel();
        label1.setFont(font2);
        label1.setForeground(Color.white);
        label1.setPreferredSize(new Dimension(20, 25));
        label1.setText("+");
        label1.setHorizontalAlignment(JLabel.CENTER);
        pan2.add(label1);
       
        
        JTextField textfield2 = new JTextField(10);
        textfield2.setPreferredSize(new Dimension(150, 50));
        textfield2.setText("");
        pan2.add(textfield2);
        
        JButton buu = new JButton("=");
        buu.setPreferredSize(new Dimension(150, 50));
        buu.setToolTipText("Click_OK");
        pan2.add(buu);
        
        JTextField textfield3 = new JTextField(10);
        textfield3.setPreferredSize(new Dimension(150, 50));
        textfield3.setText("");
        pan2.add(textfield3);
      
        buu.addActionListener(e -> {
            int number1 = Integer.parseInt(textfield1.getText());
            int number2 = Integer.parseInt(textfield2.getText());

            int result = number1 + number2;

            textfield3.setText(String.valueOf(result));
        });
       

        this.setLayout(new BorderLayout());

        this.add(pan, BorderLayout.NORTH);
        this.add(pan2, BorderLayout.SOUTH);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public static void main(String[] A)
    {
        Fenetre fenetre = new Fenetre();
    }
}