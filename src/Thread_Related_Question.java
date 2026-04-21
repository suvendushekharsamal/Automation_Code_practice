 

//Thread to print even numbers
class EvenThread extends Thread {
 @Override
 public void run() {
     for (int i = 0; i <= 20; i++) {
         if (i % 2 == 0) {
             System.out.println("Even: " + i);
         }
     }
 }
}

//Thread to print odd numbers
class OddThread extends Thread {
 @Override
 public void run() {
     for (int i = 0; i <= 20; i++) {
         if (i % 2 != 0) {
             System.out.println("Odd: " + i);
         }
     }
 }
}

//Main class
public class Thread_Related_Question {
 public static void main(String[] args) {
     EvenThread even = new EvenThread();
     OddThread odd = new OddThread();

     even.start();  // Start even thread
     odd.start();   // Start odd thread
 }
}