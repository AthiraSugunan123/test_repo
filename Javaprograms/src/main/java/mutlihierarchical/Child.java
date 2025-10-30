package mutlihierarchical;

public class Child extends Parent{
	
	public void world() {
		System.out.println("world");
	}

	public static void main(String[] args) {
		Child c = new Child();
		c.element();
		c.hello();
		c.world();
	}

}
