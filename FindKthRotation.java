public class FindKthRotation {
    public static int findKRotation(int arr[]) {
        // Code here
        int start = 0, end = arr.length-1;
        
        while (start<=end) {
            int mid = start + (end-start) / 2;
            
            if (mid < end && arr[mid]>arr[mid+1]) {
                return mid+1;
            } 
            if (mid >start && arr[mid]<arr[mid-1]) {
                return mid;
            }
            
            if (arr[mid]<arr[start]) {
                end = mid-1;
            } else {
                start = mid+1;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int arr[] = {6, 9, 2, 4};
        System.out.println(findKRotation(arr));
    }
}
