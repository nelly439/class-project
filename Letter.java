/*pseudocode
prompt user to enter grade
store in a variable
check if grade is equals to A or grade B or grade C or grade D
display "pass"
check if grade is F 
display "fail"
else display "invalid"  */    





import java.util.Scanner;

  public class Letter{
   public static void main(String [] args){

   Scanner input = new Scanner(System.in);

   System.out.print("Enter grade: ");
   String grade = input.nextLine();

   if(grade.equals("A") || grade.equals("B") || grade.equals("C") || grade.equals("D")){
   System.out.println("Pass");
}

   else if(grade.equals("F")){
   System.out.println("fail");
}

   else{
   System.out.println("invalid");
}
}

}