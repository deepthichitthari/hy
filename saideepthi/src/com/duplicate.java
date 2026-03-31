package com;

public class duplicate {
public static void dupli(int a[]) {
	for(int i=0;i<=a.length-1;i++) {
		for(int j=i+1;j<=a.length-1;j++) {
			if(a[i]==a[j]) {
				System.out .println(a[j]);
				
			}
		}
	}
}
public static void main(String[]args) {
	int a[]= {2,3,4,2,4,1};
	dupli(a);	
}
}
