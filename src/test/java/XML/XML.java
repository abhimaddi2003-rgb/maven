package XML;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

	public class XML {
		@Test
		public void ReadTheData(XmlTest test) {
		
			System.out.println("executed sample Test");
			System.out.println(test.getParameter("url"));
			System.out.println(test.getParameter("browser"));
			System.out.println(test.getParameter("username"));	
			System.out.println(test.getParameter("password"));
		}

	}

			
