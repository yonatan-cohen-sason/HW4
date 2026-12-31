package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2{
    static int num;
	public A2 getA(int num1){
        num = num1;
        return new B2();
    }

    @Override
    public String foo(String str) {
        int slice = str.length()/(num+1);
        return str.substring(0,slice);
    }
}
