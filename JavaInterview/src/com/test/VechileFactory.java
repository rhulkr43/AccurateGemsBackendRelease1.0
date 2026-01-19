package com.test;

public class VechileFactory {
	
	public static Vechile getVehicle(String type) {
		if(type==null) return null;
		if(type.equalsIgnoreCase("Car")) {
			return new Car();
		}
		if(type.equalsIgnoreCase("Bike")) {
			return new Bike();
		}
		return null;
	}
	
	public static void main(String arg[]) {
		Vechile vechile=VechileFactory.getVehicle("Car");
		vechile.draw();
		Vechile bike=VechileFactory.getVehicle("Bike");
	}

}
