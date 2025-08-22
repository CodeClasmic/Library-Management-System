import java.awt.*;
import java.awt.event.MouseAdapter;
import java.util.Map;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import data.*;

import org.w3c.dom.events.MouseEvent;

import  components.*;

public class LandingFrame  extends JFrame{
    private final JLabel lblClock = new JLabel();
    private final JLabel lblBooksCount = new JLabel();
    private final JLabel lblStudentsCount = new JLabel();
    private final JLabel lblIssuedCount = new JLabel();
    
    public LandingFrame(){
        super("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(getPreferredSize());
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(900,600));
        setVisible(true);

        JPanel sidebar=buildSidebar();
        JPanel header=buildHeader();
        JPanel content=buildContent();

        add(sidebar,BorderLayout.WEST);
        add(header, BorderLayout.NORTH);
        add(content,BorderLayout.CENTER);
    }





    private JPanel buildHeader() {
        GradientPanel header = new GradientPanel(
                new Color(250, 251, 253),
                new Color(236, 242, 255)
        );
        header.setLayout(new BorderLayout());
        header.setBorder(new EmptyBorder(16, 20, 16, 20));

        JLabel title = new JLabel("Welcome to Library Management");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(new Color(35, 39, 47));

        lblClock.setHorizontalAlignment(SwingConstants.RIGHT);
        lblClock.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblClock.setForeground(new Color(70, 78, 88));

        header.add(title, BorderLayout.WEST);
        header.add(lblClock, BorderLayout.EAST);
        return header;
    }


    // private JPanel buildContent() {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'buildContent'");
    // }

     private JPanel buildSidebar() {
        JPanel side= new JPanel();
        side.setLayout(new BoxLayout(side,BoxLayout.Y_AXIS));
        side.setPreferredSize(new Dimension(220,getHeight()));
        side.setBackground(new Color(28,35,49));
        side.setBorder(new EmptyBorder(20,26,20,16));
        
        JLabel brand=new JLabel("L I B R A R Y");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("SansSerif", Font.BOLD, 18));
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);


        JLabel tagline = new JLabel("Manage smarter.");
        tagline.setForeground(new Color(200, 205, 215));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);
        tagline.setBorder(new EmptyBorder(2, 0, 20, 0));

        side.add(brand);
        side.add(tagline);
        side.add(Box.createVerticalStrut(10));

         side.add(makeNavButton("🏠  Dashboard", true));
        // side.add(makeNavButton("📚  Books", false));
        // side.add(makeNavButton("🧑‍🎓  Students", false));
        // side.add(makeNavButton("🔄  Issue / Return", false));
        side.add(makeNavButton("📈  Reports", false,() -> {
            dispose();
            new ReportsFrame();
        }));
        side.add(Box.createVerticalGlue());
        side.add(makeNavButton("⚙️  Settings", false));
        side.add(makeNavButton("🚪  Exit", false, () -> System.exit(0)));
        
        return side;
    }
private JPanel buildContent() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBorder(new EmptyBorder(20, 20, 20, 20));
        wrap.setBackground(Color.WHITE);

        // Hero panel
        RoundedPanel hero = new RoundedPanel(24);
        hero.setLayout(new BorderLayout());
        hero.setBackground(new Color(248, 250, 255));
        hero.setBorder(new EmptyBorder(20, 24, 20, 24));

        JLabel heroTitle = new JLabel("Dashboard Overview");
        heroTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        heroTitle.setForeground(new Color(33, 37, 43));

        JLabel heroSub = new JLabel("Quick stats from your library (dummy data)");
        heroSub.setForeground(new Color(100, 108, 120));

        JPanel heroHeader = new JPanel(new BorderLayout());
        heroHeader.setOpaque(false);
        heroHeader.add(heroTitle, BorderLayout.WEST);
        heroHeader.add(heroSub, BorderLayout.SOUTH);

        hero.add(heroHeader, BorderLayout.NORTH);

        // Stats cards
        JPanel statsGrid = new JPanel(new GridLayout(1, 3, 16, 16));
        statsGrid.setOpaque(false);

        statsGrid.add(makeStatCard("Total Books", "📚", lblBooksCount));
        statsGrid.add(makeStatCard("Students", "🧑‍🎓", lblStudentsCount));
        statsGrid.add(makeStatCard("Issued", "🔄", lblIssuedCount));

        hero.add(statsGrid, BorderLayout.CENTER);

        // Call-to-action buttons
        JPanel ctas = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        ctas.setOpaque(false);

        RoundedButton btnBooks = new RoundedButton("Manage Books");
        btnBooks.addActionListener(e -> new BooksWindow().setVisible(true));


        RoundedButton btnStudents = new RoundedButton("Manage Students");
        btnStudents.addActionListener(e ->
                new StudentsWindow().setVisible(true)
        );

        RoundedButton btnIssue = new RoundedButton("Issue / Return");
        btnIssue.addActionListener(e ->
                new IssueReturnWindow().setVisible(true)
        );

        ctas.add(btnBooks);
        ctas.add(btnStudents);
        ctas.add(btnIssue);

        hero.add(ctas, BorderLayout.SOUTH);

        wrap.add(hero, BorderLayout.CENTER);
        return wrap;
    }

    private RoundedPanel makeStatCard(String title, String emoji, JLabel valueLabel) {
    RoundedPanel card = new RoundedPanel(18);
    card.setBackground(Color.WHITE);
    card.setBorder(new EmptyBorder(16, 16, 16, 16));
    card.setLayout(new BorderLayout());

    JLabel icon = new JLabel(emoji);
    icon.setFont(new Font("SansSerif", Font.PLAIN, 28));

    JLabel titleLbl = new JLabel(title);
    titleLbl.setForeground(new Color(98, 105, 116));

    valueLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
    valueLabel.setForeground(new Color(41, 129, 247));

    JPanel top = new JPanel(new BorderLayout());
    top.setOpaque(false);
    top.add(titleLbl, BorderLayout.WEST);
    top.add(icon, BorderLayout.EAST);

    // list panel
    JPanel listPanel = new JPanel();
    listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
    listPanel.setOpaque(false);

    // Fill the list depending on title
    if (title.toLowerCase().contains("book") && !title.toLowerCase().contains("issue")) {
        valueLabel.setText(DummyStore.getTotalBooks() + " books");
        for (String b : DummyStore.books()) {
            listPanel.add(new JLabel("• " + b));
        }
    } else if (title.toLowerCase().contains("student")) {
        valueLabel.setText(DummyStore.getTotalStudents() + " students");
        for (String s : DummyStore.students()) {
            listPanel.add(new JLabel("• " + s));
        }
    } else if (title.toLowerCase().contains("issue")) {
        valueLabel.setText(DummyStore.getIssuedCount() + " issued");
        for (Map.Entry<String, Integer> e : DummyStore.issued().entrySet()) {
            listPanel.add(new JLabel("• " + e.getKey() + " (x" + e.getValue() + ")"));
        }
    } else {
        valueLabel.setText("—");
        listPanel.add(new JLabel("—"));
    }

    JScrollPane scroll = new JScrollPane(listPanel);
    scroll.setBorder(null);
    scroll.setPreferredSize(new Dimension(200, 100)); // adjust size as needed

    JPanel center = new JPanel(new BorderLayout());
    center.setOpaque(false);
    center.add(valueLabel, BorderLayout.NORTH);
    center.add(scroll, BorderLayout.CENTER);

    card.add(top, BorderLayout.NORTH);
    card.add(center, BorderLayout.CENTER);

    return card;
}


    private JButton makeNavButton(String text, boolean selected) {
        return makeNavButton(text, selected, () ->
                JOptionPane.showMessageDialog(this, text.trim() + " clicked (placeholder)."));
    }

    private JButton makeNavButton(String text, boolean selected, Runnable onClick) {
        JButton b = new JButton(text);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        b.setFocusPainted(false);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setBorder(new EmptyBorder(10, 12, 10, 12));
        b.setForeground(Color.WHITE);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        Color normal = new Color(45, 55, 72);
        Color hover = new Color(63, 81, 114);
        Color active = new Color(61, 133, 224);

        if (selected) {
            b.setBackground(active);
        } else {
            b.setBackground(normal);
            b.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { b.setBackground(hover); }
                public void mouseExited(MouseEvent e)  { b.setBackground(normal); }
            });
        }
        b.addActionListener(e -> onClick.run());
        return b;
    }

    private void updateStats() {
        lblBooksCount.setText(String.valueOf(DummyStore.getTotalBooks()));
        lblStudentsCount.setText(String.valueOf(DummyStore.getTotalStudents()));
        lblIssuedCount.setText(String.valueOf(DummyStore.getIssuedCount()));
    }
}
