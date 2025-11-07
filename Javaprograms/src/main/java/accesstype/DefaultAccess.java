package accesstype;

public class DefaultAccess {
	
	void element() {
		System.out.println("hello");
	}

	public static void main(String[] args) {
		DefaultAccess d = new DefaultAccess();
		d.element();
	}

}
