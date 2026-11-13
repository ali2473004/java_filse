package hmi_homewark3;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class home_wark_4_fenetre extends JFrame {

private static final Icon Ok = null;

public home_wark_4_fenetre() {

    this.setTitle("Jlist demo");
    this.setSize(1000, 700);
    this.setResizable(false);
    this.setLocationRelativeTo(null);

    JPanel pan = new JPanel();
    pan.setLayout(null);
    pan.setBackground(new Color(245, 245, 245));
    pan.setPreferredSize(new Dimension(1000, 400));
    this.add(pan);

    Font font1 = new Font("Garamond", Font.ITALIC, 20);

    JLabel select_language = new JLabel("Select Language");
    select_language.setBounds(200, 10, 250, 35);
    select_language.setForeground(Color.black);
    select_language.setFont(font1);
    pan.add(select_language);

    JLabel select_level = new JLabel("Select Level");
    select_level.setBounds(550, 10, 250, 35);
    select_level.setForeground(Color.black);
    select_level.setFont(font1);
    pan.add(select_level);

    String[] languages = {"Java", "C", "C++", "C Sharp", "VB"};

    JList language_list = new JList(languages);
    JScrollPane listScrollPane = new JScrollPane(language_list);
    listScrollPane.setBounds(200, 50, 250, 180);
    pan.add(listScrollPane);

    String[] levels = {"1", "2", "3", "4", "5",
                       "6", "7", "8", "9", "10"};

    JList level_list = new JList(levels);
    JScrollPane listScrollPane_levels = new JScrollPane(level_list);
    listScrollPane_levels.setBounds(550, 50, 250, 180);
    pan.add(listScrollPane_levels);

    JButton view_selected = new JButton("View Selected");
    view_selected.setBounds(400, 250, 200, 40);
    pan.add(view_selected);

    JLabel you_select = new JLabel("You Select :");
    you_select.setBounds(300, 320, 100, 35);
    you_select.setForeground(Color.black);
    pan.add(you_select);

    JTextField what_selected = new JTextField();
    what_selected.setBounds(400, 320, 300, 35);
    what_selected.setText("");
    pan.add(what_selected);

    view_selected.addActionListener(new ActionListener() {

        public void actionPerformed(ActionEvent e) {

            what_selected.setText(" " + language_list.getSelectedValuesList()
                    + " [" + level_list.getSelectedValuesList() + "]");

        }

    });

}

}