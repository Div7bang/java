import  java.util.*;
import javax.sound.midi.Soundbank;
// public class Function {
//     public static void printMyName(String name){
//         System.out.println(name);
//         return;
//     }
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         String name=sc.next();

//         printMyName(name);
// }
// }

//sum of two numbers
// public class Function{
//     public static int calculateSum(int a,int b){
//         int sum=a+b;
//         return sum;
//     }
//     public static void main(String args[]){
        // Scanner sc=new Scanner(System.in);
        // int a=sc.nextInt();
        // int b=sc.nextInt();

//         int sum=calculateSum(a,b);
//         System.out.println("sum of two numbers: "+sum);
//     }
// }

//multiplication of two numbers
// public class Function{
//     public static int calculateProd(int a,int b){
//         // int prod=a*b;
//         return a*b;
//     }
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();

//         // int prod= calculateProd(a,b);
//         System.out.println("Product of two numbers: "+calculateProd(a,b));
//     }
// }

//factorial 
public class Function{
    public static void factorial(int n){
        if(n<0){
            System.out.println("negative number");
            return;
        }
        int factorial=1;
        for(int i=n;i>=1;i--){
            factorial=factorial*i;
        }
        System.out.println(factorial);
        return;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(); 

        factorial(n);
    }
}