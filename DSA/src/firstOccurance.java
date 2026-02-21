public class firstOccurance {

  static   int[]arr={0,0,1,1,2,3,4,5,5,5,6,6,7,7,7,7,7,7,7,7,8,9,9,9};
    public static int fiirstoccurance(int[]arr,int target){
        int n=arr.length-1;
        int low=0;
        int high=n;

        int idx1=-1;
        int idx2=-1;

        while (low<=high){
            int mid=(low+high)/2;
            if (arr[mid]>target){
                //go left
                high=mid-1;

            }else if(arr[mid]<target){
                //go right;
                low=mid+1;

            }else{
                idx1=mid;
                high=mid-1;

            }


        }
        return idx1;
    }
    public static void main(String[] args) {
        System.out.println(fiirstoccurance(arr,7));

    }
}
