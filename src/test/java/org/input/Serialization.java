package org.input;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Serialization {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
	File file = new File("C:\\Users\\LENOVO\\eclipse-workspace\\API_JSON_Project1\\src\\test\\resources\\serialization.json");
	ObjectMapper objectMapper = new ObjectMapper();
	
	
	ArrayList<Batter> batter = new ArrayList();
	Batter batter2 = new Batter ("1001", "Regular");
	Batter batter3 = new Batter ("1002", "Chocolte");
	Batter batter4 = new Batter ("1003", "Blueberry");
	Batter batter5 = new Batter ("1004", "Devil's Food");
	batter.add(batter2);
	batter.add(batter3);
	batter.add(batter4);
	batter.add(batter5);
	ArrayList<Topping> topping = new ArrayList();
	Topping topping2 = new Topping("5001","None");
	Topping topping3 = new Topping("5002","Glazed");
	Topping topping4 = new Topping("5003","Chocolate");
	Topping topping5 = new Topping("5004","Maple");
	Topping topping6 = new Topping("5005","Sugar" );
	Topping topping7 = new Topping("5006","Chocolate with Sprinkles");
	Topping topping8 = new Topping("5007","Powdered Sugar");
	topping.add(topping2);
	topping.add(topping3);
	topping.add(topping4);
	topping.add(topping5);
	topping.add(topping6);
	topping.add(topping7);
	topping.add(topping8);
	 	
	Batters batters = new Batters(batter);
	Root root = new Root("0001", "Donut", "Cake", 0.55, batters, topping);
	objectMapper.writeValue(file, root);
	System.out.println("File Created !");
	}

}
