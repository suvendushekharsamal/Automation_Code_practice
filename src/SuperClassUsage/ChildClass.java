package SuperClassUsage;

public class ChildClass extends Parent {

	public ChildClass(int number) {
		super(number);
		super.parentMethod();
		String str=super.name;

	}
	
	public int childMethod() {
		System.out.println("It is child class method");
		 
		return 10;
	}

	public static void main(String[] args) {
		
		ChildClass cc=new ChildClass(13);
			cc.childMethod();
	}

}
