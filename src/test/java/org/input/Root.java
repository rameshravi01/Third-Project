package org.input;

import java.util.ArrayList;

public class Root {

	private String id;
	
	private String type;
	
	private String name;
	
	private double ppu;
	
	private Batters batter;
	
	private ArrayList<Topping>topping;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPpu() {
		return ppu;
	}

	public void setPpu(double ppu) {
		this.ppu = ppu;
	}

	public Batters getBatter() {
		return batter;
	}

	public void setBatter(Batters batter) {
		this.batter = batter;
	}

	public ArrayList<Topping> getTopping() {
		return topping;
	}

	public void setTopping(ArrayList<Topping> topping) {
		this.topping = topping;
	}

	public Root(String id, String type, String name, double ppu, Batters batter, ArrayList<Topping> topping) {
		super();
		this.id = id;
		this.type = type;
		this.name = name;
		this.ppu = ppu;
		this.batter = batter;
		this.topping = topping;
	} 
	
	
	
}
