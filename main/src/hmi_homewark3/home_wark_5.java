package hmi_homewark3;

import java.awt.Image;
import java.net.URL;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JPopupMenu;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JFrame;
import javax.swing.JSlider;

public class home_wark_5 extends JFrame {
	public home_wark_5() {

	    this.setTitle("Jŧabelpan demou");
	    this.setSize(1000, 700);
	    this.setResizable(false);
	    this.setLocationRelativeTo(null);

	    JPanel pan = new JPanel();
	    pan.setLayout(null);
	    pan.setBackground(new Color(245, 245, 245));
	    pan.setPreferredSize(new Dimension(1000, 400));
	    this.add(pan);

	    Font font1 = new Font("Garamond", Font.ITALIC, 20);
	    JPanel pan1 = new JPanel();
	    JPanel pan2 = new JPanel();
	    JPanel pan3 = new JPanel();
	    JPanel pan4 = new JPanel();
	    JPanel pan5 = new JPanel();
	    pan1.setBackground(Color.white);
	    pan1.setBackground(Color.white);
	    pan1.setLayout(null);
	    pan2.setBackground(Color.cyan);
	    pan3.setBackground(Color.yellow);
	    pan4.setBackground(Color.green);
	    pan5.setBackground(Color.red);

	    JTabbedPane tabbedPane = new JTabbedPane();
	    tabbedPane.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
	    ImageIcon icon = new ImageIcon("icon.png");
	    tabbedPane.setBounds(0, 0, 980, 640);
	    tabbedPane.addTab("home_wark_5.2",icon, pan1);
	    
	    JLabel passLabel = new JLabel("Password");
	    passLabel.setFont(font1);
	    passLabel.setBounds(40, 40, 100, 40);
	    pan1.add(passLabel);
 
	    // Password field (shows dots instead of characters)
	    JPasswordField passField = new JPasswordField();
	    passField.setBounds(160, 40, 210, 40);
	    pan1.add(passField);
 
	    // Label before the progress bar
	    JLabel strengthLabel = new JLabel("Strength");
	    strengthLabel.setFont(font1);
	    strengthLabel.setBounds(40, 110, 100, 30);
	    pan1.add(strengthLabel);
 
	    // Progress bar under the password field: minimum 0, maximum 10
	    JProgressBar bar = new JProgressBar(0, 10);
	    bar.setBounds(160, 112, 210, 26);
	    bar.setValue(0);
	    bar.setForeground(Color.red);
	    pan1.add(bar);
	    passField.addKeyListener(new KeyListener() {
	        public void keyTyped(KeyEvent e) { }
	        public void keyPressed(KeyEvent e) { }
	        public void keyReleased(KeyEvent e) {
	            bar.setValue(passField.getPassword().length);
	        }
	    });
	    
	    
	    
	    tabbedPane.addTab("Tab 2", pan2);
	    JButton btn1 = new JButton("Display Plain Dialog");
	    JButton btn2 = new JButton("Display Information Dialog");
	    JButton btn3 = new JButton("Display Warning Dialog");
	    JButton btn4 = new JButton("Display Error Dialog");
	    JButton btn5 = new JButton("Display Question Dialog");
	    JButton btn6 = new JButton("sisplay");
	    btn1.setBounds(95, 10, 200, 30);
	    btn2.setBounds(95, 50, 200, 30);
	    btn3.setBounds(95, 90, 200, 30);
	    btn4.setBounds(95, 130, 200, 30);
	    btn5.setBounds(95, 170, 200, 30);
	    btn6.setBounds(95, 210, 200, 30);
	    pan2.add(btn1);
	    pan2.add(btn2);
	    pan2.add(btn3);
	    pan2.add(btn4);
	    pan2.add(btn5);
	    pan2.add(btn6);
	    
	    btn1.addActionListener(new ActionListener() {
	    public void actionPerformed(ActionEvent e) {
	    JOptionPane.showMessageDialog(pan, "This is a plain message", "Plain Message", JOptionPane.PLAIN_MESSAGE);
	   
	    }
	    });
	    btn2.addActionListener(new ActionListener() {
	    public void actionPerformed(ActionEvent e) {
	    JOptionPane.showMessageDialog(pan, "This is an information message",
	    "Information Message", JOptionPane.INFORMATION_MESSAGE);
	    }
	    });
	    btn3.addActionListener(new ActionListener() {
	    public void actionPerformed(ActionEvent e) {
	    JOptionPane.showMessageDialog(pan, "This is a warning message", "Warning Message",
	    JOptionPane.WARNING_MESSAGE);
	    }
	    });
	    btn4.addActionListener(new ActionListener() {
	    public void actionPerformed(ActionEvent e) {
	    JOptionPane.showMessageDialog(pan, "This is an error message", "Error Message",
	    JOptionPane.ERROR_MESSAGE);
	    }
	    });
	    btn5.addActionListener(new ActionListener() {
	    public void actionPerformed(ActionEvent e) {
	    JOptionPane.showMessageDialog(pan, "This is a question message", "Question Message",
	    JOptionPane.QUESTION_MESSAGE);
	    }
	    });
	    btn6.addActionListener(new ActionListener() {
	    	 public void actionPerformed(ActionEvent e) {
	    		 JFileChooser chooser = new JFileChooser();
	    		    int returnedValue = chooser.showOpenDialog(null);
	    		    if(returnedValue == JFileChooser.APPROVE_OPTION)
	    		    {
	    		    }
	    		    
	    		 
	    	 }
	    });
	    
	    JTextArea textArea = new JTextArea("aaaaaaaaaaaaaaaa");
	    JScrollPane textAreaScroller = new JScrollPane(textArea);

	    pan2.add(textAreaScroller);

	    JPopupMenu popupMenu = new JPopupMenu();

	    JMenuItem cut = new JMenuItem("Cut");
	    JMenuItem copy = new JMenuItem("Copy");
	    JMenuItem paste = new JMenuItem("Paste");
	    JMenuItem selectAll = new JMenuItem("Select All");

	    popupMenu.add(cut);
	    popupMenu.add(copy);
	    popupMenu.add(paste);
	    popupMenu.addSeparator();
	    popupMenu.add(selectAll);

	    cut.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            textArea.cut();
	        }
	    });

	    copy.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            textArea.copy();
	        }
	    });

	    paste.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            textArea.paste();
	        }
	    });

	    selectAll.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            textArea.selectAll();
	        }
	    });

	    textArea.addMouseListener(new MouseAdapter(){
	        public void mouseClicked(MouseEvent e) {
	            if(SwingUtilities.isRightMouseButton(e))
	                popupMenu.show(textArea, e.getX(), e.getY());
	        }
	    });
	    tabbedPane.addTab("Tab 3", pan3);


	    JTextPane textArea_home = new JTextPane();
	    pan3.setLayout(new BorderLayout());

	    JTextPane textArea_home1 = new JTextPane();
	    textArea_home1.setText("This is a longer text so you can clearly see the alignment change. "
	            + "Right click and choose Left, Center, Right or Full to test it. "
	            + "Full only becomes visible when the text wraps over several lines.");

	    JScrollPane textAreaScroller_home = new JScrollPane(textArea_home1);
	    pan3.add(textAreaScroller_home, BorderLayout.CENTER);


	    JPopupMenu popupMenu_home = new JPopupMenu();

	    JMenuItem left = new JMenuItem("Left", loadIcon("left.png"));
	    JMenuItem center = new JMenuItem("Center", loadIcon("center.png"));
	    JMenuItem right = new JMenuItem("Right", loadIcon("right.png"));
	    JMenuItem full = new JMenuItem("Full", loadIcon("full.png"));


	    JMenu settings = new JMenu("Settings");


	    JMenuItem copy_home = new JMenuItem("Copy");
	    JMenuItem paste_home = new JMenuItem("Paste");
	    JMenuItem selectAll_home = new JMenuItem("Select All");
	    JMenuItem delete = new JMenuItem("Delete");


	    popupMenu_home.add(left);
	    popupMenu_home.add(center);
	    popupMenu_home.add(right);
	    popupMenu_home.add(full);

	    popupMenu_home.addSeparator();

	    settings.add(copy_home);
	    settings.add(paste_home);
	    settings.add(selectAll_home);
	    settings.add(delete);

	    popupMenu_home.add(settings);


	    left.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            SimpleAttributeSet align = new SimpleAttributeSet();
	            StyleConstants.setAlignment(align, StyleConstants.ALIGN_LEFT);
	            textArea_home1.getStyledDocument().setParagraphAttributes(
	                0, textArea_home1.getDocument().getLength(), align, false
	            );
	        }
	    });


	    center.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            SimpleAttributeSet align = new SimpleAttributeSet();
	            StyleConstants.setAlignment(align, StyleConstants.ALIGN_CENTER);
	            textArea_home1.getStyledDocument().setParagraphAttributes(
	                0, textArea_home1.getDocument().getLength(), align, false
	            );
	        }
	    });


	    right.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            SimpleAttributeSet align = new SimpleAttributeSet();
	            StyleConstants.setAlignment(align, StyleConstants.ALIGN_RIGHT);
	            textArea_home1.getStyledDocument().setParagraphAttributes(
	                0, textArea_home1.getDocument().getLength(), align, false
	            );
	        }
	    });


	    full.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            SimpleAttributeSet align = new SimpleAttributeSet();
	            StyleConstants.setAlignment(align, StyleConstants.ALIGN_JUSTIFIED);
	            textArea_home1.getStyledDocument().setParagraphAttributes(
	                0, textArea_home1.getDocument().getLength(), align, false
	            );
	        }
	    });


	    copy_home.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            textArea_home1.copy();
	        }
	    });


	    paste_home.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            textArea_home1.paste();
	        }
	    });


	    selectAll_home.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            textArea_home1.selectAll();
	        }
	    });


	    delete.addActionListener(new ActionListener(){
	        public void actionPerformed(ActionEvent e) {
	            textArea_home1.replaceSelection("");
	        }
	    });


	    textArea_home1.addMouseListener(new MouseAdapter(){
	        public void mouseClicked(MouseEvent e) {
	            if(SwingUtilities.isRightMouseButton(e))
	                popupMenu_home.show(textArea_home1, e.getX(), e.getY());
	        }
	    });
	    
	    
	    tabbedPane.addTab("Tab 4", pan4);
	 
	    pan4.setLayout(new BorderLayout());

	    JSplitPane splitPane = new JSplitPane(
	        JSplitPane.HORIZONTAL_SPLIT,
	        new JLabel("IHM"),
	        new JButton("Interface")
	    );

	    splitPane.setDividerLocation(130);
	    splitPane.setDividerSize(9);
	    splitPane.setOneTouchExpandable(true);

	    pan4.add(splitPane, BorderLayout.CENTER);
	    
	    tabbedPane.addTab("Tab 5", pan5);

	    pan5.setLayout(new BorderLayout());

	    JMenuBar menuBar = new JMenuBar();
        
	    JMenu mnuFile = new JMenu("File");
	    mnuFile.setMnemonic('F');
	    JMenu mnuedit = new JMenu("Edit");
	    mnuedit.setMnemonic('E');

	    JMenuItem mnuNewFile = new JMenuItem("New File");
	    mnuNewFile.setIcon(new ImageIcon("new_file.png"));
	    mnuNewFile.setMnemonic('N');
	    mnuNewFile.setAccelerator(KeyStroke.getKeyStroke(
	        KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK));

	    mnuFile.add(mnuNewFile);
	    mnuFile.addSeparator();

	    JMenuItem mnuOpenFile = new JMenuItem("Open File ...");
	    mnuOpenFile.setIcon(new ImageIcon("icons/open.png"));
	    mnuOpenFile.setMnemonic('O');
	    mnuOpenFile.setAccelerator(KeyStroke.getKeyStroke(
	        KeyEvent.VK_O, KeyEvent.CTRL_DOWN_MASK));

	    mnuFile.add(mnuOpenFile);

	    JMenuItem mnuSaveFile = new JMenuItem("Save File ...");
	    mnuSaveFile.setIcon(new ImageIcon("icons/save.png"));
	    mnuSaveFile.setMnemonic('S');
	    mnuSaveFile.setAccelerator(KeyStroke.getKeyStroke(
	        KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));

	    mnuFile.add(mnuSaveFile);

	    JMenuItem mnuSaveFileAs = new JMenuItem("Save File As ...");
	    mnuSaveFileAs.setIcon(new ImageIcon("icons/save_as.png"));
	    mnuSaveFileAs.setMnemonic('A');

	    mnuFile.add(mnuSaveFileAs);
	    mnuFile.addSeparator();

	    JMenuItem mnuExit = new JMenuItem("Exit");
	    mnuExit.setIcon(new ImageIcon("icons/exit.png"));
	    mnuExit.setMnemonic('X');
	    mnuExit.setAccelerator(KeyStroke.getKeyStroke(
	        KeyEvent.VK_F4, KeyEvent.ALT_DOWN_MASK));

	    mnuFile.add(mnuExit);

	    menuBar.add(mnuFile);
	    menuBar.add(mnuedit);

	    pan5.add(menuBar, BorderLayout.NORTH);
	    JToolBar toolBar = new JToolBar();

	    JButton btnNew = new JButton("new");
	    btnNew.setToolTipText("New File (CTRL+N)");
	    toolBar.add(btnNew);

	    JButton btnSave = new JButton(new ImageIcon("icons/save.png"));
	    btnSave.setToolTipText("Save (CTRL+S)");
	    toolBar.add(btnSave);

	    JButton btnSaveAs = new JButton(new ImageIcon("icons/save_as.png"));
	    btnSaveAs.setToolTipText("Save As...");
	    toolBar.add(btnSaveAs);

	    toolBar.addSeparator();

	    JButton btnCopy = new JButton(new ImageIcon("icons/copy.png"));
	    btnCopy.setToolTipText("Copy (CTRL+C)");
	    toolBar.add(btnCopy);

	    JButton btnCut = new JButton(new ImageIcon("icons/cut.png"));
	    btnCut.setToolTipText("Cut (CTRL+X)");
	    toolBar.add(btnCut);

	    JButton btnPaste = new JButton(new ImageIcon("icons/paste.png"));
	    btnPaste.setToolTipText("Paste (CTRL+V)");
	    toolBar.add(btnPaste);

	    toolBar.addSeparator();

	    JButton btnExit = new JButton(new ImageIcon("icons/exit.png"));
	    btnExit.setToolTipText("Exit (ALT+F4)");
	    toolBar.add(btnExit);

	    JPanel toolbarPanel = new JPanel(new BorderLayout());
	    toolbarPanel.add(toolBar, BorderLayout.NORTH);
	    pan5.add(toolbarPanel, BorderLayout.CENTER);
	    
	    pan.add(tabbedPane);
	

	   
	    
	    
	    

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