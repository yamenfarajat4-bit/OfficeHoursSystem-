package ui;

import data.DataManager;
import models.Doctor;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * الواجهة الرئيسية للبرنامج
 */
public class MainFrame extends JFrame {
    private DataManager dataManager;
    private JPanel mainPanel;
    private JTextField searchField;
    private JPanel collegesPanel;
    
    // ألوان الجامعة الأردنية
    private static final Color JU_BLUE = new Color(0, 47, 108);
    private static final Color JU_GOLD = new Color(218, 165, 32);
    private static final Color LIGHT_BLUE = new Color(230, 240, 250);
    
    public MainFrame() {
        dataManager = new DataManager();
        initComponents();
        setupFrame();
    }
    
    private void initComponents() {
        setTitle("نظام الساعات المكتبية - الجامعة الأردنية");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // الـ Panel الرئيسي
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // إنشاء الـ Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // إنشاء panel البحث
        JPanel searchPanel = createSearchPanel();
        mainPanel.add(searchPanel, BorderLayout.CENTER);
        
        // إنشاء panel الكليات
        createCollegesPanel();
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(JU_BLUE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // شعار ونص الجامعة
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 5));
        titlePanel.setBackground(JU_BLUE);
        
        JLabel titleLabel = new JLabel("الجامعة الأردنية", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("نظام الساعات المكتبية للأساتذة", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        subtitleLabel.setForeground(JU_GOLD);
        
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);
        
        headerPanel.add(titlePanel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    private JPanel createSearchPanel() {
        JPanel searchContainer = new JPanel(new BorderLayout(10, 10));
        searchContainer.setBackground(Color.WHITE);
        searchContainer.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        // Panel البحث
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBackground(LIGHT_BLUE);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(JU_BLUE, 2),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        JLabel searchLabel = new JLabel("🔍 البحث عن دكتور:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 16));
        searchLabel.setForeground(JU_BLUE);
        
        searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 16));
        searchField.setPreferredSize(new Dimension(400, 40));
        
        // إضافة listener للبحث الفوري
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                performSearch();
            }
        });
        
        JButton searchButton = new JButton("بحث");
        searchButton.setFont(new Font("Arial", Font.BOLD, 16));
        searchButton.setBackground(JU_BLUE);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.addActionListener(e -> performSearch());
        
        JButton clearButton = new JButton("مسح");
        clearButton.setFont(new Font("Arial", Font.BOLD, 16));
        clearButton.setBackground(JU_GOLD);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(e -> {
            searchField.setText("");
            createCollegesPanel();
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        buttonPanel.setBackground(LIGHT_BLUE);
        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);
        
        searchPanel.add(searchLabel, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(buttonPanel, BorderLayout.EAST);
        
        searchContainer.add(searchPanel, BorderLayout.NORTH);
        
        // Panel الكليات مع scroll
        collegesPanel = new JPanel();
        JScrollPane scrollPane = new JScrollPane(collegesPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        
        searchContainer.add(scrollPane, BorderLayout.CENTER);
        
        return searchContainer;
    }
    
    private void createCollegesPanel() {
        collegesPanel.removeAll();
        collegesPanel.setLayout(new GridLayout(0, 3, 20, 20));
        collegesPanel.setBackground(Color.WHITE);
        collegesPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        List<String> colleges = dataManager.getColleges();
        
        for (String college : colleges) {
            JButton collegeButton = createCollegeButton(college);
            collegesPanel.add(collegeButton);
        }
        
        collegesPanel.revalidate();
        collegesPanel.repaint();
    }
    
    private JButton createCollegeButton(String collegeName) {
        JButton button = new JButton("<html><center>" + collegeName + "</center></html>");
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setBackground(JU_BLUE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(300, 150));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // تأثير hover
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(JU_GOLD);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(JU_BLUE);
            }
        });
        
        button.addActionListener(e -> showCollegeDoctors(collegeName));
        
        return button;
    }
    
    private void performSearch() {
        String keyword = searchField.getText().trim();
        
        if (keyword.isEmpty()) {
            createCollegesPanel();
            return;
        }
        
        List<Doctor> results = dataManager.searchDoctors(keyword);
        
        if (results.isEmpty()) {
            collegesPanel.removeAll();
            collegesPanel.setLayout(new BorderLayout());
            JLabel noResults = new JLabel("لا توجد نتائج للبحث", SwingConstants.CENTER);
            noResults.setFont(new Font("Arial", Font.BOLD, 20));
            noResults.setForeground(Color.GRAY);
            collegesPanel.add(noResults, BorderLayout.CENTER);
        } else {
            showSearchResults(results);
        }
        
        collegesPanel.revalidate();
        collegesPanel.repaint();
    }
    
    private void showSearchResults(List<Doctor> doctors) {
        DoctorsTableDialog dialog = new DoctorsTableDialog(this, "نتائج البحث", doctors);
        dialog.setVisible(true);
    }
    
    private void showCollegeDoctors(String collegeName) {
        List<Doctor> doctors = dataManager.getDoctorsByCollege(collegeName);
        DoctorsTableDialog dialog = new DoctorsTableDialog(this, collegeName, doctors);
        dialog.setVisible(true);
    }
    
    private void setupFrame() {
        // إضافة أيقونة للبرنامج (اختياري)
        try {
            setIconImage(new ImageIcon("icon.png").getImage());
        } catch (Exception e) {
            // إذا لم تكن الأيقونة موجودة
        }
    }
    
    public static void main(String[] args) {
        // تعيين look and feel للنظام
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
