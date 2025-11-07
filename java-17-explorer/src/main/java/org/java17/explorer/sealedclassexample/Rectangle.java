package org.java17.explorer.sealedclassexample;

public sealed class Rectangle extends Shape permits FilledRectangle {
	public double length, width;
}
