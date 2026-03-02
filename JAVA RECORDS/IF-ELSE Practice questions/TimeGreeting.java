import java.util.Scanner;
public class TimeGreeting {
   public static void main(String[] args) { 
       Scanner sc = new Scanner(System.in); 
 
       System.out.print("Enter hour (0-23): "); 
       int hour = sc.nextInt(); 
       if(hour < 12) 
           System.out.println("Good Morning"); 
       else if(hour < 18) 
           System.out.println("Good Afternoon"); 
       else 
           System.out.println("Good Evening"); 
   }
}

/*Second time*/
public class TimeGreeting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour (0-23): ");
        int hour = sc.nextInt();
        if(hour < 12)
            System.out.println("Good Morning");
        else if(hour < 18)
            System.out.println("Good Afternoon");
        else
            System.out.println("Good Evening");
    }
}

/*Third time*/
public class TimeGreeting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour (0-23): ");
        int hour = sc.nextInt();
        if(hour < 12)
            System.out.println("Good Morning");
        else if(hour < 18)
            System.out.println("Good Afternoon");
        else
            System.out.println("Good Evening");
    }
}  
