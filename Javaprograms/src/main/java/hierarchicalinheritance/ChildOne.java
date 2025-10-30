package hierarchicalinheritance;

public class ChildOne extends Parent{
	
	public void hello() {
		System.out.println("hello");
	}

	public static void main(String[] args) {
		ChildOne co = new ChildOne();
		co.hello();
		co.element(12, 60);

	}

}
