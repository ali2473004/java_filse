package sexnd_way;
import static java.lang.Math.*;
import java.util.Scanner;
public class main_way {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println( "done R");
	double r=sc.nextDouble();
	System.out.println( "done OMEGA");
	double al=sc.nextDouble();
	way_2 q=new way_2(r,al);
	way_2 s=new way_2(2,PI/4);
	System.out.println(""+s.toString());
	System.err.println(""+q);
	System.out.println("enter value to rotate point to it ");
	double n=sc.nextDouble();
	way_2 p = way_2.rotate(n, q);
	System.err.println(""+p+"after rotating");
	class_2D_point ne_w=class_2D_point.convert_to_Cartesian(q);
	System.err.println("this is translated"+ne_w);
	way_2 ne=way_2.Tern_bak(ne_w);
	System.err.println(""+ne);
	
	
	
	
	
	

	}

}
