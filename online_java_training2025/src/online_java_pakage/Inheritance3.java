package online_java_pakage;

public class Inheritance3 extends Inheritence2 {
int a=5;
double d=5.5;
String eat="i eating";
	public static void main(String[] args) {
		 Inheritance3 i3= new  Inheritance3();
		 System.out.println(i3.a);
		 System.out.println(i3.newname);
		 System.out.println(i3.cat);
		 System.out.println(i3.d);
		 System.out.println(i3.eat);
		 Inheritence2 i4=new Inheritence2();
		 System.out.println(i4.eat);

	}

}
