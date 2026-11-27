import java.util.Scanner;

public class largesttwo {

    public static void main(String[] args) {
        
        System.out.println("enter n1");
        Scanner sn1=new Scanner(System.in);
        int n1=sn1.nextInt();
        System.out.println("enter n2");
        Scanner sn2=new Scanner(System.in);
        int n2=sn2.nextInt();

        if(n1>n2){
            System.out.println("n1 king");
        }else if (n2<n1){
            System.out.println("n2 king");
        }else{
            System.out.println("Tisha");
        }
        sn1.close();
        sn2.close();
    }    
}
