import java.util.Scanner;
public class evenodd{
    public static void main(String[]args){
      Scanner sc= new Scanner(System.in); 
      String choice;
      do { 
          System.out.println("enter a number:");
          int num=sc.nextInt();
          if (num%2==0) {
              System.out.println("number is even");
          }else{
            System.out.println("number is odd");
          }
      } while (true);
      
      
    }
}