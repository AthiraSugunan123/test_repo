package aggregation;

public class Book {
	
	float b;
	char c;
	Student s;
	
	public Book(float b, char c, Student s) {
		this.b = b;
		this.c = c;
		this.s = s;
	}
	
	public void enter() {
		System.out.println(b);
		System.out.println(c);
		s.element();
	}

	public static void main(String[] args) {
		Student st = new Student(12,"abc");
		Book bi = new Book(10.3f,'e',st);
		bi.enter();

	}

}
