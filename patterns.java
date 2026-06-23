// import java.util.Scanner;

// public class patterns {
//     public static void main(String[] args) {
//         for(int i=0;i<5;i++){
//             System.out.println("*");
//         }
//     }
// }

//nested loops
// public class patterns {
//     public static void main(String[] args){
//         for(int i=0;i<4;i++){
//             for(int j=0;j<5;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

//hollow rectangle pattern
// public class patterns{
//     public static void main(String[] args){
//         int n=4;
//         int m=5;
//         for(int i=1; i<=n;i++){
//             for(int j=1;j<=m;j++){
//                 if(i==1||j==1||i==n||j==m){
//                     System.out.print("*");
//                 }
//                 else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
        
//     }
// }

//half pyramid
// public class patterns{
//     public static void main(String[] args){
        // for(int i=1; i<=4;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
//         }
//     }
// }

//inverted half pyramid
// public class patterns{
//     public static void main(String[] args){
//         for(int i=4; i>=1;i--){
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

//half pyramid rotated 180 deg
// public class patterns{
//     public static void main(String[] args){
//         int n=4;
    
//         for(int i=1;i<=n;i++){
//             //space print
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" ");
//             }
//             //star print
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

// half pyramid numbers
// public class patterns{
//     public static void main(String[] args){
//         for(int i=1; i<=5;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(j+" ");
//             }
//             System.out.println();
//         }
//     }
// }        

//inverted half pyramid with numbers
// public class patterns{
//     public static void main(String[] args){
//         for(int i=5; i>=1;i--){//for(int i=1; i<=5;i++)
//             for(int j=1;j<=i;j++){//j=n-i+1
//                 System.out.print(j+" ");
//             }
//             System.out.println();
//         }
//     }
// }

//Floyd's triangle
// public class patterns{
//     public static void main(String[] args){
//         int n=5;
//         int number=1;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(number+" ");
//                 number++;
//             }
//             System.out.println();
//         }
//     }
// }

//0-1 triangle
public class patterns{
    public static void main(String[] args){
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                int sum=i+j;
                if(sum%2==0){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
}