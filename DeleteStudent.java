import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class DeleteStudent extends JFrame{
	private JLabel lblTitle;

	private JButton btnSearch;
	private JButton btnDelete;
	private JButton btnCancel;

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
	
	private StudentList studentList;
	
	public void clearTxtField(JTextField txtBar){
		txtBar.setText("");
	}
	
	DeleteStudent(StudentList studentList){
		this.studentList=studentList;
		setSize(550,400);
		setTitle("Delete Student");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		lblTitle=new JLabel("Delete Student");
		lblTitle.setFont(new Font("",1,35));
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(0, 0, 128));
		add("North",lblTitle);
		
		JPanel buttonPanel=new JPanel(new FlowLayout(FlowLayout.RIGHT));
		btnCancel=new JButton("Cancel");
		btnCancel.setFont(new Font("",1,18));
		btnCancel.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new StudentManagement(studentList).setVisible(true);
			}
		});
		buttonPanel.add(btnCancel);
		
		btnDelete=new JButton("Delete");
		btnDelete.setFont(new Font("",1,18));
		btnDelete.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				String regNo = txtRegNo.getText();
				studentList.deleteStudent(regNo);
				studentList.updateTxtfile();
				JOptionPane.showMessageDialog(null,"Customer Deletes Successfully");
				clearTxtField(txtRegNo);
				clearTxtField(txtName);
				clearTxtField(txtNic);
				clearTxtField(txtPrfMarks);
				clearTxtField(txtDbmsMarks);
				clearTxtField(txtGpa);
				studentList.printArray();
			}
		});
		buttonPanel.add(btnDelete);
		
		add("South",buttonPanel);
		
		JPanel centerPanel=new JPanel(new GridLayout(6,2));

		txtRegNo=new JTextField(5);
		txtRegNo.setFont(new Font("",1,18));
		centerPanel.add(txtRegNo);
		
		btnSearch=new JButton("SEARCH");
		btnSearch.setFont(new Font("",1,18));
		btnSearch.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				String regNo = txtRegNo.getText();
				Student s1 =studentList.getStudent(regNo);
				
				if(s1==null){
					JOptionPane.showMessageDialog(null,"There isn't a Student in this ID...", "Error", JOptionPane.ERROR_MESSAGE);
					clearTxtField(txtRegNo);
				}else{
					lblName.setVisible(true);
					txtName.setVisible(true);
					lblNic.setVisible(true);
					txtNic.setVisible(true);
					lblprfMarks.setVisible(true);
					txtPrfMarks.setVisible(true);
					lbldbmsMarks.setVisible(true);
					txtDbmsMarks.setVisible(true);
					lblgpa.setVisible(true);
					txtGpa.setVisible(true);
					
					txtName.setText(s1.getName());
					txtNic.setText(s1.getNic());
					txtPrfMarks.setText(String.valueOf(s1.getPrfMarks()));
					txtDbmsMarks.setText(String.valueOf(s1.getDbmsMarks()));
					double prf = s1.getPrfMarks();
					double dbms = s1.getDbmsMarks();
					double gpa = studentList.calculateGPA(prf,dbms);
					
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
		
		
	
		add("Center",centerPanel);
	}
}


