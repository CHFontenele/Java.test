
public class CurtoCircuitoDemo {

	public static void main(String[] args) {
		
		float n1 = 120.345f;
		float n2 = 354.21f;
		float n3 = 234.21f;
		if (n1 < n2 && n1 < n3) {
			System.out.println("menor número é n1");
		}
		
		if (n3 > n2 || n3 > n1) {
			System.out.println("n3 não é o menor número");
			
		}
			
		
	}
	
}
