package data;

// ReportData.java
import java.util.*;

public class ReportData {
    public static class Report {
        public String studentName;
        public String bookTitle;
        public String issueDate;
        public String returnDate;
        public String status; // "Returned" or "Issued"

        public Report(String studentName, String bookTitle, String issueDate, String returnDate, String status) {
            this.studentName = studentName;
            this.bookTitle = bookTitle;
            this.issueDate = issueDate;
            this.returnDate = returnDate;
            this.status = status;
        }
    }

    public static List<Report> getReports() {
        List<Report> list = new ArrayList<>();
        list.add(new Report("Alice", "Java Programming", "2025-08-01", "2025-08-10", "Returned"));
        list.add(new Report("Bob", "Database Systems", "2025-08-05", "2025-08-20", "Issued"));
        list.add(new Report("Charlie", "Operating Systems", "2025-08-02", "2025-08-12", "Returned"));
        list.add(new Report("Diana", "Computer Networks", "2025-08-08", "-", "Issued"));
        return list;
    }
}
