package Book_Management;

public class main {

    public static void main(String[] args) {

        BookWindow bookWindow = new BookWindow();
        bookWindow.setVisible(false);

        MainWindow mainWindow = new MainWindow(bookWindow);
        mainWindow.setVisible(true);

    }
}
