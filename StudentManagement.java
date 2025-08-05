import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
class StudentManagement extends JFrame{
		JLabel titleLabel;
		JButton addStudent;
		JButton updateStudent;
		JButton viewStudentProfile;
		JButton deleteStudentProfile;
		JButton backToHomePage;
		
		ImageIcon icon;
		JLabel imageLabel;
		
		JPanel btpanel;
		JPanel bottomPanel;
		StudentList studentList;
		
	StudentManagement(StudentList studentList){
		this.studentList=studentList;
		setSize(550,400);
		setTitle("Student Management System");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		getContentPane().setBackground (Color.WHITE);
		
		titleLabel=new JLabel();
		titleLabel.setText("Student Management");
		titleLabel.setFont(new Font("",1,25));
		titleLabel.setHorizontalAlignment(JLabel.CENTER);
		titleLabel.setForeground(Color.WHITE);
		titleLabel.setOpaque(true);
		titleLabel.setBackground(new Color(0, 0, 128));
		add("North",titleLabel);
		
		ImageIcon icon= new ImageIcon("iCET.png");
		imageLabel = new JLabel(icon);
		add("West",imageLabel);

		btpanel= new JPanel(new GridLayout(4,1,4,4));
		
		addStudent=new JButton("Add Student");
		addStudent.setFont(new Font("",1,25));
		addStudent.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new AddStudent(studentList).setVisible(true);
			}
		});
		btpanel.add(addStudent);
		
		updateStudent=new JButton("Update Student");
		updateStudent.setFont(new Font("",1,25));
		updateStudent.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new UpdateStudent(studentList).setVisible(true);
			}
		});
		btpanel.add(updateStudent);
		
		viewStudentProfile=new JButton("View Student Profile");
		viewStudentProfile.setFont(new Font("",1,25));
		viewStudentProfile.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new ViewStudent(studentList).setVisible(true);
			}
		});
		btpanel.add(viewStudentProfile);
		
		deleteStudentProfile=new JButton("Delete Student Profile");
		deleteStudentProfile.setFont(new Font("",1,25));
		deleteStudentProfile.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new DeleteStudent(studentList).setVisible(true);
			}
		});
		btpanel.add(deleteStudentProfile);
			
		add("East",btpanel);
		
		JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		
		backToHomePage= new JButton("<- Back to Home Page");
		backToHomePage.setFont(new Font("",1,20));
		backToHomePage.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new MainForm(studentList).setVisible(true);
			}
		});
		bottomPanel.add(backToHomePage);
		
		add("South",bottomPanel);
	}
}
