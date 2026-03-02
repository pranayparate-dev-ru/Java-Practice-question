import java.util.Scanner; 
public class LeapYear { 
   public static void main(String[] args) { 
       Scanner sc = new Scanner(System.in); 
       System.out.print("Enter year: "); 
       int year = sc.nextInt(); 
 
       if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) 
           System.out.println("Leap Year"); 
       else 
           System.out.println("Not Leap Year"); 
   } 
}

/*Second time*/
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
            System.out.println("Leap Year");
        else
            System.out.println("Not Leap Year");
    }
}

/*Third time*/
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
            System.out.println("Leap Year");
        else
            System.out.println("Not Leap Year");
    }
}
