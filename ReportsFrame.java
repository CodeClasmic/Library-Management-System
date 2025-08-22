// ReportsFrame.java
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import data.ReportData;

public class ReportsFrame extends JFrame {

    public ReportsFrame() {
        setTitle("Library Management System - Reports");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top header
        JLabel title = new JLabel("📈 Reports & History", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table
        String[] cols = {"Student Name", "Book Title", "Issue Date", "Return Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        List<ReportData.Report> reports = ReportData.getReports();
        for (ReportData.Report r : reports) {
            model.addRow(new Object[]{r.studentName, r.bookTitle, r.issueDate, r.returnDate, r.status});
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Back button
        JButton backBtn = new JButton("⬅️ Back to Dashboard");
        backBtn.addActionListener(e -> {
            dispose();
            new LandingFrame();
        });

        JPanel bottom = new JPanel();
        bottom.add(backBtn);

        // Layout
        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }
}

