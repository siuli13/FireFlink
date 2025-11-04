package com.flipkart.Generic.FileUtility;

import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonFileUtility {

	public String readDataFromJsonFile(String key)
			throws IOException, ParseException, org.json.simple.parser.ParseException {
		FileReader fr = new FileReader("./resources/commondata.json");
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(fr);
		JSONObject jsonObj = (JSONObject) obj;
		String data = (String) jsonObj.get(key);

//        long l = (long)jsonObj.get(key);
//        int data = (int)l;
		return data;
	}
}
