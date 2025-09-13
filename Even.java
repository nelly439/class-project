import java.util.Scanner;
  
  public class Even{
     public static void main(String [] args) {

     Scanner input = new Scanner(System.in);

     System.out.print("Enter a number: ");
     if(input.hasNextInt()){
     int num = input.nextInt();

     if(num % 2 == 0){
      System.out.println("Even");

}
     else if(num % 2 != 0){
     System.out.println("odd");
}
}
     else{
     System.out.println("invalid");
}
}
}