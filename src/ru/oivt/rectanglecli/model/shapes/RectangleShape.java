package ru.oivt.rectanglecli.model.shapes;

public class RectangleShape extends Shape {
	
	private double aSide;

	private double bSide;	
	
	public RectangleShape() {
		this.aSide = 0;
		this.bSide = 0;
	}
	
	public RectangleShape(double aSide, double bSide) {
		this.aSide = aSide;
		this.bSide = bSide;
	}
	public void setSideA(double aSide) {
		this.aSide = aSide;
	}
	
	public void setSideB(double bSide) {
		this.bSide = bSide;
	}
	public double getSideA() {
		return this.aSide;
	}
	public double getSideB() {
		return this.bSide;
	}
	public double area() {
		return this.aSide * this.bSide;
	}
	
	public double perimeter() {
		return 2 * (this.aSide + this.bSide);
	}
	
	public double diagonal() {
		return Math.sqrt(Math.pow(aSide, 2) + Math.pow(bSide, 2));
	}
	
	public double circumscribeCircle() {
		return Math.PI * diagonal(); 
	}
}