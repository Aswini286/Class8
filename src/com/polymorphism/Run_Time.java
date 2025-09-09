package com.polymorphism;

public class Run_Time {

	public static void main(String[] args) {
		Animal a = new Animal();
		a.sound();
		
		Animal d;
		d = new Dog();
		d.sound();
		
		Animal c = new Cat();
		c.sound();
	}

}
class Animal{
	void sound() {
		System.out.println("Animal make sound");	
		}
}
class Dog extends Animal{
	void sound() {
		System.out.println("Dog Barks");	
		}
		
	}
class Cat extends Animal{
	void sound() {
		System.out.println("Cat can meows");	
		}
}


