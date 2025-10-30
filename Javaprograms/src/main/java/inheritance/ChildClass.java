package inheritance;

public class ChildClass extends ParentClass{
	
	public void hello() {
		System.out.println("hello world");
	}

	public static void main(String[] args) {
		ChildClass c = new ChildClass();
		c.element(12, 15);
		c.hello();

	}

}
