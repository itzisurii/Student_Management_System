import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class AddStudent extends JFrame{
	private JLabel lblTitle;
	
	private JButton btnAdd;
	private JButton btnCancel;
	
	private JLabel lblBatchNo;
	private JLabel lblNic;
	private JLabel lblName;
	private JLabel lblLectureMode;
	private JLabel lblPrfMarks;
	private JLabel lblDbmsMarks;
	
	private JTextField txtBatchNo;
	private JTextField txtNic;
	private JTextField txtName;
	private JTextField txtLectureMode;
	private JTextField txtPrfMarks;
	private JTextField txtDbmsMarks;
	
	private JPanel lblPanel;
	private JPanel txtPanel;
	private JPanel btnPanel;
	
	StudentList studentList;
	
	public void clearTxtField(JTextField txtBar){
		txtBar.setText("");
	}
	
	AddStudent(StudentList studentList){
		this.studentList=studentList;
		setSize(550,400);
		setTitle("Add Student");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		lblTitle=new JLabel("Add Student");
		lblTitle.setFont(new Font("",1,35));
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(0, 0, 128));
		add("North",lblTitle);
		
		JPanel buttonPanel=new JPanel(new FlowLayout(FlowLayout.RIGHT));
		btnAdd=new JButton("Add Student");
		btnAdd.setFont(new Font("",1,18));
		btnAdd.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				String nic=txtNic.getText();
				String name=txtName.getText();
				int prfMarks=Integer.parseInt(txtPrfMarks.getText());
				int dbmsMarks=Integer.parseInt(txtDbmsMarks.getText());
				int lecMode=Integer.parseInt(txtLectureMode.getText());
				int batchNo=Integer.parseInt(txtBatchNo.getText());
				String regNo=studentList.generateID(lecMode,batchNo);
				
				Student student=new Student(regNo, nic, name,prfMarks,dbmsMarks);
				studentList.addStudent(student);
				studentList.writeTheFile(regNo, nic, name, prfMarks,dbmsMarks);
				dispose();
				new AddedStudentShow(studentList,regNo,name).setVisible(true);

			}
		});
		buttonPanel.add(btnAdd);
				
		buttonPanel.add(btnAdd);
		btnCancel=new JButton("Cancel");
		btnCancel.setFont(new Font("",1,18));
		//btnCanel.addActionListener(new ActionListener(){
		buttonPanel.add(btnCancel);
		
		add("South",buttonPanel);
		
		JPanel labelPanel=new JPanel(new GridLayout(6,1,1,4));
		lblBatchNo=new JLabel("Batch Number");
		lblBatchNo.setFont(new Font("",1,18));
		labelPanel.add(lblBatchNo);
	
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
		
		lblLectureMode=new JLabel("Lecture Mode");
		lblLectureMode.setFont(new Font("",1,18));
		labelPanel.add(lblLectureMode);
		
		add("West",labelPanel);
		
		JPanel textPanel=new JPanel(new GridLayout(6,1,1,4));
		txtBatchNo=new JTextField(5);
		txtBatchNo.setFont(new Font("",1,18));
		textPanel.add(txtBatchNo);
		
		txtNic=new JTextField(10);
		txtNic.setFont(new Font("",1,18));
		txtNic.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				String nic = txtNic.getText();
				boolean validateNic= studentList.validateNic(nic);
				if(validateNic==false){
					JOptionPane.showMessageDialog(null,"You entered the NIC in a wrong formate ! ","Error",JOptionPane.ERROR_MESSAGE);
					clearTxtField(txtNic);
				}
				int nicIndex = studentList.checkNicNo(nic);
				if(nicIndex!=-1){
					JOptionPane.showMessageDialog(null,"This Student is already added to the system...","Error",JOptionPane.ERROR_MESSAGE);
					clearTxtField(txtNic);
				}
			}
		});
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
		
		txtLectureMode=new JTextField(6);
		txtLectureMode.setFont(new Font("",1,18));
		textPanel.add(txtLectureMode);
		
		add("Center",textPanel);
	}
}

