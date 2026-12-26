
public class Subject {
	String Name;
	Integer mark=0;
	
	public Subject(String name,Integer mark) {
		this.Name=name;
		this.mark=mark;
	}
	 
	
	
	
	public int getMarks()
	{
		if (mark>=80) {
			return 7;
		}
		else if(mark>=70){
			return 6;
			
		}
		else if(mark>=60){
			return 5;
			
		}else if(mark>=50){
			return 4;
			
		}
		else if(mark>=40){
			return 3;
			
		}else if(mark>=30){
			return 2;
			
		}else {
			return 1;
		}
		
		
		
	}

}
