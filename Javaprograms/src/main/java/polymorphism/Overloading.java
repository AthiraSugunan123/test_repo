package polymorphism;

public class Overloading {

	public void element(int a, int b) {
		int c= a+b;
		System.out.println(c);
	}
	public void element() {
		System.out.println("hello");
	}
	public void element(String s) {
		System.out.println(s);
	}
	public static void main(String[] args) {
		Overloading o = new Overloading();
		o.element(12,15);
		o.element();
		o.element("qwerty");
	}

}
