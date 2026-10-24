package point_2D_main;
import java.util.Scanner;
public class main {

	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println( "done x");
		double a=sc.nextDouble();
		System.out.println( "done b");
		double b=sc.nextDouble();
		class_2D_point p=new class_2D_point(a,b);
		p.disp();
		System.out.println( "done x");
		a=sc.nextDouble();
		System.out.println( "done b");
		 b=sc.nextDouble();
		class_2D_point q=new class_2D_point(a,b);
		q.disp();
		class_2D_point ne_w = class_2D_point.translate(q, p);
		System.out.print("Translated result: ");
        ne_w.disp();
        System.err.println("new using the new thing "+ne_w);
        sc.close();
		

		

	}

}
