package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {

    public static int number;

    public A2 getA(int num){
        number = num;
        return new B2();
    }

    @Override
    public String foo(String str){
        return str.substring(0, str.length()/(number+1));
    }
	
}
