package polymorphism;

public class ChildRunTimePoly extends ParentRunTimePoly{

	public void element(int a) {
		super.element(12);
		System.out.println(a);
		System.out.println("world");
	}
	public static void main(String[] args) {
		ChildRunTimePoly beta = new ChildRunTimePoly();
		beta.element(10);
		ParentRunTimePoly alpha = new ChildRunTimePoly();
		alpha.element(40);

	}

}
