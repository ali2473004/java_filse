package hmi;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.UIManager;

public class Fenetre extends JFrame {

    private static final Icon Ok = null;

    public Fenetre() {

        // Increase the default font size of Swing components
        Font uiFont = new Font("Arial", Font.PLAIN, 20);

        UIManager.put("Label.font", uiFont);
        UIManager.put("Button.font", uiFont);
        UIManager.put("CheckBox.font", uiFont);
        UIManager.put("RadioButton.font", uiFont);
        UIManager.put("TextField.font", uiFont);
        UIManager.put("ComboBox.font", uiFont);
        UIManager.put("List.font", uiFont);
        UIManager.put("Slider.font", uiFont);
        UIManager.put("ProgressBar.font", uiFont);
        UIManager.put("Spinner.font", uiFont);
        UIManager.put("TabbedPane.font", uiFont);

        this.setTitle("Titre de la fenêtre ");
        this.setSize(1000, 700);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        JPanel pan = new JPanel();
        pan.setLayout(null);
        pan.setBackground(Color.black);
        pan.setPreferredSize(new Dimension(500, 500));

        Font font1 = new Font("Garamond", Font.ITALIC, 30);

        JLabel label = new JLabel();
        label.setFont(font1);
        label.setForeground(Color.white);
        label.setPreferredSize(new Dimension(300, 25));
        label.setText("Message");
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setBounds(300, 10, 1000, 35);
        pan.add(label);

        JTextField textfield = new JTextField(15);
        textfield.setText("Algeria");
        textfield.setHorizontalAlignment(JTextField.CENTER);
        textfield.setBounds(350, 60, 200, 40);
        pan.add(textfield);

        JButton bouton = new JButton("Ok");
        bouton.setPreferredSize(new Dimension(150, 50));
        bouton.setToolTipText("Click_OK");
        bouton.setBounds(600, 60, 180, 60);
        pan.add(bouton);

        JCheckBox checkBox = new JCheckBox("Cours");
        checkBox.setBounds(40, 60, 150, 40);
        pan.add(checkBox);

        JCheckBox checkBox1 = new JCheckBox("Red");
        checkBox1.setBounds(40, 60, 150, 40);
        checkBox1.setForeground(Color.red);

        JCheckBox checkBox2 = new JCheckBox("Blue");
        checkBox2.setBounds(40, 100, 150, 40);
        checkBox2.setForeground(Color.blue);

        JCheckBox checkBox3 = new JCheckBox("Gray");
        checkBox3.setBounds(40, 140, 150, 40);
        checkBox3.setForeground(Color.gray);

        checkBox1.setSelected(true);

        JPanel checkPanel = new JPanel();
        checkPanel.setLayout(new BoxLayout(checkPanel, BoxLayout.Y_AXIS));
        checkPanel.setBounds(200, 60, 150, 150);

        checkPanel.add(checkBox1);
        checkPanel.add(checkBox2);
        checkPanel.add(checkBox3);

        pan.add(checkPanel);

        checkBox.addItemListener(new ItemListener() {

            public void itemStateChanged(ItemEvent e) {

                if (checkBox.isSelected())
                    label.setText("Check Box is checked");
                else
                    label.setText("Check Box is not checked");

            }
        });

        JRadioButton radioButton = new JRadioButton(" Cours", true);
        radioButton.setBounds(400, 100, 150, 40);
        pan.add(radioButton);

        String[] items = { "java", "php", "c", "c++", "html" };

        JComboBox comboBox = new JComboBox(items);
        comboBox.setBounds(40, 220, 150, 40);
        pan.add(comboBox);

        String choix[] = {
                " Red", " Yellow", "Blue", " green", " White",
                " Black", " pink", " brown", " purple", " orange"
        };

        JList liste = new JList(choix);

        JScrollPane listScrollPane = new JScrollPane(liste);

        JButton viewSelected = new JButton("View Selected");

        JLabel totalSelected = new JLabel();
        totalSelected.setForeground(Color.red);

        JLabel selectedItems = new JLabel();

        viewSelected.setForeground(Color.red);

        listScrollPane.setBounds(600, 150, 180, 200);
        viewSelected.setBounds(200, 220, 180, 40);
        totalSelected.setBounds(200, 270, 400, 40);
        selectedItems.setBounds(200, 320, 500, 40);

        pan.add(listScrollPane);
        pan.add(viewSelected);
        pan.add(totalSelected);
        pan.add(selectedItems);

        viewSelected.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                totalSelected.setText("Total Selected: " + liste.getSelectedIndices().length);

                selectedItems.setText("Selected Items: " + liste.getSelectedValuesList());

            }
        });

        JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 20, 10);
        slider.setMinorTickSpacing(1);
        slider.setMajorTickSpacing(5);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true); //
        slider.setBounds(800, 80, 200, 50);
        pan.add(slider);

        JProgressBar pb = new JProgressBar();
        pb.setString("Please Wait");
        pb.setIndeterminate(true);
        pb.setStringPainted(true);
        pb.setBounds(35, 380, 140, 30);
        pan.add(pb);

        JPanel pan1 = new JPanel();
        JPanel pan2 = new JPanel();
        JPanel pan3 = new JPanel();
        JPanel pan4 = new JPanel();
        JPanel pan5 = new JPanel();

        pan1.setBackground(Color.white);
        pan2.setBackground(Color.cyan);
        pan3.setBackground(Color.yellow);
        pan4.setBackground(Color.green);
        pan4.setBackground(Color.green);
        pan5.setBackground(Color.red);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(0, 0, 500, 500);

        tabbedPane.addTab("Tab 1", pan1);
        tabbedPane.addTab("Tab 2", pan2);
        tabbedPane.addTab("Tab 3", pan3);
        tabbedPane.addTab("Tab 4", pan4);
        tabbedPane.addTab("Tab 5", pan5);
        
       
        pan.add(tabbedPane);
        JSpinner spinner = new JSpinner();

        JLabel label1 = new JLabel("Valeur: 0");

        spinner.setBounds(100, 40, 100, 30);
        label1.setBounds(100, 80, 100, 30);

        pan.add(spinner);
        pan.add(label1);

        spinner.addChangeListener(new ChangeListener() {

            public void stateChanged(ChangeEvent e) {

                label1.setText("Valeur: " + spinner.getValue());

            }
        });

        JPanel pan21 = new JPanel();
        pan21.setBackground(Color.blue);
        pan21.setPreferredSize(new Dimension(500, 500));

        JTextField textfield1 = new JTextField(10);
        textfield1.setPreferredSize(new Dimension(150, 50));
        textfield1.setForeground(Color.black);
        textfield1.setText("");
        pan21.add(textfield1);

        Font font2 = new Font("Garamond", Font.ITALIC, 30);

        JLabel label11 = new JLabel();
        label11.setFont(font2);
        label11.setForeground(Color.white);
        label11.setPreferredSize(new Dimension(20, 25));
        label11.setText("+");
        label11.setHorizontalAlignment(JLabel.CENTER);
        pan21.add(label11);

        JTextField textfield2 = new JTextField(10);
        textfield2.setPreferredSize(new Dimension(150, 50));
        textfield2.setText("");
        pan21.add(textfield2);

        JButton buu = new JButton("=");
        buu.setPreferredSize(new Dimension(150, 50));
        buu.setToolTipText("Click_OK");
        pan21.add(buu);

        JTextField textfield3 = new JTextField(10);
        textfield3.setPreferredSize(new Dimension(150, 50));
        textfield3.setText("");
        pan21.add(textfield3);

        buu.addActionListener(e -> {

            int number1 = Integer.parseInt(textfield1.getText());

            int number2 = Integer.parseInt(textfield2.getText());

            int result = number1 + number2;

            textfield3.setText(String.valueOf(result));

        });

        this.setLayout(new BorderLayout());

        this.add(pan, BorderLayout.NORTH);
        this.add(pan21, BorderLayout.SOUTH);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.setVisible(true);

    }

    public static void main(String[] A) {

        Fenetre fenetre = new Fenetre();

    }

}