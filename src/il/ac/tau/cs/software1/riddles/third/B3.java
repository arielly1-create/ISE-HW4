package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {

    public B3(String s) {
        super(s);
    }

    public String getMessage() {
        return s;
    }

    @Override
    public void foo(String s) throws Exception {
        throw new B3(s);
    }

}