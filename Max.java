public class Max {
    public static void main(String[] args) {
        int[] arr = {1, 3, 23, 9, 18};
        // System.out.println(max(arr));  //1
        System.out.println(maxRange(arr,1,3));
    }

    // private static int max(int[] arr)  //1
    private static int maxRange(int[] arr,int start,int end) {
        // int maxVal = arr[0];  //1 initialize with first element
        int maxVal = arr[start];
        // for (int i = 1; i < arr.length; i++)   //1 start from index 1
        for (int i = 1; i < arr.length; i++){
            if (arr[i] > maxVal) {
                maxVal = arr[i];
            }
        }
        return maxVal;
    }
}

// if array is null
//     if(end>start){
//         return -1;
//     }
//     if(arr==null){
//         return -1;
//     }
    

// if array is empty
// static int max(int[] arr){
//     if(arr.length==0){
//         return -1;
//     }
// }
