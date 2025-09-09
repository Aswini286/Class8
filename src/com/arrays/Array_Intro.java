package com.arrays;

import java.util.Arrays;

public class Array_Intro {

	public static void main(String[] args) {
	//	double marks[]= {89.00,88.00,99.00,88.00};
	//	System.out.println(Arrays.toString(marks));
	//	System.out.println("length" + marks.length);
	//	System.out.println(marks[2]);
	//	marks[3]=99.00;
		//System.out.println(Arrays.toString(marks));
		int mark[]= new int[6];
		mark[0]=80;
		mark[1]=78;	
		
		
		
		mark[2]=58;
		mark[3]=67;
		mark[5]=100;
		System.out.println(Arrays.toString(mark));
		
		for(int i = 0; i<mark.length; i++);
	
	
	System.out.println("The array value: ");
	for(int m:mark) {
		System.out.println(m);
		
	}
	}

}
