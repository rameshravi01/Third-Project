package org.test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Deserialization {

	public static void main(String[] args) throws IOException {
	File file = new File("C:\\Users\\LENOVO\\eclipse-workspace\\API_JSON_Project1\\src\\test\\resources\\Sample1.json");
	FileReader fileReader = new FileReader(file);
	ObjectMapper objectMapper = new ObjectMapper();
	Root readValue = objectMapper.readValue(fileReader, Root.class);
	
	System.out.println(readValue.getId());
	System.out.println(readValue.getType());
	System.out.println(readValue.getName());
	System.out.println(readValue.getPpu());
	
	System.out.println("First Batter Type: "+Root.class);
	System.out.println("All Batters");
	
	for(Batter b : readValue.getBatters().getBatter()) {
		System.out.println("id "+b.getId());
		System.out.println("type "+b.getType());
		System.out.println("-------------------------");
	}
	for(Topping t : readValue.getTopping()) {
		System.out.println("id "+t.getId());
		System.out.println("type "+t.getType());
		System.out.println("..........................");
	}
	
	
	

	}

}
