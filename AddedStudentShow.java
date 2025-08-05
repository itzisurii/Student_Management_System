import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class AddedStudentShow extends JFrame{

	JLabel lblMsg;
	
	JButton btnBack;
	JButton btnAddNew;
	
	JPanel btnPanel;
	
	String regNo;
	String name;
	
	StudentList studentList;
	
	AddedStudentShow(StudentList studentList,String regNo,String name){
		this.studentList=studentList;
		this.regNo=regNo;
		this.name=name;
		setSize(750,500);
		setTitle("Student Added");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		
		//((JComponent) getContentPane()).setBorder(BorderFactory.createLineBorder(new Color(50, 160, 50), 10));
		getContentPane().setBackground(new Color(0, 0, 128));
		
		lblMsg=new JLabel();
		lblMsg.setText(name+" Added Successfully -> "+regNo);
		lblMsg.setHorizontalAlignment(JLabel.CENTER);
		lblMsg.setFont(new Font("",1,30));
		lblMsg.setForeground(Color.WHITE);
		add("Center",lblMsg);
		
		JPanel btnPanel = new JPanel(new GridLayout(1,2));
		
		btnBack=new JButton("<- BACK TO HOME PAGE");
		btnBack.setFont(new Font("",1,15));
		btnBack.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new MainForm(studentList).setVisible(true);
			}
		});
		btnPanel.add(btnBack);
		
		btnAddNew=new JButton("ADD NEW STUDENT");
		btnAddNew.setFont(new Font("",1,15));
		btnAddNew.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new AddStudent(studentList).setVisible(true);
			}
		});
		btnPanel.add(btnAddNew);
		
		add("South",btnPanel);
	}
}

