package GenericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/*
 * This is a Utility class to perform data driven from Properties File
 * @author Brindha
 * @version 26-02-02
 * */
public class PropertiesUtility {
	/**
	 * This is a Utility method to fetch data from Properties File
	 * @param key
	 * @return
	 * @throws IOException
	 */
	
	public String getDataFromProperties(String key) throws IOException {
		FileInputStream fis=new FileInputStream(IPathUtility.propertiesPath);
		Properties prop=new Properties();
		prop.load(fis);
		String value=prop.getProperty(key);
		return value;
	}
	
	/**
	 * This is a Utility method to write data to Properties File
	 * @param key
	 * @param value
	 * @param message
	 * @throws IOException
	 */
	public void writeDataToProperties(String key,String value,String message) throws IOException {
		FileInputStream fis=new FileInputStream(IPathUtility.propertiesPath);
		Properties prop=new Properties();
		prop.load(fis);
		prop.setProperty(key, value);
		FileOutputStream fos=new FileOutputStream(IPathUtility.propertiesPath);
		prop.store(fos, message);
		
	}
}
