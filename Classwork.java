import java.util.Scanner;
 public class Classwork{
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter first number: ");
    int num1 = input.nextInt();
    
    System.out.print("Enter second number: ");
    int num2 = input.nextInt();
   
   num1 = num1 + num2;
   num2 = num1 - num2;
   num1 = num1 - num2;

   System.out.printf("num1 is %d%n", num1);
    System.out.printf("num2 is %d", num2);
   

}
}