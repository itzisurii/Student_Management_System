import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class ViewStudent extends JFrame{
	private JLabel lblTitle;

	private JButton btnSearch;
	private JButton btnBackToHome;

	private JLabel lblRegNo;
	private JLabel lblName;
	private JLabel lblNic;
	private JLabel lblprfMarks;
	private JLabel lbldbmsMarks;
	private JLabel lblgpa;

	private JTextField txtRegNo; 
	private JTextField txtName;
	private JTextField txtNic;
	private JTextField txtPrfMarks;
	private JTextField txtDbmsMarks;
	private JTextField txtGpa;
	
	private JPanel bottomPanel;
	
	private StudentList studentList;
	
	public void clearTxtField(JTextField txtBar){
		txtBar.setText("");
	}
	
	ViewStudent(StudentList studentList){
		this.studentList=studentList;
		setSize(550,400);
		setTitle("View Student");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		lblTitle=new JLabel("View Student");
		lblTitle.setFont(new Font("",1,35));
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(0, 0, 128));
		add("North",lblTitle);
		
		JPanel centerPanel=new JPanel(new GridLayout(6,2));

		txtRegNo=new JTextField(5);
		txtRegNo.setFont(new Font("",1,18));
		centerPanel.add(txtRegNo);
		
		btnSearch=new JButton("SEARCH");
		btnSearch.setFont(new Font("",1,18));
		btnSearch.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				String regNo = txtRegNo.getText().trim();
				Student s1 = studentList.getStudent(regNo);
				if(s1==null){
					JOptionPane.showMessageDialog(null, "Student not fount", "Error", JOptionPane.ERROR_MESSAGE);
					clearTxtField(txtRegNo);
				}else{
					txtName.setText(s1.getName());
					txtNic.setText(s1.getNic());
					txtPrfMarks.setText(String.valueOf(s1.getPrfMarks()));
					txtDbmsMarks.setText(String.valueOf(s1.getDbmsMarks()));
					double gpa = studentList.calculateGPA(s1.getPrfMarks(), s1.getDbmsMarks());
					txtGpa.setText(String.format("%.2f", gpa));
				}
			}
		});
		centerPanel.add(btnSearch);
		
		lblName=new JLabel("Name");
		lblName.setFont(new Font("",1,18));
		centerPanel.add(lblName);	
				
		txtName=new JTextField(5);
		txtName.setFont(new Font("",1,18));
		centerPanel.add(txtName);
		
		lblNic=new JLabel("NIC");
		lblNic.setFont(new Font("",1,18));
		centerPanel.add(lblNic);
		
		txtNic=new JTextField(5);
		txtNic.setFont(new Font("",1,18));
		centerPanel.add(txtNic);	

		lblprfMarks=new JLabel("PRF Marks");
		lblprfMarks.setFont(new Font("",1,18));
		centerPanel.add(lblprfMarks);
		
		txtPrfMarks=new JTextField(5);
		txtPrfMarks.setFont(new Font("",1,18));
		centerPanel.add(txtPrfMarks);
		
		lbldbmsMarks=new JLabel("DBMS Marks");
		lbldbmsMarks.setFont(new Font("",1,18));
		centerPanel.add(lbldbmsMarks);
		
		txtDbmsMarks=new JTextField(5);
		txtDbmsMarks.setFont(new Font("",1,18));
		centerPanel.add(txtDbmsMarks);
		
		lblgpa=new JLabel("GPA");
		lblgpa.setFont(new Font("",1,18));
		centerPanel.add(lblgpa);
		
		txtGpa=new JTextField(5);
		txtGpa.setFont(new Font("",1,18));
		centerPanel.add(txtGpa);
		
		JPanel buttonPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		
		btnBackToHome=new JButton("<- BACK TO HOME PAGE");
		btnBackToHome.setFont(new Font("",1,18));
		btnBackToHome.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new MainForm(studentList).setVisible(true);
			}
		});
		//bottomPanel.add(btnBackToHome);
		add("South",buttonPanel);
		buttonPanel.add(btnBackToHome);
	
		add("Center",centerPanel);

	}
}

