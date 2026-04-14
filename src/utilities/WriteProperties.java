package utilities;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Properties;

public class WriteProperties {

	public static void main(String[] args) {
		
		Properties prop = new Properties();
		OutputStream writefile = null;
		try {
			writefile = new FileOutputStream("config.properties");
			prop.setProperty("DBServer","ins01.Neeraj02");
			prop.setProperty("DBName","db_Neeraj");
			prop.setProperty("DBpass","Test_01021");
			prop.setProperty("username","root");
			
			prop.store(writefile, null);
			System.out.println("craete properties successfully");
		}catch(IOException io) {
		}finally {
			if(writefile != null);{
				try {writefile.close();
				}catch(IOException e) {
					
				}
			}
			
			
		}
	}

}
