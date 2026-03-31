package com;

public class odd_even {
public static void main (String []args) {
	int a[]= {2,2,3,4,4,5,6,7};
	System.out.println("elements in odd index and even elements");
	for (int i=1;i<=a.length-1;i++) {
		if(a[i]%2==0) {
			if(i%2!=0) {
				System.out .println(a[i]);
			}
		}
	}
}
}
