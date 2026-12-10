package Cmd;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadDataFromRunTime {


public static void main(String[] args) {
			System.out.println(args.length);
			for(String var: args) {
			System.out.println(var);
			String url=System.getProperty("url");
			System.out.println(url);
			
		}
		}
	}
		
	
		
	
	


