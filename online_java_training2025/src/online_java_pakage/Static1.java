package online_java_pakage;

public class Static1 {
static int z=10;
int y=5;
public static void a() {
	z=15;
	System.out.println(z);
}
public void m() {
	z=20;
	System.out.println(z);
}
	public static void main(String[] args) {
	System.out.println(z);
	a();
	Static1 s1=new Static1();
	s1.m();

	}

}
