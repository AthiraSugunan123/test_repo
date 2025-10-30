package hierarchicalinheritance;

public class ChildTwo extends Parent{
	
	public void world() {
		System.out.println("world");
	}

	public static void main(String[] args) {
		ChildTwo ct = new ChildTwo();
		ct.world();
		ct.element(14, 40);

	}

}
