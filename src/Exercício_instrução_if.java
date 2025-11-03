import java.util.Scanner;

public class Exercício_instrução_if {

	public static void main(String[]args) {
		
		
		Scanner pop = new Scanner (System.in);
		//	Scanner serve para voce digitar: 
		//  E colocar um valor a variavel, por isso nextInt ou Double ETC..
		
	    double nota1,nota2,nota3, media;
	    
	    System.out.println("Digite o valor da nota 1: ");
	    nota1 =pop.nextDouble();
	    
	    System.out.println("Digite o valor da nota 2: ");
	    nota2 =pop.nextDouble();
 
	    System.out.println("Digite o valor da nota 3: ");
	    nota3 =pop.nextDouble();

	    media = (nota1 + nota2 + nota3)/3;
	    
	    System.out.println("A media é igual a " + media);
	    
	    if (media>=7) {
	    	System.out.println("Aprovado");
	    	}
	    else {
	    	if (media<=4) {
	    		System.out.println("Reprovado");
	    	}
	    
	    	else {
	    	System.out.println("Final");
	        }
	   }
  }
}

