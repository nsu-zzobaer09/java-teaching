public class Test {

	public static void main(String[] args) {
		
		Fraction f1 = new Fraction(1, 4);
		Fraction f2 = new Fraction(new Fraction(3, 5));
		
		f1.add(f2);
		System.out.println(f1);
	}

}
