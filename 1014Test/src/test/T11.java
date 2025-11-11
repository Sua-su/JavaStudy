다음 프로그램의 실행 결과를 답안에 적으시오. 


class Shape {

	protected int x, y;



	public void draw() {

		System.out.print("Shape");

	}

};



class Rectangle extends Shape {

	private int width, height;



	public void setWidth(int w) {

		width = w;

	}



	public void setHeight(int h) {

		height = h;

	}



	public void draw() {

		System.out.print("Rectangle");

	}

};



class Triangle extends Shape {

	private int base, height;



	public void draw() {

		System.out.print("Triangle");

	}

};



class Circle extends Shape {

	private int radius;



	public void  draw() {

		System.out.print("Circle");

	}

};



public class Ab {

	private static Shape arrayOfShapes[];



	public static void main(String arg[]) {

		init();

		drawAll();

	}



	public static void init() {

		arrayOfShapes = new Shape[3];

		arrayOfShapes[0] = new Rectangle();

		arrayOfShapes[1] = new Triangle();

		arrayOfShapes[2] = new Circle();

	}



	public static void drawAll() {

		for (int i = 0; i < arrayOfShapes.length; i++) {

			arrayOfShapes[i].draw();

		}

	}

};

 // RectangleTriangleCircle

