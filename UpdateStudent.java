import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class UpdateStudent extends JFrame{
	private JLabel lblTitle;
	
	private JButton btnUpdate;
	private JButton btnCancel;
	private JButton btnSearch;

	private JLabel lblNic;
	private JLabel lblName;
	private JLabel lblRegNo;
	private JLabel lblPrfMarks;
	private JLabel lblDbmsMarks;
	
	private JTextField txtRegNo;
	private JTextField txtNic;
	private JTextField txtName;
	private JTextField txtPrfMarks;
	private JTextField txtDbmsMarks;
	
	StudentList studentList;

	UpdateStudent(StudentList studentList){
		this.studentList=studentList;
		setSize(550,400);
		setTitle("Update Student");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		lblTitle=new JLabel("Update Student");
		lblTitle.setFont(new Font("",1,35));
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(0, 0, 128));
		add("North",lblTitle);
		
		
		JPanel buttonPanel=new JPanel(new FlowLayout(FlowLayout.RIGHT));
		btnUpdate=new JButton("Update Student");
		btnUpdate.setFont(new Font("",1,18));
		btnUpdate.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				String regNo = txtRegNo.getText();
				String nic = txtNic.getText();
				String name = txtName.getText();
				int prfMarks = Integer.parseInt(txtPrfMarks.getText());
				int dbmsMarks = Integer.parseInt(txtDbmsMarks.getText());
				boolean isUpdate=studentList.updateStudent(regNo,nic,name,prfMarks,dbmsMarks);
				if(isUpdate){
					studentList.printArray();
					studentList.updateTxtfile();
					dispose();
					new UpdateStudentShow(studentList,regNo,name).setVisible(true);
				}else{
					JOptionPane.showMessageDialog(null, "Student not fount. Updated failed.");
				}
			}
		});
		buttonPanel.add(btnUpdate);
		
		btnCancel=new JButton("Cancel");
		btnCancel.setFont(new Font("",1,18));
		btnCancel.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				new StudentManagement(studentList).setVisible(true);
			}
		});
		buttonPanel.add(btnCancel);
		
		add("South",buttonPanel);
		
		
		JPanel labelPanel=new JPanel(new GridLayout(5,1,1,4));
		txtRegNo=new JTextField(15);
		txtRegNo.setFont(new Font("",1,18));
		labelPanel.add(txtRegNo);
		
		lblNic=new JLabel("NIC");
		lblNic.setFont(new Font("",1,18));
		labelPanel.add(lblNic);
		
		lblName=new JLabel("Name");
		lblName.setFont(new Font("",1,18));
		labelPanel.add(lblName);
		
		lblPrfMarks=new JLabel("PRF Marks");
		lblPrfMarks.setFont(new Font("",1,18));
		labelPanel.add(lblPrfMarks);
		
		lblDbmsMarks=new JLabel("DBMS Marks");
		lblDbmsMarks.setFont(new Font("",1,18));
		labelPanel.add(lblDbmsMarks);
		
		add("West",labelPanel);
		
		JPanel textPanel=new JPanel(new GridLayout(5,1,1,4));
		
		btnSearch=new JButton("Search");
		btnSearch.setFont(new Font("",1,18));
		btnSearch.addActionListener(new ActionListener (){
			public void actionPerformed(ActionEvent evt){
				String id = txtRegNo.getText();
				Student student = studentList.getStudent(id);
				
				if(student==null){
					JOptionPane.showMessageDialog(null,id+" not found..");
				}else{
					txtName.setText(student.getName());
					txtNic.setText(student.getNic());
					txtPrfMarks.setText(""+student.getPrfMarks());
					txtDbmsMarks.setText(""+student.getDbmsMarks());
				}
			}
		});
		textPanel.add(btnSearch);
		
		txtNic=new JTextField(10);
		txtNic.setFont(new Font("",1,18));
		textPanel.add(txtNic);
		
		txtName=new JTextField(12);
		txtName.setFont(new Font("",1,18));
		textPanel.add(txtName);
		
		txtPrfMarks=new JTextField(12);
		txtPrfMarks.setFont(new Font("",1,18));
		textPanel.add(txtPrfMarks);
		
		txtDbmsMarks=new JTextField(12);
		txtDbmsMarks.setFont(new Font("",1,18));
		textPanel.add(txtDbmsMarks);
		
		add("Center",textPanel);
	}
}

