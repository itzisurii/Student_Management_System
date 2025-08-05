import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

class ViewAllStudentReport extends JFrame {
    private JLabel lblTitle;
    private JTable tblStuDetails;
    private DefaultTableModel dtm;
    private JScrollPane scrollPane;
    private JButton btnBackToHome;
    private JPanel bottomPanel;
    private StudentList studentList;

    ViewAllStudentReport(StudentList studentList) {
        this.studentList = studentList;

        setSize(750, 500);
        setTitle("Student Registration Report");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Title
        lblTitle = new JLabel("Student Registration Report");
        lblTitle.setFont(new Font("", Font.BOLD, 35));
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setOpaque(true);
        lblTitle.setBackground(new Color(0, 0, 128));
        add("North", lblTitle);

        // Table Setup
        String[] columns = {"No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA"};
        dtm = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblStuDetails = new JTable(dtm);
        tblStuDetails.getTableHeader().setFont(new Font("", Font.BOLD, 14));
        tblStuDetails.setRowHeight(25);

        scrollPane = new JScrollPane(tblStuDetails);
        add("Center", scrollPane);

        // Bottom Button Panel
        bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnBackToHome = new JButton("<- BACK TO HOME PAGE");
        btnBackToHome.setFont(new Font("", Font.BOLD, 18));
        btnBackToHome.addActionListener(e -> {
            dispose();
            new MainForm(studentList).setVisible(true);
        });
        bottomPanel.add(btnBackToHome);
        add("South", bottomPanel);

        populateTable();
    }

    private void populateTable() {
        Student[] students = studentList.toStudentArray();

        // Sort alphabetically by student name
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - i - 1; j++) {
                if (students[j].getName().compareToIgnoreCase(students[j + 1].getName()) > 0) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < students.length; i++) {
            Student s = students[i];
            double prfGPA = studentList.getPrfGPA(s.getPrfMarks());
            double dbmsGPA = studentList.getDbmsGPA(s.getDbmsMarks());
            double gpa = studentList.calculateGPA(prfGPA, dbmsGPA);

            Object[] row = {
                i + 1,
                s.getRegNo(),
                s.getName(),
                s.getNic(),
                s.getPrfMarks(),
                s.getDbmsMarks(),
                String.format("%.2f", gpa)
            };
            dtm.addRow(row);
        }
    }
}
