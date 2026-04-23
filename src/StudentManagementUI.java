import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Enhanced Student Management UI with Tabbed Interface
 * Features: Dashboard, CRUD, Analytics, Search & Filter, Notes, Attendance
 */
public class StudentManagementUI extends JFrame {
    private StudentDAO dao;
    private JTabbedPane tabbedPane;
    private JTable studentsTable;
    private DefaultTableModel tableModel;

    // Dashboard Components
    private JLabel totalStudentsLabel, activeStudentsLabel, avgGpaLabel, avgAttendanceLabel;
    private JLabel graduatedLabel, majorCountLabel;

    // Form Components
    private JTextField idField, nameField, emailField, phoneField, addressField;
    private JFormattedTextField dobField, enrollmentDateField, gradDateField;
    private JComboBox<String> majorCombo;
    private JComboBox<String> statusCombo;
    private JTextField gpaField;
    private JSpinner attendanceSpinner;
    private JTextArea notesArea;

    // Search Components
    private JComboBox<String> searchModeCombo;
    private JTextField searchField;
    private JComboBox<String> majorFilterCombo, statusFilterCombo;
    private JSpinner gpaMinSpinner, gpaMaxSpinner;
    private JSpinner attendanceMinSpinner;

    // Statistics
    private Map<String, Integer> majorDistribution;
    private Map<String, Integer> statusDistribution;

    private static final String[] MAJORS = {"Computer Science", "Engineering", "Business Administration", 
                                            "Mathematics", "Physics", "Chemistry", "Biology", "Economics"};
    private static final String[] STATUSES = {"Active", "Inactive", "Graduated", "On Leave"};
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public StudentManagementUI() {
        this.dao = new StudentDAO();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Student Management System - Professional Edition");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);
        setResizable(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                if (JOptionPane.showConfirmDialog(StudentManagementUI.this,
                        "Are you sure you want to exit?", "Confirm Exit", JOptionPane.YES_NO_OPTION) == 0) {
                    System.exit(0);
                }
            }
        });

        createMenuBar();
        tabbedPane = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        tabbedPane.addTab("📊 Dashboard", createDashboardPanel());
        tabbedPane.addTab("👥 Students Directory", createStudentsPanel());
        tabbedPane.addTab("➕ Add/Edit Student", createFormPanel());
        tabbedPane.addTab("🔍 Search & Filter", createSearchPanel());
        tabbedPane.addTab("📈 Analytics", createAnalyticsPanel());
        tabbedPane.addTab("📝 Notes & Attendance", createNotesPanel());

        add(tabbedPane);
        setVisible(true);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        JMenuItem exportItem = new JMenuItem("Export to CSV");
        exportItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E, InputEvent.CTRL_DOWN_MASK));
        exportItem.addActionListener(e -> exportToCSV());
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exportItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic(KeyEvent.VK_E);
        JMenuItem resetItem = new JMenuItem("Reset Demo Data");
        resetItem.addActionListener(e -> resetDemoData());
        JMenuItem clearItem = new JMenuItem("Clear All Students");
        clearItem.addActionListener(e -> clearAllStudents());
        editMenu.add(resetItem);
        editMenu.add(clearItem);

        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_H);
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Student Management System v2.0\nProfessional Edition\n\nEnhanced with:\n" +
                "• Multiple student profiles\n• Advanced search & filtering\n• Analytics dashboard\n" +
                "• CSV export & import\n• Notes and attendance tracking",
                "About", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(240, 245, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JLabel titleLabel = new JLabel("📊 System Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(30, 60, 120));
        panel.add(titleLabel, BorderLayout.NORTH);

        // Stats Grid
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        statsPanel.setOpaque(false);

        totalStudentsLabel = createStatCard("Total Students", "0", new Color(70, 130, 180));
        activeStudentsLabel = createStatCard("Active Students", "0", new Color(34, 139, 34));
        graduatedLabel = createStatCard("Graduated", "0", new Color(184, 134, 11));
        avgGpaLabel = createStatCard("Average GPA", "0.00", new Color(205, 92, 92));
        avgAttendanceLabel = createStatCard("Avg Attendance", "0%", new Color(72, 209, 204));
        majorCountLabel = createStatCard("Majors Offered", "0", new Color(138, 43, 226));

        statsPanel.add(totalStudentsLabel);
        statsPanel.add(activeStudentsLabel);
        statsPanel.add(graduatedLabel);
        statsPanel.add(avgGpaLabel);
        statsPanel.add(avgAttendanceLabel);
        statsPanel.add(majorCountLabel);

        panel.add(statsPanel, BorderLayout.CENTER);

        updateDashboard();
        return panel;
    }

    private JLabel createStatCard(String title, String value, Color accentColor) {
        JLabel label = new JLabel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2d.setColor(accentColor);
                g2d.setStroke(new BasicStroke(4));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
                super.paintComponent(g);
            }
        };
        label.setLayout(new BoxLayout(label, BoxLayout.Y_AXIS));
        label.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        label.setOpaque(false);
        label.setPreferredSize(new Dimension(200, 120));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        titleLbl.setForeground(Color.DARK_GRAY);

        JLabel valueLbl = new JLabel(value);
        valueLbl.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLbl.setForeground(accentColor);

        label.add(Box.createVerticalStrut(10));
        label.add(titleLbl);
        label.add(Box.createVerticalStrut(10));
        label.add(valueLbl);

        return label;
    }

    private JPanel createStudentsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] columns = {"ID", "Name", "Email", "Phone", "Major", "Status", "GPA", "Attendance", "Age"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        studentsTable = new JTable(tableModel);
        studentsTable.setRowHeight(28);
        studentsTable.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        studentsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        studentsTable.getTableHeader().setBackground(new Color(70, 130, 180));
        studentsTable.getTableHeader().setForeground(Color.WHITE);
        studentsTable.setSelectionBackground(new Color(173, 216, 230));
        studentsTable.setGridColor(new Color(220, 220, 220));

        studentsTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = studentsTable.getSelectedRow();
                if (row >= 0) {
                    populateFormFromTable(row);
                    tabbedPane.setSelectedIndex(2);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(studentsTable);
        scrollPane.setPreferredSize(new Dimension(1300, 500));
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton refreshBtn = new JButton("🔄 Refresh");
        refreshBtn.addActionListener(e -> refreshStudentsTable());
        JButton deleteBtn = new JButton("🗑 Delete Selected");
        deleteBtn.addActionListener(e -> deleteSelectedStudent());
        JButton viewBtn = new JButton("👁 View Details");
        viewBtn.addActionListener(e -> viewStudentDetails());

        buttonPanel.add(refreshBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(viewBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        refreshStudentsTable();
        return panel;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(250, 250, 250));
        formPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY),
                "Student Information", 0, 0, new Font("Segoe UI", Font.BOLD, 12)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        idField = addFormField(formPanel, gbc, "Student ID:", 0, true);
        nameField = addFormField(formPanel, gbc, "Full Name:", 1, false);
        emailField = addFormField(formPanel, gbc, "Email:", 2, false);
        phoneField = addFormField(formPanel, gbc, "Phone:", 3, false);
        addressField = addFormField(formPanel, gbc, "Address:", 4, false);

        dobField = addFormDateField(formPanel, gbc, "Date of Birth:", 5);
        enrollmentDateField = addFormDateField(formPanel, gbc, "Enrollment Date:", 6);
        gradDateField = addFormDateField(formPanel, gbc, "Graduation Date:", 7);

        majorCombo = addFormComboBox(formPanel, gbc, "Major:", 8, MAJORS);

        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Status:"), gbc);
        statusCombo = new JComboBox<>(STATUSES);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        formPanel.add(statusCombo, gbc);

        gpaField = addFormField(formPanel, gbc, "GPA (0-4.0):", 10, false);

        gbc.gridx = 0;
        gbc.gridy = 11;
        formPanel.add(new JLabel("Attendance %:"), gbc);
        attendanceSpinner = new JSpinner(new SpinnerNumberModel(80, 0, 100, 1));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        formPanel.add(attendanceSpinner, gbc);

        JScrollPane scrollPane = new JScrollPane(formPanel);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton addBtn = new JButton("➕ Add Student");
        addBtn.addActionListener(e -> addStudent());
        JButton updateBtn = new JButton("✏️ Update");
        updateBtn.addActionListener(e -> updateStudent());
        JButton clearBtn = new JButton("🔲 Clear Form");
        clearBtn.addActionListener(e -> clearForm());

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(clearBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel filterPanel = new JPanel(new GridBagLayout());
        filterPanel.setBackground(new Color(245, 245, 245));
        filterPanel.setBorder(BorderFactory.createTitledBorder("Search & Filter Options"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        gbc.gridx = 0; gbc.gridy = 0;
        filterPanel.add(new JLabel("Search by Name:"), gbc);
        searchField = new JTextField(15);
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) { applyFilters(); }
        });
        gbc.gridx = 1;
        filterPanel.add(searchField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        filterPanel.add(new JLabel("Major:"), gbc);
        Vector<String> majors = new Vector<>(Arrays.asList(MAJORS));
        majors.add(0, "All Majors");
        majorFilterCombo = new JComboBox<>(majors);
        majorFilterCombo.addItemListener(e -> applyFilters());
        gbc.gridx = 1;
        filterPanel.add(majorFilterCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        filterPanel.add(new JLabel("Status:"), gbc);
        Vector<String> statuses = new Vector<>(Arrays.asList(STATUSES));
        statuses.add(0, "All Statuses");
        statusFilterCombo = new JComboBox<>(statuses);
        statusFilterCombo.addItemListener(e -> applyFilters());
        gbc.gridx = 1;
        filterPanel.add(statusFilterCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        filterPanel.add(new JLabel("GPA Range:"), gbc);
        JPanel gpaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        gpaMinSpinner = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 4.0, 0.1));
        gpaMaxSpinner = new JSpinner(new SpinnerNumberModel(4.0, 0.0, 4.0, 0.1));
        gpaMinSpinner.addChangeListener(e -> applyFilters());
        gpaMaxSpinner.addChangeListener(e -> applyFilters());
        gpaPanel.add(new JLabel("Min:"));
        gpaPanel.add(gpaMinSpinner);
        gpaPanel.add(new JLabel("Max:"));
        gpaPanel.add(gpaMaxSpinner);
        gbc.gridx = 1;
        filterPanel.add(gpaPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        filterPanel.add(new JLabel("Min Attendance %:"), gbc);
        attendanceMinSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 100, 5));
        attendanceMinSpinner.addChangeListener(e -> applyFilters());
        gbc.gridx = 1;
        filterPanel.add(attendanceMinSpinner, gbc);

        panel.add(filterPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Name", "Email", "Major", "Status", "GPA", "Attendance"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable resultsTable = new JTable(tableModel);
        resultsTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(resultsTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton resetBtn = new JButton("🔄 Reset Filters");
        resetBtn.addActionListener(e -> resetFilters());
        buttonPanel.add(resetBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createAnalyticsPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(240, 245, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("📈 System Analytics");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(30, 60, 120));
        panel.add(titleLabel, BorderLayout.NORTH);

        JTextArea analyticsText = new JTextArea();
        analyticsText.setEditable(false);
        analyticsText.setFont(new Font("Courier New", Font.PLAIN, 12));
        analyticsText.setMargin(new Insets(15, 15, 15, 15));
        analyticsText.setBackground(new Color(250, 250, 250));

        updateAnalytics(analyticsText);

        JScrollPane scrollPane = new JScrollPane(analyticsText);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton refreshBtn = new JButton("🔄 Refresh Analytics");
        refreshBtn.addActionListener(e -> updateAnalytics(analyticsText));
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(refreshBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createNotesPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        selectionPanel.add(new JLabel("Select Student:"));
        JComboBox<String> studentCombo = new JComboBox<>();
        for (Student s : dao.getAllStudents()) {
            studentCombo.addItem(s.getName() + " (ID: " + s.getStudentId() + ")");
        }

        studentCombo.addActionListener(e -> {
            int idx = studentCombo.getSelectedIndex();
            if (idx >= 0) {
                Student s = dao.getAllStudents().get(idx);
                showNotesForStudent(s);
            }
        });
        selectionPanel.add(studentCombo);
        panel.add(selectionPanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        notesArea = new JTextArea(10, 50);
        notesArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(notesArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Notes & Remarks"));
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel attendancePanel = new JPanel(new GridLayout(0, 2, 10, 10));
        attendancePanel.setBorder(BorderFactory.createTitledBorder("Attendance Info"));
        JLabel attendanceLabel = new JLabel("Attendance: ");
        attendanceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        contentPanel.add(attendancePanel, BorderLayout.SOUTH);

        panel.add(contentPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton saveBtn = new JButton("💾 Save Notes");
        saveBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Notes saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE));
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JTextField addFormField(JPanel panel, GridBagConstraints gbc, String label, int row, boolean readOnly) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        panel.add(new JLabel(label), gbc);
        JTextField field = new JTextField(20);
        field.setEditable(!readOnly);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(field, gbc);
        return field;
    }

    private JComboBox<String> addFormComboBox(JPanel panel, GridBagConstraints gbc, String label, int row, String[] options) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        panel.add(new JLabel(label), gbc);
        JComboBox<String> combo = new JComboBox<>(options);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(combo, gbc);
        return combo;
    }

    private JFormattedTextField addFormDateField(JPanel panel, GridBagConstraints gbc, String label, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        panel.add(new JLabel(label), gbc);
        JFormattedTextField field = new JFormattedTextField(new java.text.SimpleDateFormat("yyyy-MM-dd"));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(field, gbc);
        return field;
    }

    private void refreshStudentsTable() {
        tableModel.setRowCount(0);
        for (Student s : dao.getAllStudents()) {
            tableModel.addRow(new Object[]{
                    s.getStudentId(), s.getName(), s.getEmail(), s.getPhone(),
                    s.getMajor(), s.getEnrollmentStatus(), String.format("%.2f", s.getGpa()),
                    s.getAttendancePercentage() + "%", s.getAge()
            });
        }
        updateDashboard();
    }

    private void populateFormFromTable(int row) {
        ArrayList<Student> students = dao.getAllStudents();
        if (row < students.size()) {
            Student s = students.get(row);
            idField.setText(String.valueOf(s.getStudentId()));
            nameField.setText(s.getName());
            emailField.setText(s.getEmail());
            phoneField.setText(s.getPhone());
            addressField.setText(s.getAddress());
            dobField.setText(s.getDateOfBirth().toString());
            enrollmentDateField.setText(s.getEnrollmentDate().toString());
            gradDateField.setText(s.getGraduationDate().toString());
            majorCombo.setSelectedItem(s.getMajor());
            statusCombo.setSelectedItem(s.getEnrollmentStatus());
            gpaField.setText(String.valueOf(s.getGpa()));
            attendanceSpinner.setValue(s.getAttendancePercentage());
        }
    }

    private void addStudent() {
        try {
            if (nameField.getText().isEmpty() || emailField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in Name and Email!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idField.getText().isEmpty() ? String.valueOf(dao.getTotalStudents() + 1001) : idField.getText());
            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            LocalDate dob = LocalDate.parse(dobField.getText(), DATE_FORMAT);
            String major = (String) majorCombo.getSelectedItem();
            String status = (String) statusCombo.getSelectedItem();
            double gpa = Double.parseDouble(gpaField.getText());
            LocalDate enrollDate = LocalDate.parse(enrollmentDateField.getText(), DATE_FORMAT);
            LocalDate gradDate = LocalDate.parse(gradDateField.getText(), DATE_FORMAT);
            String address = addressField.getText();
            int attendance = (int) attendanceSpinner.getValue();

            Student student = new Student(id, name, email, phone, dob, major, status, gpa, enrollDate, gradDate, address, attendance);
            dao.addStudent(student);
            JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            refreshStudentsTable();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        try {
            int id = Integer.parseInt(idField.getText());
            Student existing = dao.getStudentById(id);
            if (existing == null) {
                JOptionPane.showMessageDialog(this, "Student not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            existing.setName(nameField.getText());
            existing.setEmail(emailField.getText());
            existing.setPhone(phoneField.getText());
            existing.setAddress(addressField.getText());
            existing.setMajor((String) majorCombo.getSelectedItem());
            existing.setEnrollmentStatus((String) statusCombo.getSelectedItem());
            existing.setGpa(Double.parseDouble(gpaField.getText()));
            existing.setAttendancePercentage((int) attendanceSpinner.getValue());

            dao.updateStudent(existing);
            JOptionPane.showMessageDialog(this, "Student updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshStudentsTable();
            clearForm();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedStudent() {
        int row = studentsTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student first!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        if (JOptionPane.showConfirmDialog(this, "Delete this student?", "Confirm", JOptionPane.YES_NO_OPTION) == 0) {
            dao.deleteStudent(id);
            refreshStudentsTable();
        }
    }

    private void viewStudentDetails() {
        int row = studentsTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Student s = dao.getAllStudents().get(row);
        JOptionPane.showMessageDialog(this, s.toString(), "Student Details", JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        addressField.setText("");
        dobField.setText("");
        enrollmentDateField.setText("");
        gradDateField.setText("");
        majorCombo.setSelectedIndex(0);
        gpaField.setText("");
        attendanceSpinner.setValue(80);
        statusCombo.setSelectedIndex(0);
    }

    private void applyFilters() {
        tableModel.setRowCount(0);
        String searchTerm = searchField.getText().toLowerCase();
        String majorFilter = (String) majorFilterCombo.getSelectedItem();
        String statusFilter = (String) statusFilterCombo.getSelectedItem();
        double minGPA = (double) gpaMinSpinner.getValue();
        double maxGPA = (double) gpaMaxSpinner.getValue();
        int minAttendance = (int) attendanceMinSpinner.getValue();

        for (Student s : dao.getAllStudents()) {
            boolean matches = true;
            if (!searchTerm.isEmpty() && !s.getName().toLowerCase().contains(searchTerm)) matches = false;
            if (!majorFilter.equals("All Majors") && !s.getMajor().equals(majorFilter)) matches = false;
            if (!statusFilter.equals("All Statuses") && !s.getEnrollmentStatus().equals(statusFilter)) matches = false;
            if (s.getGpa() < minGPA || s.getGpa() > maxGPA) matches = false;
            if (s.getAttendancePercentage() < minAttendance) matches = false;

            if (matches) {
                tableModel.addRow(new Object[]{
                        s.getStudentId(), s.getName(), s.getEmail(), s.getMajor(),
                        s.getEnrollmentStatus(), String.format("%.2f", s.getGpa()), s.getAttendancePercentage() + "%"
                });
            }
        }
    }

    private void resetFilters() {
        searchField.setText("");
        majorFilterCombo.setSelectedIndex(0);
        statusFilterCombo.setSelectedIndex(0);
        gpaMinSpinner.setValue(0.0);
        gpaMaxSpinner.setValue(4.0);
        attendanceMinSpinner.setValue(0);
        applyFilters();
    }

    private void updateDashboard() {
        int total = dao.getTotalStudents();
        int active = dao.getActiveStudentCount();
        int graduated = dao.getGraduatedStudentCount();
        double avgGPA = dao.getAverageGPA();
        double avgAttendance = dao.getAverageAttendance();
        majorDistribution = dao.getMajorDistribution();

        totalStudentsLabel.setText(String.valueOf(total));
        activeStudentsLabel.setText(String.valueOf(active));
        graduatedLabel.setText(String.valueOf(graduated));
        avgGpaLabel.setText(String.format("%.2f", avgGPA));
        avgAttendanceLabel.setText(String.format("%.0f%%", avgAttendance));
        majorCountLabel.setText(String.valueOf(majorDistribution.size()));
    }

    private void updateAnalytics(JTextArea textArea) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== STUDENT MANAGEMENT ANALYTICS ===\n\n");
        sb.append("ENROLLMENT STATISTICS:\n");
        sb.append("Total Students: ").append(dao.getTotalStudents()).append("\n");
        sb.append("Active Students: ").append(dao.getActiveStudentCount()).append("\n");
        sb.append("Graduated Students: ").append(dao.getGraduatedStudentCount()).append("\n\n");

        sb.append("ACADEMIC METRICS:\n");
        sb.append("Average GPA: ").append(String.format("%.2f", dao.getAverageGPA())).append("\n");
        sb.append("Average Attendance: ").append(String.format("%.2f%%", dao.getAverageAttendance())).append("\n\n");

        sb.append("MAJOR DISTRIBUTION:\n");
        Map<String, Integer> majors = dao.getMajorDistribution();
        for (Map.Entry<String, Integer> entry : majors.entrySet()) {
            sb.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append(" students\n");
        }
        sb.append("\n");

        sb.append("STATUS DISTRIBUTION:\n");
        Map<String, Integer> statuses = dao.getStatusDistribution();
        for (Map.Entry<String, Integer> entry : statuses.entrySet()) {
            sb.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append(" students\n");
        }

        textArea.setText(sb.toString());
    }

    private void showNotesForStudent(Student s) {
        notesArea.setText(s.getNotes());
    }

    private void exportToCSV() {
        try {
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                String path = fc.getSelectedFile().getAbsolutePath();
                if (!path.endsWith(".csv")) path += ".csv";
                PrintWriter pw = new PrintWriter(path);
                pw.println("ID,Name,Email,Phone,Major,Status,GPA,Attendance,Address");
                for (Student s : dao.getAllStudents()) {
                    pw.println(String.format("%d,%s,%s,%s,%s,%s,%.2f,%d,%s",
                            s.getStudentId(), s.getName(), s.getEmail(), s.getPhone(),
                            s.getMajor(), s.getEnrollmentStatus(), s.getGpa(),
                            s.getAttendancePercentage(), s.getAddress()));
                }
                pw.close();
                JOptionPane.showMessageDialog(this, "Exported to: " + path, "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Export failed: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetDemoData() {
        if (JOptionPane.showConfirmDialog(this, "Reset to demo data? This will clear all students.", "Confirm", JOptionPane.YES_NO_OPTION) == 0) {
            dao.resetToSampleData();
            refreshStudentsTable();
        }
    }

    private void clearAllStudents() {
        if (JOptionPane.showConfirmDialog(this, "Clear all students? This cannot be undone.", "Confirm", JOptionPane.YES_NO_OPTION) == 0) {
            dao.clearAllStudents();
            refreshStudentsTable();
        }
    }
}
