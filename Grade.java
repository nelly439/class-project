import java.util.Scanner;

  public class Grade{
    public static void main(String [] args){
     Scanner input = new Scanner(System.in);

     System.out.print("Enter student attendance percentage: ");
     int percentage = input.nextInt();


    if(percentage >= 75){
    System.out.println("Eligible");
}

   else{
   System.out.println("Not Eligible");
}
}
}