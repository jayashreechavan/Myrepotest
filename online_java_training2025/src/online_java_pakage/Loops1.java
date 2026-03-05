package online_java_pakage;

public class Loops1 {

	public static void main(String[] args) {
		int i = 5;
		for (i = 0; i <= 5; i++) {
			System.out.println(i);
		}

		System.out.println("============end of for loop========");
		Object a[] = { 1, 2, 1.5, "hello", 'c', 100 };
		for (Object c : a) {
			System.out.println(c);
		}
		System.out.println("===========end of for each loop=====");

		int j = 1;

		do {
			System.out.println(j);
			j++;

		} while (j < 5);
		System.out.println("=======end of do while loop======");
	
		int k=10;
		while(k>12 & k<15){
			System.out.println(k);
			k++;
		}
			System.out.println("=======end of while loop====");
		
	}
}
