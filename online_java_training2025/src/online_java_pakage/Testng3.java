package online_java_pakage;

import org.testng.annotations.Test;

public class Testng3 {
@Test(priority=1)
public void a() {
	System.out.println("hello test method a");
}
@Test
public void b() {
	System.out.println("hello test method b");
}
@Test(priority=0)
public void bc() {
	System.out.println("hello test method bc");
}
@Test(priority=-1)
public void be() {
	System.out.println("hello test method be");
}
}
