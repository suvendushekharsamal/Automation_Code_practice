
public class findFactorial {
	 public static int Factorial(int num){
		    //  if(num ==1){
		    //      return 1;
		    //  }
		    //  else if(num==2){
		    //      return 2;
		    //  }
		    //  else{
		    //  return num * Factorial(num-1);
		    //  }
		     return (num==1) ? 1: num*Factorial(num-1);
		 }
		  public static void main(String args[]){
		  System.out.println(Factorial(6));
		    }
		    }
