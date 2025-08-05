class StartMain{
	public static void main(String args []){
		
		StudentList stuOb = new StudentList(100,0.5);
		
		new MainForm(stuOb).setVisible(true);
	}
}

