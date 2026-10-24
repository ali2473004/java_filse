package ex4;

import java.util.Scanner;

public class EXO4 {

	public static void main(String[] args) {
		Scanner k = new Scanner(System.in);
		int n, min, max;
		double s = 0, m;
		System.out.println("enter the array size:");
		n = k.nextInt();
		int[] t = new int[n];
		for (int i = 0; i < t.length; i++) {
			System.out.println("t[" + i + "]=");
			t[i] = k.nextInt();
			s += t[i];
		}

		min = t[0];
		max = t[0];
		for (int i = 1; i < t.length; i++) {
			if (t[i] < min)
				min = t[i];
			if (t[i] > max)
				max = t[i];

		}
		m = s / n;

		System.out.println("min=" + min + "    max=" + max + "    sum=" + s + "    average=" + m);
		k.close();
	}
}
