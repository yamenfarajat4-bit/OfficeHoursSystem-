package ui;

import models.Doctor;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

/**
 * نافذة عرض جدول الدكاترة والساعات المكتبية
 */
public class DoctorsTableDialog extends JDialog {
    private static final Color JU_BLUE = new Color(0, 47, 108);
    private static final Color JU_GOLD = new Color(218, 165, 32);
    private static final Color LIGHT_BLUE = new Color(230, 240, 250);
    
    private List<Doctor> doctors;
    private JTable table;
    
    public DoctorsTableDialog(JFrame parent, String title, List<Doctor> doctors) {
        super(parent, title, true);
        this.doctors = doctors;
        initComponents();
    }
    
    private void initComponents() {
        setSize(1100, 600);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);
        
        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(JU_BLUE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel titleLabel = new JLabel(getTitle(), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel countLabel = new JLabel("عدد الأساتذة: " + doctors.size(), SwingConstants.CENTER);
        countLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        countLabel.setForeground(JU_GOLD);
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(countLabel, BorderLayout.SOUTH);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Table Panel
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton closeButton = new JButton("إغلاق");
        closeButton.setFont(new Font("Arial", Font.BOLD, 16));
        closeButton.setBackground(JU_BLUE);
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.setPreferredSize(new Dimension(150, 40));
        closeButton.addActionListener(e -> dispose());
        
        JButton printButton = new JButton("طباعة");
        printButton.setFont(new Font("Arial", Font.BOLD, 16));
        printButton.setBackground(JU_GOLD);
        printButton.setForeground(Color.WHITE);
        printButton.setFocusPainted(false);
        printButton.setPreferredSize(new Dimension(150, 40));
        printButton.addActionListener(e -> printTable());
        
        buttonPanel.add(printButton);
        buttonPanel.add(closeButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // إنشاء نموذج الجدول
        String[] columnNames = {
            "اسم الدكتور", 
            "القسم", 
            "الأحد والثلاثاء والخميس", 
            "الاثنين والأربعاء",
            "مكتب رقم",
            "البريد الإلكتروني"
        };
        
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // منع التعديل
            }
        };
        
        // إضافة البيانات
        for (Doctor doctor : doctors) {
            Object[] row = {
                doctor.getName(),
                doctor.getDepartment(),
                doctor.getSundayThursdayHours(),
                doctor.getMondayWednesdayHours(),
                doctor.getOfficeLocation(),
                doctor.getEmail()
            };
            model.addRow(row);
        }
        
        // إنشاء الجدول
        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(35);
        table.setSelectionBackground(LIGHT_BLUE);
        table.setSelectionForeground(JU_BLUE);
        table.setGridColor(new Color(200, 200, 200));
        table.setShowGrid(true);
        
        // تنسيق الـ Header
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 15));
        header.setBackground(JU_BLUE);
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
        
        // محاذاة النص في الوسط
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // تعيين عرض الأعمدة
        table.getColumnModel().getColumn(0).setPreferredWidth(150); // اسم الدكتور
        table.getColumnModel().getColumn(1).setPreferredWidth(150); // القسم
        table.getColumnModel().getColumn(2).setPreferredWidth(150); // الأحد والثلاثاء والخميس
        table.getColumnModel().getColumn(3).setPreferredWidth(150); // الاثنين والأربعاء
        table.getColumnModel().getColumn(4).setPreferredWidth(100); // مكتب رقم
        table.getColumnModel().getColumn(5).setPreferredWidth(200); // البريد الإلكتروني
        
        // إضافة الجدول في Scroll Pane
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(JU_BLUE, 2));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void printTable() {
        try {
            boolean complete = table.print(
                JTable.PrintMode.FIT_WIDTH,
                null,
                null,
                true,
                null,
                true
            );
            
            if (complete) {
                JOptionPane.showMessageDialog(
                    this,
                    "تمت الطباعة بنجاح",
                    "طباعة",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "تم إلغاء الطباعة",
                    "طباعة",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "خطأ في الطباعة: " + e.getMessage(),
                "خطأ",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
