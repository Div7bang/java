import java.util.Scanner;
// public class loops {
//     public static void main(String[] args) {
//         for(int i=0;i<5;i++){
//             System.out.println(i+ " hello");
//         }
//     }
// }

//while loop
// public class loops{
//     public static void main(String[] args){
//         int i=0;
//         while(i<10){
//             System.out.println(i);
//             i++;
//         }
//     }

// }

//do while loop
// public class loops{
//     public static void main(String[] args){
//         int i=0;
//         do { 
//             System.out.println(i);
//             i++;
//         } while (i<10);
//     }
// }

//print sum of first n natural numbers
// public class loops{
//      public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int n= sc.nextInt();

//         int sum=0;
//         for(int i=0;i<=n;i++){
//             sum=sum+i;
            
//         }
//         System.out.println(sum);
//      }
// }

//print table of a number input by user
public class loops{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt(); 

        for(int i=0;i<11;i++){
            System.out.println(i*n);
        }
        
    }
}