package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1{
	private C1 c= new C1();
    public String foo() {
        String text = c.foo();
        return text.substring(0,text.length() - 1);
    }
}
