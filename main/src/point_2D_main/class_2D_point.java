package point_2D_main;

import static java.lang.Math.*;

public class class_2D_point {
	double a,b,r,al;
	
	public class_2D_point (double a,double b) {
		this.a=a;
		this.b=b;
		
	}
	
	public void disp() {
		System.out.println("p( "+a+","+b+")");
	}
	public static  class_2D_point translate (class_2D_point q,class_2D_point p) {
		return new class_2D_point (q.a+p.a, q.b+ p.b);
		
	}
	@Override
	public String toString() {
	    return "(x = " + a + ", y = " + b + ")";
	}
	
}