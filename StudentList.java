import java.io.*;
import java.util.*;
class StudentList{
	private Student[] studentArray;
	private int nextIndex;
	private int initCapacity;
	private double loadFact;
	
//-------------------------------CONSTRUCTOR-------------------------------//
	
	StudentList(int initCapacity, double loadFact){
		this.initCapacity = initCapacity;
		this.loadFact = loadFact;
		nextIndex = 0;
		studentArray = new Student[initCapacity];
		splitFile();
	}

//--------------------------SPLIT THE FILE TO THE ARRAY--------------------------//

	public void splitFile(){
		File studentFile=new File("Student.txt");
		try{
			Scanner input=new Scanner(studentFile);
			while(input.hasNext()){
				String line=input.nextLine();
				String rowData[]=line.split(",");
				
				if(rowData.length<5) {
					continue;
				}
				
				String regNo=rowData[0].trim();
				String nic=rowData[1].trim();
				String name=rowData[2].trim();
				int prfMark=Integer.parseInt(rowData[3].trim());
				int dbmsMark=Integer.parseInt(rowData[4].trim());
				
				Student student=new Student(regNo,nic,name,prfMark,dbmsMark);
				addStudent(student);
			}
			input.close();
		}catch(IOException ex){
			System.out.println(ex.getMessage());
		}
	}

//-------------------------EXTEND STUDENT ARRAY-------------------------//

	public void extendStudentArray(){
		Student[] tempStudentArray = new Student[studentArray.length+(int)(studentArray.length*loadFact)];
		
		for(int i=0; i<studentArray.length; i++){
			tempStudentArray[i] = studentArray[i];
		}
		studentArray = tempStudentArray;
	}
	
//--------------------------SIZE----------------------------//
	public int size(){
		return nextIndex;
	}
	
//------------------------ADD STUDENT-----------------------//

	public void addStudent(Student student){
		if(nextIndex==studentArray.length){
			extendStudentArray();
		}
		studentArray[nextIndex] = student;
		nextIndex++;
	}
	
//-----------------------WRITE THE FILE-------------------------//

	public void writeTheFile(String regNo, String nic, String name, int prfMarks, int dbmsMarks){
		String rowData = regNo+","+nic+","+name+","+prfMarks+","+dbmsMarks+"\n";
		
		try{
			FileWriter fw = new FileWriter("Student.txt",true);
			fw.write(rowData);
			fw.close();
		}catch(IOException ex){
			System.out.println("Error writing file: " + ex.getMessage());
		}
		/*Student student = new Student(regNo, nic,name,prfMarks,dbmsMarks);
		addStudent(student);
		printArray();*/
	}
//--------------------------PRINT ARRAY--------------------------

	public void printArray(){
		for(int i=0; i<studentArray.length; i++){
			System.out.println((i+1)+") "+studentArray[i]);
		}
		System.out.println("\nArray size : "+nextIndex);
	}
	
//------------------------CHECK NIC NUMBER------------------------
	
	public int checkNicNo(String nic){
		
		int nicIndex = -1;
		
		for(int i = 0; i < nextIndex; i++){
			if(studentArray[i].getNic().equals(nic)){
				nicIndex = i;
			}
		}
		return nicIndex;
	}
	
//-----------------------VALDATE NIC NUMBER--------------------------

	public boolean validateNic(String nic){
		boolean valid=false;
		for(int i=0;i<nic.length();i++){
			if(Character.isDigit(nic.charAt(i))){
				valid=true;
			}else{
				valid=false;
			}
		}
		return valid;
	}
	
//--------------------------GENERATE ID--------------------------//

	/*public String generateID(int lecMode, int batchNo){ 
		
		if(nextIndex==0){
				return lecMode==1 ? "PR24"+batchNo+"001" : "OR24"+batchNo+"001";
			}
			String lastRegNo=studentArray[nextIndex-1].getRegNo();
			int lastNoInt=Integer.parseInt(lastRegNo.substring(7));
			return lecMode==0 ? String.format("OR24%d%03d",batchNo,lastNoInt+1):String.format("PR24%d%03d",batchNo,lastNoInt+1);
	}*/
	
	public String generateID(int lecMode, int batchNo) {
    String prefix = (lecMode == 1) ? "PR24" : "OR24";
    String batchPart = String.format("%02d", batchNo); // Pad batchNo like "01", "02"
    
    int max = 0;
    

    // Scan all existing students to find the max number for this mode and batch
    for (int i = 0; i < nextIndex; i++) {
        Student s = studentArray[i];
        String regNo = s.getRegNo();
        if (regNo.startsWith(prefix + batchPart) && regNo.length() >= 10) {
            try {
                int num = Integer.parseInt(regNo.substring(7)); // last 3 digits
                if (num > max) {
                    max = num;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid regNo format found: " + regNo);
            }
        }
    }

    // Generate next number
		int next = max + 1;
		return prefix + batchPart + String.format("%03d", next);
	}

		
	
//------------------------GET STUDENT--------------------------
	public Student getStudent(String regNo){
		for(int i=0; i<nextIndex; i++){
			if(studentArray[i].getRegNo().equalsIgnoreCase(regNo)){
				return studentArray[i];
			}
		}
		return null;
	}
	
//-----------------------SEARCH STUDENT----------------------------//

	public int searchStudent(String regNo){
		for(int i=0; i<nextIndex; i++){
			if(studentArray[i].getRegNo().equals(regNo)){
				return i;
			}
		}
		return -1;
	}
	
//------------------------- VALIDATE NAME--------------------------//
	public boolean validateName(String name){
		for(int i=0; i<name.length(); i++){
			if(Character.isDigit(name.charAt(i))){
				return false;
			}
		}
		return true;
	}
	
//--------------------REWRITE THE STUDENT.TXT FILE--------------------//
	/*public void updateTxtfile(){
		File studentFile=new File("Student.txt");
		studentFile.delete();
		
		try{
			FileWriter fw=new FileWriter("Student.txt",true);
			for(int i=0; i<nextIndex; i++){
				Student student=getStudent(studentArray[i].getRegNo());
				fw.write(student+"\n");
			}	
			fw.close();
		}catch(IOException ex){
			
		}
	}*/
	
	public void updateTxtfile() {
	try {
		FileWriter fw = new FileWriter("Student.txt", false); // false = overwrite
		for (int i = 0; i < nextIndex; i++) {
			Student student = studentArray[i];
			if (student != null) {
				String row = student.getRegNo() + "," + student.getNic() + "," +
				             student.getName() + "," + student.getPrfMarks() + "," +
				             student.getDbmsMarks();
				fw.write(row + "\n");
			}
		}
		fw.close();
	} catch (IOException ex) {
		System.out.println("Error updating file: " + ex.getMessage());
	}
}

	

//--------------------------UPDATE STUDENT--------------------------//
	public boolean updateStudent(String regNo,String nic,String name, int prfMarks, int dbmsMarks){
		
		Student s1=getStudent(regNo);
		if(s1==null){
			return false;
		}else{
			s1.setNic(nic);
			s1.setName(name);
			s1.setPrfMarks(prfMarks);
			s1.setDbmsMarks(dbmsMarks);
			return true;
		}
	}
	
//-------------------------GET PRF GPA--------------------------//
	public double getPrfGPA(int prfMarks){
		
		double prfMarksGPA=0;
		
		if(prfMarks==-1){
			prfMarksGPA=0;
		}else if(prfMarks==-2){
			prfMarksGPA=0;
		}else if(prfMarks==20){
			prfMarksGPA=0.70;
		}else if(prfMarks<=29){
			prfMarksGPA=0.70;
		}else if(prfMarks<=39){
			prfMarksGPA=1.00;
		}else if(prfMarks<=44){
			prfMarksGPA=1.30;
		}else if(prfMarks<=49){
			prfMarksGPA=1.70;
		}else if(prfMarks<=54){
			prfMarksGPA=2.00;
		}else if(prfMarks<=59){
			prfMarksGPA=2.30;
		}else if(prfMarks<=64){
			prfMarksGPA=2.70;
		}else if(prfMarks<=69){
			prfMarksGPA=3.00;
		}else if(prfMarks<=74){
			prfMarksGPA=3.30;
		}else if(prfMarks<=79){
			prfMarksGPA=3.70;
		}else if(prfMarks<=89){
			prfMarksGPA=4.00;
		}else if(prfMarks<=100){
			prfMarksGPA=4.25;
		}
		return prfMarksGPA;
	}
	
//---------------------------GET DBMS GPA----------------------------//
	public double getDbmsGPA(int dbmsMarks){
		
		double dbmsMarksGPA=0;
		
		if(dbmsMarks==-1){
			dbmsMarksGPA=0;
		}else if(dbmsMarks==-2){
			dbmsMarksGPA=0;
		}else if(dbmsMarks==20){
			dbmsMarksGPA=0.70;
		}else if(dbmsMarks<=29){
			dbmsMarksGPA=0.70;
		}else if(dbmsMarks<=39){
			dbmsMarksGPA=1.00;
		}else if(dbmsMarks<=44){
			dbmsMarksGPA=1.30;
		}else if(dbmsMarks<=49){
			dbmsMarksGPA=1.70;
		}else if(dbmsMarks<=54){
			dbmsMarksGPA=2.00;
		}else if(dbmsMarks<=59){
			dbmsMarksGPA=2.30;
		}else if(dbmsMarks<=64){
			dbmsMarksGPA=2.70;
		}else if(dbmsMarks<=69){
			dbmsMarksGPA=3.00;
		}else if(dbmsMarks<=74){
			dbmsMarksGPA=3.30;
		}else if(dbmsMarks<=79){
			dbmsMarksGPA=3.70;
		}else if(dbmsMarks<=89){
			dbmsMarksGPA=4.00;
		}else if(dbmsMarks<=100){
			dbmsMarksGPA=4.25;
		}
		return dbmsMarksGPA;
	}

//----------------------CALCULATE STUDENT GPA----------------------//
	public double calculateGPA(double prfMarksGPA,double dbmsMarksGPA){
		
		double studentGPA=(prfMarksGPA+dbmsMarksGPA)/2;
		 return studentGPA;
	}
	
//-------------------------DELETE STUDENT-------------------------//
	public void deleteStudent(String regNo){
		int regIndex=searchStudent(regNo);
		if(regIndex>=0 && regIndex<nextIndex){
			
			for(int i=regIndex; i<nextIndex-1; i++){
				studentArray[i]=studentArray[i+1];
			}
			nextIndex--;
		}
	}
	
//--------------------------TEMP STUDENT ARRAY---------------------------//
	public Student[] toStudentArray(){
		Student[] tempStudentArray = new Student[nextIndex];
		for(int i=0; i<nextIndex; i++){
			tempStudentArray[i]=studentArray[i];
		}
		return tempStudentArray;
	}
	
}		
