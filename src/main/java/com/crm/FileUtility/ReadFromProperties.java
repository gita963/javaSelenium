package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFromProperties {
	public static String readProperties(String key) throws IOException 
	{
		Properties pro= new Properties();
		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\configuration properties");
		pro.load(fis);
		String browser = pro.getProperty("browser");
		System.out.println(browser);
		
		String data = pro.getProperty(key);
		return data;
		
	}

}
