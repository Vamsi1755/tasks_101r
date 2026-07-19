package com.training;

public class countDigits {

	public static void main(String[] args) {
		int n = 3456;
		int count = 0;
		while(n!=0) {
			count++;
			n=n/10;
			System.out.println(count);
		}
	}

}
