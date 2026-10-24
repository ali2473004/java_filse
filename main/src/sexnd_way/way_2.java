package sexnd_way;
import static java.lang.Math.*;
public class way_2 {
	double r,al,n,x,y;
 public way_2(double r, double al) { 
	 this.r=r;
	 this.al=al;
	 
 }
 
 public void disp() {}
 public String toString() {
	 return "point is ("+r+","+al+")";
 }
 public static way_2 rotate (double n,way_2 q) {
	return new  way_2(q.r,q.al+n);
 }
 public static way_2 Tern_bak (class_2D_point ne_w) {
	 double r = sqrt(pow(ne_w.a, 2) + pow(ne_w.b, 2));
	 double al = atan2(ne_w.b, ne_w.a);
	 return new way_2(r,al);
 }
}
