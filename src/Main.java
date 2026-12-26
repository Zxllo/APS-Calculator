import java.util.Scanner;
import java.util.ArrayList;
 
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated mehod stub
		Scanner input= new Scanner(System.in);
		ArrayList<Subject> subjects = new ArrayList<>();
		Integer totalAps=0;
		
		for(int i=1;i<=6;i++)
		{
			
			
			
			System.out.print("What is the Subject Name");
			
			String name=input.nextLine();
			
			System.out.print("What is the  mark for "+ name +":");
			Integer Mark =input.nextInt();
			input.nextLine();
			Subject subject=new Subject(name,Mark);
			subjects.add(subject);
			
		}
		System.out.println();
		System.out.print("-----Your APS----");
		
		for(Subject subject:subjects)
		{
			System.out.println(subject.Name +":"+ subject.mark+":"+"%=Level"+ subject.getMarks());
			totalAps+=subject.getMarks();
	
		}
		System.out.print("your Total APS is:"+ totalAps);
		input.close();

	}

}
