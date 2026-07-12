import java.util.*;
public class countprime{
    public static void main(String[] args){
        int sum=0;
        try (Scanner sc = new Scanner(System.in)) {
            String str= sc.nextLine();
            for(int i=0;i<str.length();i++){
                int x = Integer.parseInt(String.valueOf(str.charAt(i)));
                if(isPrime(x)){
                    sum+=x;
                }
            }
        }
        System.err.println(sum);

    }
    public static boolean isPrime(int n){
        if(n<2){
            return false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
    } return true;

}
}