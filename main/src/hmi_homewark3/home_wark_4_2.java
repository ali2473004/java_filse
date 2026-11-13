package hmi_homewark3;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.JSpinner;
import javax.swing.JFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class home_wark_4_2 extends JFrame {

public home_wark_4_2() {

    this.setTitle("JSpinner Demo");
    this.setSize(1000, 700);
    this.setResizable(false);
    this.setLocationRelativeTo(null);

    JPanel pan = new JPanel();
    pan.setLayout(null);
    pan.setBackground(new Color(245, 245, 245));
    pan.setPreferredSize(new Dimension(1000, 400));
    this.add(pan);

    Font font1 = new Font("Garamond", Font.ITALIC, 20);

    JSpinner spinner_hours = new JSpinner(
            new SpinnerNumberModel(1, 1, 12, 1));

    spinner_hours.setBounds(150, 100, 120, 35);
    pan.add(spinner_hours);


    JSpinner spinner_minutes = new JSpinner(
            new SpinnerNumberModel(0, 0, 59, 1));

    spinner_minutes.setBounds(300, 100, 120, 35);
    pan.add(spinner_minutes);


    JSpinner spinner_seconds = new JSpinner(
            new SpinnerNumberModel(0, 0, 59, 1));

    spinner_seconds.setBounds(450, 100, 120, 35);
    pan.add(spinner_seconds);


    String[] am_pm = {"AM", "PM"};

    JSpinner spinner_am_pm = new JSpinner(
            new javax.swing.SpinnerListModel(am_pm));

    spinner_am_pm.setBounds(600, 100, 100, 35);
    pan.add(spinner_am_pm);


    JButton display_time = new JButton("Display Time");
    display_time.setBounds(350, 200, 200, 40);
    pan.add(display_time);


    JTextField what_selected = new JTextField();
    what_selected.setBounds(250, 280, 400, 35);
    what_selected.setText("");
    pan.add(what_selected);


    display_time.addActionListener(new ActionListener() {

        public void actionPerformed(ActionEvent e) {

            what_selected.setText(
                    spinner_hours.getValue() + ":" +
                    String.format("%02d", spinner_minutes.getValue()) + ":" +
                    String.format("%02d", spinner_seconds.getValue()) + " " +
                    spinner_am_pm.getValue()
            );

        }

    });

}

}