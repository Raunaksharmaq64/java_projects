public class binarySearchInMountainArray {

    static int[]arr={1,10,20,19};



    public static int Mountain(int[]arr){
        int n=arr.length-2;
        int high=n;
        int low=1;

        while (low<=high){
            int mid=(high+low)/2;

            if (arr[mid]>arr[mid-1]&&arr[mid]>arr[mid+1]){


                return mid;
            }else if(arr[mid]>arr[mid-1]&&arr[mid]<arr[mid+1]){

                low=mid+1;
            }else {
                high=mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(Mountain(arr));
    }
}
