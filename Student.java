//----------------------------------------STUDENT CLASS----------------------------------------
import java.io.*;
import java.util.*;
class Student{
    private String regNo;
    private String nic;
    private String name;
    private int prfMarks;
    private int dbmsMarks;
    Student(String id, String name, int prfMarks, int dbmsMarks){
		this.regNo = id;
		this.name = name;
		this.prfMarks = prfMarks;
		this.dbmsMarks = dbmsMarks;
	}

//SETTERS----------------------------------------

    public void setRegNo(String regNo){
        this.regNo=regNo;
    }

    public void setNic(String nic){
        this.nic=nic;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setPrfMarks(int prfMarks){
        this.prfMarks=prfMarks;
    }

    public void setDbmsMarks(int dbmsMarks){
        this.dbmsMarks=dbmsMarks;
    }

 //GETTERS----------------------------------------

    public String getRegNo(){
        return regNo;
    }

    public String getNic(){
        return nic;
    }

    public String getName(){
        return name;
    }

    public int getPrfMarks(){
        return prfMarks;
    }

    public int getDbmsMarks(){
        return dbmsMarks;
    }

    public Student(String regNo, String nic, String name, int prfMarks, int dbmsMarks){
        this.regNo=regNo;
        this.nic=nic;
        this.name=name;
        this.prfMarks=prfMarks;
        this.dbmsMarks=dbmsMarks;
    }
    public String toString(){
		return regNo+" - "+nic+" - "+name+" - "+prfMarks+" - "+dbmsMarks;
	}
}
