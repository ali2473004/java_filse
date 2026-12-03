package Book_Management;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

public class MainWindow extends JFrame {
	public MainWindow(BookWindow bookWindow) {

	    this.setTitle("Book Management");
	    this.setSize(1000, 700);
	    this.setResizable(false);
	    this.setLocationRelativeTo(null);

	    JPanel pan = new JPanel();
	    pan.setLayout(null);
	    pan.setBackground(new Color(245, 245, 245));
	    pan.setPreferredSize(new Dimension(1000, 400));
	    this.add(pan);

	    Font font1 = new Font("Garamond", Font.ITALIC, 20);
	     
        JMenuBar menuBar = new JMenuBar();
        
	    JMenu mnubar = new JMenu("Management");
	    JMenuItem book = new JMenuItem("Book");
	    //book.setIcon(new ImageIcon("new_file.png"));
	    book.setMnemonic('B');
	    book.setAccelerator(KeyStroke.getKeyStroke(
	        KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK));
	    JMenuItem Quit = new JMenuItem("Quit");
	    //book.setIcon(new ImageIcon("new_file.png"));
	    Quit.setMnemonic('Q');
	    Quit.setAccelerator(KeyStroke.getKeyStroke(
	        KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK));

	    mnubar.add(book);
	    mnubar.add(Quit);
	    menuBar.add(mnubar);

	    this.setJMenuBar(menuBar); 
	    
	    book.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	        	   MainWindow.this.setVisible(false);
	               bookWindow.setVisible(true);
	        	
	        }
	    });


	
	
	
	}
	private ImageIcon loadIcon(String fileName) {
	    URL url = getClass().getResource(fileName);
	    if (url == null) {
	        return null;
	    }
	    Image scaled = new ImageIcon(url).getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
	    return new ImageIcon(scaled);
	}
}
