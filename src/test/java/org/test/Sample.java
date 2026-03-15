package org.test;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Sample {

	public static void main(String[] args) throws IOException, ParseException {
	File file = new File("C:\\Users\\LENOVO\\eclipse-workspace\\API_JSON_Project1\\src\\test\\resources\\Sample1.json");
	FileReader fileReader = new FileReader(file);
	JSONParser jsonParser = new JSONParser ();
	Object object = jsonParser.parse(fileReader);
	JSONObject jsonObject = (JSONObject)object;
	System.out.println(jsonObject.get("id"));
	System.out.println(jsonObject.get("type"));
	System.out.println(jsonObject.get("name"));
	System.out.println(jsonObject.get("ppu"));  
	
	//JsonObject - JsonArray - Number & String
	Object object2 = jsonObject.get("batters");
	JSONObject jsonObject2 = (JSONObject)object2;
	System.out.println("batters");
	
	Object object3 = jsonObject2.get("batter");
	JSONArray jsonArray = (JSONArray)object3;
	
	for(int i=0;i<jsonArray.size();i++) {
	
	JSONObject jo = (JSONObject)jsonArray.get(i);
	System.out.println(jo.get("id")+" - "+jo.get("type"));
		
	//JsonObject - JsonArray - Number & String
	Object object4 = jsonObject.get("topping");
	System.out.println("topping");
	
	
	JSONArray jsonArray1 = (JSONArray)object4;
	
	for(int j=0;j<jsonArray1.size();j++) {
	
	JSONObject jo1 = (JSONObject)jsonArray1.get(j);
	System.out.println(jo1.get("id")+" "+jo1.get("type"));
	
	
	}
	}
	}
}
	