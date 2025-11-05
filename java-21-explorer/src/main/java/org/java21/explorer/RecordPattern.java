package org.java21.explorer;

public class RecordPattern {

	public static void main(String[] args) {
		System.out.println(beforeRecordPattern(new Point(5, 7)));
		System.out.println(afterRecordPattern(new Point(5, 7)));
		System.out.println(getRamdomPointColor(new RandomPoint(new ColoredPoint(new Point(12, 6), Color.RED))));
	}

	record Point(int x, int y) {
	}

	public static int beforeRecordPattern(Object obj) {
		int sum = 0;
		if (obj instanceof Point p) {
			int x = p.x();
			int y = p.y();
			sum = x + y;
		}
		return sum;
	}

	public static int afterRecordPattern(Object obj) {
		if (obj instanceof Point(int x, int y)) {
			return x + y;
		}
		return 0;
	}

	// NestedExample

	enum Color {
		RED, GREEN, BLUE
	}

	record ColoredPoint(Point point, Color color) {
	}

	record RandomPoint(ColoredPoint cp) {
	}

	public static Color getRamdomPointColor(RandomPoint r) {
		if (r instanceof RandomPoint(ColoredPoint cp)) {
			// we access the .color() method directly from ColoredPoint.
			return cp.color();
		}
		return null;
	}

}
