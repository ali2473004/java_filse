package hmi_homewark3;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JFrame;
import javax.swing.JSlider;


public class homewark_3_gride_of_meter_to_cm extends JFrame {

    private static final Icon Ok = null;

    JComboBox mejerments_combobox;
    JComboBox similarities_combobox;


    public homewark_3_gride_of_meter_to_cm() {

        this.setTitle("convertisuer");
        this.setSize(1000, 700);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        JPanel pan = new JPanel();
        pan.setLayout(null);
        pan.setBackground(new Color(245, 245, 245));
        pan.setPreferredSize(new Dimension(1000, 400));
        this.add(pan);

        Font font1 = new Font("Garamond", Font.ITALIC, 20);

        JLabel label = new JLabel();
        label.setFont(font1);
        label.setForeground(Color.black);
        label.setPreferredSize(new Dimension(300, 25));
        label.setText("Message");
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setBounds(300, 10, 400, 35);
        pan.add(label);

        JRadioButton Devise = new JRadioButton("devise", true);
        Devise.setBounds(300, 100, 150, 40);
        Devise.setBackground(new Color(245, 245, 245));

        JRadioButton Mesures = new JRadioButton("mesures", true);
        Mesures.setBounds(450, 100, 150, 40);
        Mesures.setBackground(new Color(245, 245, 245));

        JRadioButton Codage = new JRadioButton("Codage", true);
        Codage.setBounds(600, 100, 150, 40);
        Codage.setBackground(new Color(245, 245, 245));

        pan.add(Devise);
        pan.add(Mesures);
        pan.add(Codage);

        JSlider slide = new JSlider(0, 100, 50);
        slide.setBounds(350, 150, 300, 40);
        slide.setBackground(new Color(245, 245, 245));
        pan.add(slide);

        JLabel De = new JLabel();
        De.setBounds(300, 200, 40, 35);
        De.setText("De");
        pan.add(De);

        JTextField textfield1 = new JTextField(10);
        textfield1.setBounds(340, 200, 150, 35);
        textfield1.setForeground(Color.black);
        textfield1.setText("");
        pan.add(textfield1);

        JLabel A = new JLabel();
        A.setBounds(520, 200, 40, 35);
        A.setText("A");
        pan.add(A);

        JTextField textfield2 = new JTextField(10);
        textfield2.setBounds(560, 200, 150, 35);
        textfield2.setForeground(Color.black);
        textfield2.setText("");
        pan.add(textfield2);

        String[] mejerments = {
            "Meter", "Kilogram", "Liter", "Second"
        };

        mejerments_combobox = new JComboBox(mejerments);
        mejerments_combobox.setBounds(340, 240, 150, 35);
        pan.add(mejerments_combobox);

        String[] similarities = {
            "Centimeter", "Gram", "Milliliter", "Millisecond"
        };

        similarities_combobox = new JComboBox(similarities);
        similarities_combobox.setBounds(560, 240, 150, 35);
        pan.add(similarities_combobox);

        JButton Quit_button = new JButton("Quit");
        Quit_button.setBounds(600, 300, 120, 40);
        pan.add(Quit_button);

        JButton Convert_button = new JButton("Convert");
        Convert_button.setBounds(740, 300, 120, 40);
        pan.add(Convert_button);

        Convert_button.addActionListener(e -> {

            int number1 = Integer.parseInt(textfield1.getText());
            int resulte = number1 * 1000;
            textfield2.setText(String.valueOf(resulte));

        });


        mejerments_combobox.addActionListener(e -> {
            convert_units((String) mejerments_combobox.getSelectedItem());
        });

        similarities_combobox.addActionListener(e -> {
            convert_units((String) similarities_combobox.getSelectedItem());
        });

    }


    public void convert_units(String selected) {

        if (selected.equals("Meter")) {
            similarities_combobox.setSelectedItem("Centimeter");
        }
        else if (selected.equals("Kilogram")) {
            similarities_combobox.setSelectedItem("Gram");
        }
        else if (selected.equals("Liter")) {
            similarities_combobox.setSelectedItem("Milliliter");
        }
        else if (selected.equals("Second")) {
            similarities_combobox.setSelectedItem("Millisecond");
        }
        else if (selected.equals("Centimeter")) {
            mejerments_combobox.setSelectedItem("Meter");
        }
        else if (selected.equals("Gram")) {
            mejerments_combobox.setSelectedItem("Kilogram");
        }
        else if (selected.equals("Milliliter")) {
            mejerments_combobox.setSelectedItem("Liter");
        }
        else if (selected.equals("Millisecond")) {
            mejerments_combobox.setSelectedItem("Second");
        }

    }


    public static void main(String[] A) {

        homewark_3_gride_of_meter_to_cm fenetre_2 =
                new homewark_3_gride_of_meter_to_cm();

        fenetre_2.setVisible(true);

    }

}