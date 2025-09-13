import java.util.Scanner;
  public class Age{
    public static void main(String [] args) {
    Scanner input = new Scanner(System.in);

   System.out.print("Enter Age: ");
   int age = input.nextInt();

   if(age >= 0 && age <= 12){
   System.out.println("child");
}

   else if(age > 12 && age <= 19){
    System.out.println("teen");
}

  else if(age > 19 && age <= 59){
    System.out.println("adult");
}

 else{
    System.out.println("senior");
}

}
}