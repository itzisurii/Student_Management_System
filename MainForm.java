import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
class MainForm extends JFrame{
		JLabel titleLabel;
		JButton StudentMng;
		JButton ViewReport;
		
		ImageIcon icon;
		JLabel imageLabel;
		
		JPanel btpanel;
		StudentList studentList;
		
	MainForm(StudentList studentList){
		this.studentList=studentList;
		setSize(550,400);
		setTitle("iCET Learning Management System");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		getContentPane().setBackground (Color.WHITE);
		
		titleLabel=new JLabel();
		titleLabel.setText("Learning Management System");
		titleLabel.setFont(new Font("",1,25));
		titleLabel.setHorizontalAlignment(JLabel.CENTER);
		titleLabel.setForeground(Color.WHITE);
		titleLabel.setOpaque(true);
		titleLabel.setBackground(new Color(0, 0, 128));
		add("North",titleLabel);
		
		ImageIcon icon= new ImageIcon("iCET.png");
		imageLabel = new JLabel(icon);
		add("West",imageLabel);

		
		btpanel= new JPanel(new GridLayout(2,1));
		
		StudentMng=new JButton("Student Management");
		StudentMng.setFont(new Font("",1,25));
		StudentMng.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new StudentManagement(studentList).setVisible(true);
			}
		});
		btpanel.add(StudentMng);
		
		ViewReport=new JButton("View Student Report");
		ViewReport.setFont(new Font("",1,25));
		ViewReport.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new ViewAllStudentReport(studentList).setVisible(true);
			}
		});
		btpanel.add(ViewReport);
		
		
		add("East",btpanel);
	}
}
