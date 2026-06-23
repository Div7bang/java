
import java.util.*;

// public class twoDArray {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int rows=sc.nextInt();
//         int cols=sc.nextInt();

//         int[][] numbs=new int[rows][cols];
//         for(int i=0;i<rows;i++){
//             for(int j=0;j<cols;j++){
//                 numbs[i][j]=sc.nextInt();
//             }
//         }
        // for(int i=0;i<rows;i++){
        //     for(int j=0;j<cols;j++){
        //         System.out.print(numbs[i][j]+" ");
        //     }
        //     System.out.println();
        // }
//     }
// }

//make a matrix and find x and print its index
public class twoDArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();

        int[][] numbs=new int[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                numbs[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(numbs[i][j]+" ");
            }
            System.out.println();
        }
        int x=sc.nextInt();
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(numbs[i][j]==x){
                    System.out.println("x found at index {"+i+","+j+"}");
                }
            }
        }
    }
}   