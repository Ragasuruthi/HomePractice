package javatrain;
import java.util.*;
class member{
	private String name;
	private int rollno;
	private String result;
	
	public void setValue(String name,int rollno,String result ) {   //setter method
		this.name=name;
		this.rollno=rollno;
		this.result=result;
	}
	public String getname() {
		return name;
	}
	public String getresult() {
		return result;
	}
	public int getroll(){
		return rollno;
	}
}
public class pillarencapsule {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		member st=new member();
		st.setValue("sur",14,"pass");
		System.out.println("Name " + st.getname());
		System.out.println("Result " + st.getresult());
        System.out.println("Roll No: " + st.getroll());
        
		
	}

}
