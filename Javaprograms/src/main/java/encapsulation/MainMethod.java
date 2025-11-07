package encapsulation;

public class MainMethod {

	public static void main(String[] args) {
		Encapsulation e = new Encapsulation();
		e.setMethod(12, "qwerty");
		System.out.println(e.getInt());
		System.out.println(e.getString());

	}

}
