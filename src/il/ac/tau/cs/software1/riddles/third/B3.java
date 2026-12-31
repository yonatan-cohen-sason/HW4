package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3{
    private String s;
    public B3(String s){
        super(s);        
        this.s = s;
    }
    
    @Override
    public String getMessage(){
        return this.s;
    }

    @Override
    public void foo(String s) throws B3{
        throw new B3(s);
    }

}