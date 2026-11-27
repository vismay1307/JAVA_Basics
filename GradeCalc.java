import java.util.Scanner;




public class GradeCalc {
    public static void main(String[] args) {
        System.out.println("Enter Your Marks");  
        
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt(); 
        if(marks < 0 || marks > 100) {
            System.out.println("Invalid Marks");
        } else 
        if (marks >= 90) {
            System.out.println("Your Grade is A");
        } else if (marks >= 80) {
            System.out.println("Your Grade is B");
        } else if (marks >= 70) {
            System.out.println("Your Grade is C");
        } else if (marks >= 60) {
            System.out.println("Your Grade is D");
        } else {
            System.out.println("Your Grade is F");
        }
        
        sc.close();   
    }    
}
