package com.abstraction;

public class interface_Ex {

	public static void main(String[] args) {
		Vehicle v = new Car();
		v.start();
		v.stop();
		
		
				

	}

}
interface Vehicle{
	void start();
	void stop();
	void colour();
	}
interface Transport{
	void colour();
}
class Car implements Vehicle{
	public void start() {
		System.out.println("Car starts");
	}
	public void stop() {
		System.out.println("Car Stops");
	}
	public void colour() {
		System.out.println("Car colour");
	}
}
