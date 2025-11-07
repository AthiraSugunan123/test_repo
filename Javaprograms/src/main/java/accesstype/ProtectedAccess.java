package accesstype;

public class ProtectedAccess {
	
	protected void element() {
		System.out.println("hello");
	}

	public static void main(String[] args) {
		ProtectedAccess pa = new ProtectedAccess();
		pa.element();

	}

}
