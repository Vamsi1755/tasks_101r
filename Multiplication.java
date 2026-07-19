package com.training;

import java.util.Scanner;

public class Multiplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter number");
		int num = sc.nextInt();
		
		int i = 1;
		while(i<=10) {
			System.out.println(num + "X" + i + "=" + (num*i));
			i++;
		}
		sc.close();
	}

}
