package accesstype;

public class PrivateAccess {
	
	private void element() {
		System.out.println("Hello");
	}

	public static void main(String[] args) {
		PrivateAccess e = new PrivateAccess();
		e.element();

	}

}
