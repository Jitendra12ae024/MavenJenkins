package extra;

import standalone.RemoteWebDriver;
import standalone.SearchContext;

public class DemoForMavenTest {
	
	public static void main(String[] args) {
		
		SearchContext sc=new RemoteWebDriver();
		sc.findElement();
	}
}
