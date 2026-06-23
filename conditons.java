import java.util.Scanner;
//if else conditons

// public class conditons {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int age=sc.nextInt();

//         if(age>18){
//             System.out.println("adult");
//         }
//         else{
//             System.out.println("not adult");
//         }
//     }
// }

// public class conditons{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int x=sc.nextInt();

//         if(x%2==0){
//             System.out.println("even number");
//         }
//         else{
//             System.out.println("odd number");
//         }
//     }
// }

//if-else if:

// public class conditons{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();

//         if(a==b){
//             System.out.println("a is equal to be");
//         }
//         else if(a>b){
//             System.out.println("a is greater");
//         }
//         else{
//             System.out.println("a is lesser");
//         }
//     }
// }

// public class conditons{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int button=sc.nextInt();

//         if(button==1){
//             System.out.println("hello");
//         }
//         else if(button==2){
//             System.out.println("namaste");
//         }
//         else if(button ==3){
//             System.out.println("bonjour");
//         }
//         else{
//             System.out.println("invalid");
//         }
//     }
// }

public class conditons{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int button=sc.nextInt();

        switch (button) {
            case 1 :System.out.println("hello");
            break;
            case 2:System.out.println("namaste");
            break;
            case 3:System.out.println("bonjour");
            break;    
            default:System.out.println("invalid");
        
        }
    }
}
