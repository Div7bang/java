
import java.lang.reflect.*;
import java.util.Arrays;

// public class LinearSearch {
//     public static void main(String[] args){
//         int[] nums = {23, 45, 1, 6, 7, -5, -12, 28, 34};
//         int target = 7;
//         int ans = linearSearch(nums, target);  

//         System.out.println(ans); 
//     }

//     static int linearSearch(int[] arr, int target){
//         if(arr.length == 0){
//             return -1;
//         }
//         for (int i = 0; i < arr.length; i++) {
//             int elem = arr[i];
//             if(elem == target){
//                 return i;  // return index if found
//             }
//         }
//         return -1;  // return -1 if not found
//     }
// }


//search in string
public class LinearSearch{
    
    public static void main(String[] args){
        String name="divya";
        char target='a';
        System.out.println(search(name,target));

        // System.out.println(Arrays.toString(name.toCharArray()));
    }
    static boolean search(String str,char target){
        if(str.length()==0){
            return false;
        }
        // for(char ch:str.toCharArray()){
        //     if(ch==target){
        //         return true;
        //     }
        // }
        for(int i=0;i<str.length();i++){
            if(target==str.charAt(i)){
                return true;
            }
        }
        return false;
    }
    
}
