import java.util.Scanner;
//store 3 roll numbers
// public class array {
//     public static void main(String[] args) {
//         // int[] roll=new int[5];
//         // int[] roll2={23,51,16,76};
        
//         // int[] ros;//declaration of array ,ros is getting defined in stack
//         // ros=new int[5];//initialisation,object is getting created in memory

//         // System.out.println(ros[1]);

//         // int[] marks=new int[3];
//         // marks[0]=12;
//         // marks[1]=34;
//         // marks[2]=23;
//         int marks[]={23,41,56};
        
//         // System.out.println(marks[0]);
//         // System.out.println(marks[1]);
//         // System.out.println(marks[2]);
//         for(int i=0;i<3;i++){
//             System.out.println(marks[i]);
//         }
//     }
// }

//input from user
public class array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int numb[]=new int[size];

        for(int i=0;i<size;i++){
            numb[i]=sc.nextInt();
        }

        int x=sc.nextInt();

        // for(int i=0;i<size;i++){
        //     System.out.println(numb[i]);
        // }
        for(int i=0;i<numb.length;i++){
            if(numb[i]==x){
                System.out.println("x found at index:"+ i);
            }
        }
        // for(int num:numb ){ //for every element in array,print the element
        //     System.out.println(num+"   ");//num represents elemnt of array
        // }

        // System.out.println(Arrays.toString(numb));
    }
}
