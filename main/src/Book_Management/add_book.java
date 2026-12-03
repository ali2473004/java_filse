package Book_Management;


	import java.awt.Color;
	import java.awt.Font;

	import javax.swing.BorderFactory;
	import javax.swing.JButton;
	import javax.swing.JComboBox;
	import javax.swing.JFrame;
	import javax.swing.JLabel;
	import javax.swing.JPanel;
	import javax.swing.JTextField;
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import java.sql.SQLException;
	import javax.swing.JOptionPane;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class add_book extends JFrame {

	    public add_book() {

	        this.setTitle("Add Book");
	        this.setSize(500, 420);
	        this.setResizable(false);
	        this.setLocationRelativeTo(null);
	        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // closes only this window, not the whole app
    // chat wark to our colors preferense
	        Color cream = new Color(240, 232, 215);
	        Color brown = new Color(83, 55, 38);
	        Color lineColor = new Color(190, 185, 175);
	        Font labelFont = new Font("Arial", Font.BOLD, 15);
	        Font fieldFont = new Font("Arial", Font.PLAIN, 16);

	        JPanel pan = new JPanel();
	        pan.setLayout(null);
	        pan.setBackground(cream);

	        this.add(pan);

	        // Book ID
	        JLabel idLabel = new JLabel("Book ID");
	        idLabel.setBounds(40, 40, 120, 35);
	        idLabel.setFont(labelFont);
	        idLabel.setForeground(brown);
	        pan.add(idLabel);

	        JTextField idField = new JTextField();
	        idField.setBounds(170, 40, 280, 35);
	        idField.setFont(fieldFont);
	        idField.setBorder(BorderFactory.createLineBorder(lineColor, 1));
	        pan.add(idField);

	        // Name of the book
	        JLabel nameLabel = new JLabel("Book Name");
	        nameLabel.setBounds(40, 100, 120, 35);
	        nameLabel.setFont(labelFont);
	        nameLabel.setForeground(brown);
	        pan.add(nameLabel);

	        JTextField nameField = new JTextField();
	        nameField.setBounds(170, 100, 280, 35);
	        nameField.setFont(fieldFont);
	        nameField.setBorder(BorderFactory.createLineBorder(lineColor, 1));
	        pan.add(nameField);

	        // Genre (a list the user chooses from)
	        JLabel genreLabel = new JLabel("Genre");
	        genreLabel.setBounds(40, 160, 120, 35);
	        genreLabel.setFont(labelFont);
	        genreLabel.setForeground(brown);
	        pan.add(genreLabel);

	        String[] genres = {"Horror", "Fantasy", "Romance", "Mystery", "Science Fiction", "Adventure", "History", "Biography"};
	        JComboBox genreBox = new JComboBox(genres);
	        genreBox.setBounds(170, 160, 280, 35);
	        genreBox.setFont(fieldFont);
	        pan.add(genreBox);

	        // Date (same idea as the search bar: hint text that the user replaces)
	        JLabel dateLabel = new JLabel("Date");
	        dateLabel.setBounds(40, 220, 120, 35);
	        dateLabel.setFont(labelFont);
	        dateLabel.setForeground(brown);
	        pan.add(dateLabel);

	        JTextField dateField = new JTextField("YYYY-MM-DD");
	        dateField.setBounds(170, 220, 280, 35);
	        dateField.setFont(fieldFont);
	        dateField.setBorder(BorderFactory.createLineBorder(lineColor, 1));
	        pan.add(dateField);

	        // Buttons
	        JButton addButton = new JButton("Add Book");
	        addButton.setBounds(90, 310, 150, 40);
	        addButton.setBackground(brown);
	        addButton.setForeground(Color.WHITE);
	        addButton.setFont(new Font("Arial", Font.BOLD, 15));
	        addButton.setFocusPainted(false);
	        addButton.setBorderPainted(false);
	        addButton.setOpaque(true);
	        pan.add(addButton);
	        
	        
	        String url = "jdbc:mysql://localhost:3306/Books";
	        String user = "root";
	        String password = "1234";

	        addButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {

	                // 1. Read what the user wrote
	                String id = idField.getText();
	                String name = nameField.getText();
	                String genre = genreBox.getSelectedItem().toString();
	                String date = dateField.getText();

	                // 2. Make sure nothing important is empty
	                if (id.isEmpty() || name.isEmpty()) {
	                    JOptionPane.showMessageDialog(null, "Please fill all the fields");
	                    return;
	                }

	                // 3. Save it in the database
	                try {
	                    Connection connection = DriverManager.getConnection(url, user, password);

	                    String sql = "INSERT INTO book (id_book, Title, Category, Publication_Year) VALUES (?, ?, ?, ?)";
	                    PreparedStatement statement = connection.prepareStatement(sql);

	                    statement.setString(1, id);
	                    statement.setString(2, name);
	                    statement.setString(3, genre);
	                    statement.setString(4, date);

	                    statement.executeUpdate();

	                    connection.close();
	                    dispose();   // close the form after adding

	                } catch (SQLException ex) {
	                	 JOptionPane.showMessageDialog(null, ex.getMessage());
	                	    ex.printStackTrace();
	                }
	            }
	        });
	        

	        JButton cancelButton = new JButton("Cancel");
	        cancelButton.setBounds(260, 310, 150, 40);
	        cancelButton.setBackground(brown);
	        cancelButton.setForeground(Color.WHITE);
	        cancelButton.setFont(new Font("Arial", Font.BOLD, 15));
	        cancelButton.setFocusPainted(false);
	        cancelButton.setBorderPainted(false);
	        cancelButton.setOpaque(true);
	        pan.add(cancelButton);

	        // Cancel closes this window
	        cancelButton.addActionListener(e -> this.dispose());

	    }

	}

