// public class BinarySearch {
// public static void main(String[] args) {
//         int[] arr={-22,-11,9,12,34,38,56,78};
//         int target=34;
//         int ans=binarySearch(arr, target);
//         System.out.println(ans);
//     }
//     static int binarySearch(int[] arr,int target){
//         int start=0;
//         int end=arr.length-1;
//         while(start<=end){
//             int mid=start+(end-start)/2;

//             if (target<arr[mid]){
//                 end=mid-1;
//             }
//             else if(target>arr[mid]){
//                 start=mid+1;
//             }
//             else{
//                 return mid;
//             }
//         }
//         return -1;
//     }
// }

//order agnostic binary search

public class BinarySearch{
    public static void main(String[] args){
        // int[] arr={-22,-11,9,12,34,38,56,78};
        int[] arr={194,99,76,45,34,27,18,7,4,1,-1,-15};
        int target=-1;
        int ans=orderAgnosticbinarySearch(arr,target);
        System.out.println(ans);
    }
        static int orderAgnosticbinarySearch(int[] arr,int target){
        int start=0;
        int end=arr.length-1;

        //find whether array is sorted in ascending or descending
        boolean isAsc=arr[start]<arr[end];
        // if(arr[start]<arr[end]){
        //     isAsc=false;
        // }
        // else{
        //     isAsc=true;
        // }
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
        if(isAsc){
            if (target<arr[mid]){
                end=mid-1;
            }
            else {
                start=mid+1;
            }
        }
        else{
                if (target>arr[mid]){
                end=mid-1;
            }
            else {
                start=mid+1;
            }
            }
        }
        return -1;
    }

}