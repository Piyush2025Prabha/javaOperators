
public class Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Operators o = new Operators();
		System.out.println(o instanceof Operators);
		int a = 2;
		int b=3;
		int c=4;
		int result= a++ + c++ + ++a + c-- + ++b + --b + c++ + --c;
		int res = b%10;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(result);
		System.out.println(res);
		
	}

}
