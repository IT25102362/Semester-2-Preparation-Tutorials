import java.util.Scanner;
class calculator{
	public int add(int a, int b){    //add two integers
		return a+b;
	}
    
	public int multiply(int a, int b){   //multiply two integers
		return a*b;
	}
	
	public int square(int a){   // square 
		return a*a;
	}
	
}
public class Question05{  

public static void main(String[] args){  
		
		calculator calc = new calculator();
		
		
		
		int result1 = calc.square(             // result 1
                calc.add(calc.multiply(3, 4), 
				         calc.multiply(5, 7)
				    )
				);
		System.out.println("(3 * 4 + 5 * 7)^2 = " + result1);
		
		System.out.println();		
				
		int result2 = calc.add(                // result 2
                calc.square(calc.add(4, 7)),
                calc.square(calc.add(8, 3))
        );

        System.out.println("(4 + 7)^2 + (8 + 3)^2 = " + result2);

		}

}