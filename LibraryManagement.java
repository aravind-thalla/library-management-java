import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class LibraryManagement extends JFrame implements ActionListener {

    // Labels
    private JLabel label1, label2, label3, label4, label5, label6, label7;

    // Text Fields
    private JTextField textField1, textField2, textField3, textField4, textField5, textField6, textField7;

    // Buttons
    private JButton addButton, viewButton, editButton, deleteButton, clearButton, exitButton;

    // Panel
    private JPanel panel;

    // Data storage
    private ArrayList<String[]> books = new ArrayList<>();

    public LibraryManagement() {

        setTitle("Library Management System");
        setSize(800, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Font
        Font font = new Font("Arial", Font.PLAIN, 16);

        // Labels
        label1 = new JLabel("Book ID");
        label2 = new JLabel("Book Title");
        label3 = new JLabel("Author");
        label4 = new JLabel("Publisher");
        label5 = new JLabel("Year of Publication");
        label6 = new JLabel("ISBN");
        label7 = new JLabel("Number of Copies");

        // Apply font to labels
        label1.setFont(font);
        label2.setFont(font);
        label3.setFont(font);
        label4.setFont(font);
        label5.setFont(font);
        label6.setFont(font);
        label7.setFont(font);

        // Text Fields
        textField1 = new JTextField(10);
        textField2 = new JTextField(20);
        textField3 = new JTextField(20);
        textField4 = new JTextField(20);
        textField5 = new JTextField(10);
        textField6 = new JTextField(20);
        textField7 = new JTextField(10);

        // Apply font to text fields
        textField1.setFont(font);
        textField2.setFont(font);
        textField3.setFont(font);
        textField4.setFont(font);
        textField5.setFont(font);
        textField6.setFont(font);
        textField7.setFont(font);

        // Buttons
        addButton = new JButton("Add");
        viewButton = new JButton("View");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");
        exitButton = new JButton("Exit");

        // Apply font to buttons
        addButton.setFont(font);
        viewButton.setFont(font);
        editButton.setFont(font);
        deleteButton.setFont(font);
        clearButton.setFont(font);
        exitButton.setFont(font);

        // Action listeners
        addButton.addActionListener(this);
        viewButton.addActionListener(this);
        editButton.addActionListener(this);
        deleteButton.addActionListener(this);
        clearButton.addActionListener(this);
        exitButton.addActionListener(this);

        // Panel layout
        panel = new JPanel(new GridLayout(10, 2, 10, 10));

        panel.add(label1); panel.add(textField1);
        panel.add(label2); panel.add(textField2);
        panel.add(label3); panel.add(textField3);
        panel.add(label4); panel.add(textField4);
        panel.add(label5); panel.add(textField5);
        panel.add(label6); panel.add(textField6);
        panel.add(label7); panel.add(textField7);
        panel.add(addButton); panel.add(viewButton);
        panel.add(editButton); panel.add(deleteButton);
        panel.add(clearButton); panel.add(exitButton);

        add(panel);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Add
        if (e.getSource() == addButton) {
            String[] book = new String[7];
            book[0] = textField1.getText();
            book[1] = textField2.getText();
            book[2] = textField3.getText();
            book[3] = textField4.getText();
            book[4] = textField5.getText();
            book[5] = textField6.getText();
            book[6] = textField7.getText();

            books.add(book);
            JOptionPane.showMessageDialog(this, "Book added successfully");
            clearFields();
        }

        // View
        else if (e.getSource() == viewButton) {
            String[] columns = {
                "Book ID", "Title", "Author", "Publisher",
                "Year", "ISBN", "Copies"
            };

            Object[][] data = new Object[books.size()][7];

            for (int i = 0; i < books.size(); i++) {
                data[i] = books.get(i);
            }

            JTable table = new JTable(data, columns);
            table.setFont(new Font("Arial", Font.PLAIN, 14));
            table.setRowHeight(25);

            JFrame frame = new JFrame("View Books");
            frame.add(new JScrollPane(table));
            frame.setSize(900, 400);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }

        // Edit
        else if (e.getSource() == editButton) {
            String bookID = JOptionPane.showInputDialog(this, "Enter Book ID to Edit:");

            for (int i = 0; i < books.size(); i++) {
                if (books.get(i)[0].equals(bookID)) {

                    String[] book = new String[7];
                    book[0] = bookID;
                    book[1] = textField2.getText();
                    book[2] = textField3.getText();
                    book[3] = textField4.getText();
                    book[4] = textField5.getText();
                    book[5] = textField6.getText();
                    book[6] = textField7.getText();

                    books.set(i, book);
                    JOptionPane.showMessageDialog(this, "Book updated successfully");
                    clearFields();
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Book not found");
        }

        // Delete
        else if (e.getSource() == deleteButton) {
            String bookID = JOptionPane.showInputDialog(this, "Enter Book ID to Delete:");

            for (int i = 0; i < books.size(); i++) {
                if (books.get(i)[0].equals(bookID)) {
                    books.remove(i);
                    JOptionPane.showMessageDialog(this, "Book deleted successfully");
                    clearFields();
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Book not found");
        }

        // Clear
        else if (e.getSource() == clearButton) {
            clearFields();
        }

        // Exit
        else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }

    private void clearFields() {
        textField1.setText("");
        textField2.setText("");
        textField3.setText("");
        textField4.setText("");
        textField5.setText("");
        textField6.setText("");
        textField7.setText("");
    }

    public static void main(String[] args) {
        new LibraryManagement();
    }
}
