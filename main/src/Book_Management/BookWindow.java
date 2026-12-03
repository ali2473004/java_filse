package Book_Management;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookWindow extends JFrame {

    public BookWindow() {

        this.setTitle("Books");
        this.setSize(1000, 700);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        JPanel pan = new JPanel();
        pan.setLayout(null);
        pan.setBackground(new Color(245, 245, 245));
        pan.setPreferredSize(new Dimension(1000, 400));

        this.add(pan);

        // Search bar
        JTextField search = new JTextField("Search books...");
        search.setBounds(50, 40, 650, 40);
        search.setFont(new Font("Arial", Font.PLAIN, 16));
        // 5atietna
        search.setBorder(BorderFactory.createLineBorder(new Color(190, 185, 175), 1));

        pan.add(search);

        // Add Book button
        JButton addBook = new JButton("Add Book") 
        
        {
            // Swing has no built-in rounded button, so these 3 lines are the minimum needed:
            // draw a rounded brown rectangle first, then let the button draw its text on top.
            protected void paintComponent(Graphics g) {
                g.setColor(new Color(83, 55, 38));
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // 20 = how round the corners are
                super.paintComponent(g);
            }
        };

        addBook.setBounds(730, 40, 180, 40);
        addBook.setForeground(Color.WHITE);
        addBook.setFont(new Font("Arial", Font.BOLD, 15));
        addBook.setFocusPainted(false);
        addBook.setBorderPainted(false);
        addBook.setContentAreaFilled(false); // stops the default square gray background

        pan.add(addBook);
        addBook.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	add_book window = new add_book();
                window.setVisible(true);
            }
        });

        Font font1 = new Font("Garamond", Font.ITALIC, 20);

        String url = "jdbc:mysql://localhost:3306/Books";
        String user = "root";
        String password = "l code ta3ek amou7med ";

        Connection connection = null;

        // chat wark to retrive info from sql
        try {

            connection = DriverManager.getConnection(url, user, password);

            System.out.println("Connection successful!");

            DefaultListModel model = new DefaultListModel();

            String sql = "SELECT title, category FROM book";

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                String title = result.getString("title");
                String category = result.getString("category");

                model.addElement(title + " - " + category);

            }

            JList list = new JList(model);

            list.setBackground(new Color(225, 222, 214));
            list.setForeground(new Color(65, 55, 45));
            list.setFont(new Font("Garamond", Font.PLAIN, 18));

            JScrollPane scrollPane = new JScrollPane(list);
            scrollPane.setBorder(null);
            scrollPane.setBounds(50, 110, 860, 500);

            pan.add(scrollPane);

            connection.close();

        } catch (SQLException e) {

            System.out.println("Connection failed!");
            e.printStackTrace();

        }

    }

}
