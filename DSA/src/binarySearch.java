public class binarySearch {
   static int[] arr={22,23,31,45,60,79,87,91,99,115};

    public static void binarySearch(int[]arr,int target){
        int high=arr.length-1;
        int low=0;

        while (low<=high){

            int mid=(low+high)/2;

            if (target>arr[mid]){
                high=mid-1;

            } else if (target<arr[mid]) {
                low=mid+1;

            }else{
                System.out.println("mil gya : "+mid);
                break;
            }
        }

    }

    public static void main(String[] args) {
        binarySearch(arr,60);

    }
}
