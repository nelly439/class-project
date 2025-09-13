import java.util.Scanner;

  public class Accountbalance{
    public static void main(String [] args){
    Scanner input = new Scanner(System.in);


    System.out.print("Enter account balance: ");
    int number = input.nextInt();


   if(number <= 100){
   System.out.println("Low");
}

  else if(number > 100 && number <= 1000){
  System.out.println("Medium");
}

  else{
  System.out.println("High");
}
}
}