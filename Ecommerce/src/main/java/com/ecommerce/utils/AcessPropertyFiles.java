package com.ecommerce.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class AcessPropertyFiles {
	public Properties prop;
	
	
	public AcessPropertyFiles() throws IOException {
		FileInputStream fis = new FileInputStream("./Ecommerce/src/test/resources/PropertyFiles/ConfigData.properties");
	    prop = new Properties();
		prop.load(fis);
	
	
	
	}

}
