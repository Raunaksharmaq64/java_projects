public class floorInShortedArray {
    //Given a sorted array arr[] and an integer x, find the index (0-based) of the largest
    // element in arr[] that is less than or equal to x. This element is called the floor of x.
    // If such an element does not exist, return -1.


    public static int floorOfAr(int[]arr,int x){
        int lo=0;
        int hi=arr.length-1;
        int indx=-1;



        while (lo<=hi){
            int mid=(lo+hi)/2;

            if (arr[mid]>x){
                // go left
                hi=mid-1;
            }else {
                indx=mid;
                lo=mid+1;
            }
        }
        return indx;
    }

    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,6,8};
        System.out.println(floorOfAr(arr,7));;

    }
}
