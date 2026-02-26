package com.javabykiran.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfigData {

	public static String readData(String key) throws Exception
	{
		FileInputStream fis= new FileInputStream("D:\\Batch 276\\javabykiran\\src\\main\\resources\\config.properties");
		
		Properties pro= new Properties();
		pro.load(fis);
       return pro.getProperty(key);
		
		
	}
	
}
