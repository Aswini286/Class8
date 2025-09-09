package com.abstraction;

public class AbstractClass {

	public static void main(String[] args) {
		Animal a = new Rat();
		a.eat();
		a.sleep();
		}
}

abstract class Animal{
	public abstract void eat();
	
	public void sleep() {
		System.out.println("Sleeping");
	}
}
class Rat extends Animal{
	public void eat() {
		System.out.println("Rat eats cheese");
	}
}