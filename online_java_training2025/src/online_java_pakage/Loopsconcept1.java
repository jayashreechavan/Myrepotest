package online_java_pakage;

public class Loopsconcept1 {

	public static void main(String[] args) {
		int a[] = new int[5];
		System.out.println(a.length);

		a[0] = 22;
		a[1] = 24;
		a[2] = 26;
		a[3] = 28;
		a[4] = 30;
		for (int i = 0; i < a.length; i++) {

			System.out.println(a[i]);
		}
	}
}