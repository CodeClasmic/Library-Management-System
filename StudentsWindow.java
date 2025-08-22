import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;
import data.*;

public class StudentsWindow extends JFrame {
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;

    public StudentsWindow() {
        super("👨‍🎓 Manage Students");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));
        ((JPanel)getContentPane()).setBorder(new EmptyBorder(12, 12, 12, 12));

        // ---- Top Panel (Search + Buttons) ----
        JPanel topPanel = new JPanel(new BorderLayout(10, 0));

        searchField = new JTextField();
        JButton btnSearch = new JButton("🔍 Search");
        btnSearch.addActionListener(e -> filterStudents());
        JButton btnReset = new JButton("Reset");
        btnReset.addActionListener(e -> loadStudents(DummyStore.students()));

        JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(btnSearch, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAdd = new JButton("➕ Add Student");
        JButton btnRemove = new JButton("❌ Remove Selected");

        btnAdd.addActionListener(e -> addStudent());
        btnRemove.addActionListener(e -> removeStudent());

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRemove);

        topPanel.add(searchPanel, BorderLayout.CENTER);
        topPanel.add(btnReset, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);

        // ---- Table ----
        String[] cols = {"Student Name"};
        tableModel = new DefaultTableModel(cols, 0);
        table = new JTable(tableModel);
        table.setRowHeight(28);
        JScrollPane scrollPane = new JScrollPane(table);

        // ---- Layout ----
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        loadStudents(DummyStore.students());
    }

    private void loadStudents(List<String> students) {
        tableModel.setRowCount(0);
        for (String s : students) {
            tableModel.addRow(new Object[]{s});
        }
    }

    private void filterStudents() {
        String query = searchField.getText().trim().toLowerCase();
        List<String> filtered = DummyStore.students().stream()
                .filter(s -> s.toLowerCase().contains(query))
                .collect(Collectors.toList());
        loadStudents(filtered);
    }

    private void addStudent() {
        String newStudent = JOptionPane.showInputDialog(this, "Enter Student Name:");
        if (newStudent != null && !newStudent.trim().isEmpty()) {
            DummyStore.students().add(newStudent.trim());
            loadStudents(DummyStore.students());
        }
    }

    private void removeStudent() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            String student = (String) tableModel.getValueAt(row, 0);
            DummyStore.students().remove(student);
            loadStudents(DummyStore.students());
        } else {
            JOptionPane.showMessageDialog(this, "Please select a student to remove.");
        }
    }
}
