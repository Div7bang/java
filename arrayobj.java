import java.util.*;  

public class arrayobj {  
    public static void main(String[] args){  
        int[] arr = new int[5];   

        Scanner sc = new Scanner(System.in);  
        String[] str = new String[4];  

        for(int i = 0; i < str.length; i++){  
            str[i] = sc.next();     
        }  

        System.out.println(Arrays.toString(str));  

        str[1]="devi";
        System.out.println(Arrays.toString(str)); 
    }  
}
