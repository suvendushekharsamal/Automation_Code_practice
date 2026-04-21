import java.util.Scanner;

public class CheckPrime {
	 public static void main(String[] args) {
	 boolean val=true;
     Scanner sc=new Scanner(System.in);
     int num=sc.nextInt();
     if(num==1 || num==2){
         System.out.println(num + " it's prime");
         return;
     }
//     else if(num==2){
//         System.out.println(num + " it's prime");
//         return;
//     }
     else{
         for(int i=2; i<=num/2;i++){
             if(num%i==0){
                val=false;
                break;
             }
             else {
                val=true;
             }
         }
     
     }
       if(val){
           System.out.println(num + " it is a prime no.");
       }
       else{
           
           System.out.println(num + " it is not prime ");
       }
   }
   }