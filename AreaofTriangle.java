package com.codegnan.fundamentals;

import java.util.Scanner;

public class AreaofTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the base");
		double base=scanner.nextDouble();
		System.out.println("Enter the height");
		double height=scanner.nextDouble();
		double area=0.5*base*height;
		System.out.println("Area of the triangle:"+area);
		scanner.close();
	}

}
