
public class Java_StringBuilder {

	public static void main(String[] args) {


		String str="Hanuman";
		System.out.println(str);
        System.out.println(str.charAt(3));
        StringBuilder stb1=new StringBuilder(str);

        StringBuilder stb=new StringBuilder("Bajrangbali");
        System.out.println(stb.capacity());
        System.out.println(stb.hashCode());
        System.out.println(stb.charAt(3));

		//if u want to change the charecter in string
        stb.setCharAt(1, 'A');
        System.out.println(stb);
        
        //if u want to incert the charecter in string
        stb.insert(0, 'B');
        System.out.println(stb);
        
        //if u want to delete the charecter in string
        stb.delete(0, 1);
        stb.setCharAt(1, 'a');
        System.out.println(stb);
     

	}

}
