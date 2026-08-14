public class Circle {
	private int x;
	private int y;
	private double radius;

	private static double maxRadius = 0;

	Circle() {
		this(0, 0, 0.0);
	}

	Circle(int x, int y, double radius) {
		setX(x);
		setY(y);
		setRadius(radius);
	}

	public int getArea() {
		return (int)(Math.PI * Math.pow(this.radius, 2));
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public double getRadius() {
		return radius;
	}

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public void setRadius(double radius) {
		this.radius = Math.max(radius, 0);
		if (this.radius > maxRadius) {
			maxRadius = this.radius;
		}
	}

	public static double getMaxRadius() {
		return maxRadius;
	}
}
