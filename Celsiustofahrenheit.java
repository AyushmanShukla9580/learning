package lecture;
import java.util.Scanner;

public class Celsiustofahrenheit {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int celsius = sc.nextInt();
		int Fahrenheit = (celsius * 9/5) + 32;
		System.out.print(Fahrenheit);


	}

}

