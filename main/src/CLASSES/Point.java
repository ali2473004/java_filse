package CLASSES;

public class Point {
char name;
double abs;


public Point(char name, double abs) {
	this.name = name;
	this.abs = abs;
}

public Point(char name) {
	this.name = name;
	this.abs=0;
}




void display() {
	System.out.println("name="+name+"    abs="+abs);
}
}
