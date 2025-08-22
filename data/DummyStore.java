package data;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class DummyStore {
    private static final List<String> BOOKS = new ArrayList<>(Arrays.asList(
            "Java: A Beginner’s Guide", "Effective Java", "Clean Code",
            "Python Crash Course", "C++ Primer", "Design Patterns",
            "Data Structures & Algorithms", "Operating Systems Concepts"
    ));

    private static final List<String> STUDENTS = new ArrayList<>(Arrays.asList(
            "Alice Johnson", "Bob Singh", "Charlie D’Souza", "David Lee",
            "Eva Kapoor", "Fatima Khan", "Gopal Mishra"
    ));

    // bookTitle -> times issued
    private static final Map<String, Integer> ISSUED = new HashMap<>();

    static {
        // simulate some issued counts
        ISSUED.put("Clean Code", 1);
        ISSUED.put("Design Patterns", 2);
        ISSUED.put("Java: A Beginner’s Guide", 1);
    }

    public static int getTotalBooks() { return BOOKS.size(); }
    public static int getTotalStudents() { return STUDENTS.size(); }
    public static int getIssuedCount() { return ISSUED.values().stream().mapToInt(i -> i).sum(); }

    // Expose for next steps
    public static List<String> books() { return BOOKS; }
    public static List<String> students() { return STUDENTS; }
    public static Map<String, Integer> issued() { return ISSUED; }
}
