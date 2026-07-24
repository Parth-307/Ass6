import java.util.*;

public class Calculator{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        float a = sc.nextInt();
        float b = sc.nextInt();
        char ch = sc.next().charAt(0);

        switch(ch){
            case '+':
                System.out.println("Addition is " + (a + b));
                break;
            
            case '-':
                System.out.println("Subtraction is " + (a - b));
                break;
            
            case '*':
                System.out.println("Multiplication is " + (a * b));
                break;
            
            case '/':
                System.out.println("Division is " + (a / b));
                break;
            
            default:
                System.out.println("Invalid Operation");
        }
    }
}
