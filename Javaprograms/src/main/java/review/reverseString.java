package review;

public class reverseString {
	
	public void reverse() {
		String s1 = new String("qwerty");
		StringBuffer sb = new StringBuffer(s1);
		String s2 = sb.reverse().toString();
		System.out.println(s1);
		System.out.println(s2);
	}

	public static void main(String[] args) {
		reverseString rev = new reverseString();
		rev.reverse();

	}

}
