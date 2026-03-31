package com;

public class reverse {
public static void rev(int a[]) {
	for(int i=a.length-1;i>=0;i--) {
		System.out.print(a[i]);
		
		
	}
}
public static void main(String []args) {
	int a[]= {2,3,4,5,6,7};
	rev(a);
	
}
}
