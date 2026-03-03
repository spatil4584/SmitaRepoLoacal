package support;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFile {

	public static Properties GetDataFromPropertiesFiles() throws IOException {
		Properties prop= new Properties();
		FileInputStream reader=new FileInputStream("C:\\Users\\shubh\\Practice\\BDDCucumber\\src\\test\\resources\\Config.properties");
		 prop.load(reader);
		 return prop;
	}
	
	
}
