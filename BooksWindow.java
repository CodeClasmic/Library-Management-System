import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import data.*;
import java.util.stream.Collectors;

public class BooksWindow extends JFrame {
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;

    public BooksWindow() {
        super("📚 Manage Books");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));
        ((JPanel)getContentPane()).setBorder(new EmptyBorder(12, 12, 12, 12));

        // ---- Top Panel (Search + Buttons) ----
        JPanel topPanel = new JPanel(new BorderLayout(10, 0));

        searchField = new JTextField();
        JButton btnSearch = new JButton("🔍 Search");
        btnSearch.addActionListener(e -> filterBooks());
        JButton btnReset = new JButton("Reset");
        btnReset.addActionListener(e -> loadBooks(DummyStore.books()));

        JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(btnSearch, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAdd = new JButton("➕ Add Book");
        JButton btnRemove = new JButton("❌ Remove Selected");

        btnAdd.addActionListener(e -> addBook());
        btnRemove.addActionListener(e -> removeBook());

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRemove);

        topPanel.add(searchPanel, BorderLayout.CENTER);
        topPanel.add(btnReset, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);

        // ---- Table ----
        String[] cols = {"Book Title"};
        tableModel = new DefaultTableModel(cols, 0);
        table = new JTable(tableModel);
        table.setRowHeight(28);
        JScrollPane scrollPane = new JScrollPane(table);

        // ---- Layout ----
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        loadBooks(DummyStore.books());
    }

    private void loadBooks(List<String> books) {
        tableModel.setRowCount(0);
        for (String book : books) {
            tableModel.addRow(new Object[]{book});
        }
    }

    private void filterBooks() {
        String query = searchField.getText().trim().toLowerCase();
        List<String> filtered = DummyStore.books().stream()
                .filter(b -> b.toLowerCase().contains(query))
                .collect(Collectors.toList());
        loadBooks(filtered);
    }

    private void addBook() {
        String newBook = JOptionPane.showInputDialog(this, "Enter Book Title:");
        if (newBook != null && !newBook.trim().isEmpty()) {
            DummyStore.books().add(newBook.trim());
            loadBooks(DummyStore.books());
        }
    }

    private void removeBook() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            String book = (String) tableModel.getValueAt(row, 0);
            DummyStore.books().remove(book);
            loadBooks(DummyStore.books());
        } else {
            JOptionPane.showMessageDialog(this, "Please select a book to remove.");
        }
    }
}
