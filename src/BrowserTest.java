

//Test class
public class BrowserTest {
	  public static void main(String[] args) {
	      // Polymorphism in action
	      Browser b1 = new ChromeBrowser();
	      Browser b2 = new FirefoxBrowser();

	      b1.launchBrowser();  // Output: Launching Chrome Browser...
	      b2.launchBrowser();  // Output: Launching Firefox Browser...
	  }
	}


class Browser {


public void launchBrowser() {
	System.out.println("Lunch Browser");
}

}
 class ChromeBrowser extends Browser{
	
	 public void launchBrowser() {
			System.out.println("Lunch Chrome Browser... ");
		}
}

//Child class for Firefox
class FirefoxBrowser extends Browser {
  @Override
  public void launchBrowser() {
      System.out.println("Launching Firefox Browser...");
  }
}