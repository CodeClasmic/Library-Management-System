import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;
import data.DummyStore;

public class IssueReturnWindow extends JFrame {
    private JComboBox<String> studentBox;
    private JComboBox<String> bookBox;
    private DefaultTableModel issuedTableModel;

    public IssueReturnWindow() {
        super("🔄 Issue / Return Books");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));
        ((JPanel)getContentPane()).setBorder(new EmptyBorder(12, 12, 12, 12));

        // ---- Top Panel (Selections + Buttons) ----
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        row1.add(new JLabel("Student:"));
        studentBox = new JComboBox<>(DummyStore.students().toArray(new String[0]));
        studentBox.setPreferredSize(new Dimension(200, 28));
        row1.add(studentBox);

        row1.add(new JLabel("Book:"));
        bookBox = new JComboBox<>(DummyStore.books().toArray(new String[0]));
        bookBox.setPreferredSize(new Dimension(200, 28));
        row1.add(bookBox);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JButton btnIssue = new JButton("➕ Issue Book");
        JButton btnReturn = new JButton("↩ Return Book");
        row2.add(btnIssue);
        row2.add(btnReturn);

        btnIssue.addActionListener(e -> issueBook());
        btnReturn.addActionListener(e -> returnBook());

        topPanel.add(row1);
        topPanel.add(row2);

        // ---- Issued Books Table ----
        String[] cols = {"Book Title", "Times Issued"};
        issuedTableModel = new DefaultTableModel(cols, 0);
        JTable issuedTable = new JTable(issuedTableModel);
        issuedTable.setRowHeight(28);

        JScrollPane scrollPane = new JScrollPane(issuedTable);

        // ---- Layout ----
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        loadIssuedBooks();
    }

    private void loadIssuedBooks() {
        issuedTableModel.setRowCount(0);
        for (Map.Entry<String, Integer> entry : DummyStore.issued().entrySet()) {
            issuedTableModel.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }
    }

    private void issueBook() {
        String student = (String) studentBox.getSelectedItem();
        String book = (String) bookBox.getSelectedItem();

        if (student == null || book == null) {
            JOptionPane.showMessageDialog(this, "Please select both a student and a book.");
            return;
        }

        // simulate: increase issued count
        DummyStore.issued().put(book, DummyStore.issued().getOrDefault(book, 0) + 1);

        JOptionPane.showMessageDialog(this,
                student + " issued \"" + book + "\"");

        loadIssuedBooks();
    }

    private void returnBook() {
        String book = (String) bookBox.getSelectedItem();
        if (book == null || !DummyStore.issued().containsKey(book)) {
            JOptionPane.showMessageDialog(this, "This book is not currently issued.");
            return;
        }

        int count = DummyStore.issued().get(book);
        if (count > 1) {
            DummyStore.issued().put(book, count - 1);
        } else {
            DummyStore.issued().remove(book);
        }

        JOptionPane.showMessageDialog(this, "Returned \"" + book + "\"");
        loadIssuedBooks();
    }
}
