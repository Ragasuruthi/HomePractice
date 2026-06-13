package javatrain;
public class studentdetails {

	public static void main(String[] args) {
		Student st=new Student();
		st.name="Ragasuruthi";
		st.rollno=122;
		st.mark[0]=90;
		st.mark[1]=94;
		st.mark[2]=98;
		st.mark[3]=99;
		st.display();
		System.out.println(st.calculateTotal());
	}
}
