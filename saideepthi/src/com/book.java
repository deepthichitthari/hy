package com;

public class book {
private String title;
private String author;
private int Noofpages;
private int cost;
private book() {
}
public book(String title1,String author,int Noofpages,int cost)
{
	title =title1; 
this.author=author;
this.Noofpages=Noofpages;
this.cost=cost;
}
public void settitle (String title) {
this.title=title;
}
public String gettitle() {
	return title;
}
public void setauthor(String author) {
	this.author=author;
}
public String getauthor() {
	return author;
}
public void setNoofpages(int Noofpages) {
	this.Noofpages=Noofpages;
}
public int getNoofpages() {
	return Noofpages;
}
public void setcost(int cost) {
	this.cost=cost;
}
public int getcost() {
	return cost;
	}
public void display() {
System.out.println("Name of the book:"+ gettitle());
System.out.println("Author of the book:"+ getauthor());		
System.out.println("Noofpages of the book:"+ getNoofpages());
System.out.println("cost of the book:"+ getcost());
}
public static void main(String[]args) {
System.out.println("book Details");
book m=new book();
m.settitle("Avengers");
m.setauthor("Tony stark");
m.setNoofpages(120);
m.setcost(250);
m.display();
System.out.println("----");
m.settitle("Avengers Infinity war");
m.setauthor("Doctor strange");
m.setNoofpages(720);
m.setcost(950);
m.display();
System.out.println("----");
System.out.println("----");
System.out.println("modify the Noofpages of book2");
System.out.println("----");
m.setNoofpages(820);
m.display();
}
}



		
	
	
	


