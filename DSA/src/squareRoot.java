public class squareRoot {



    public static void main(String[] args) {

        int[]arr={1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};

        int n=arr.length-1;
        int elem=0;
        int root=15;
        int count=-1;

        while (root>=elem) {

            for (int i = 0; i <= n; i++) {
                elem= arr[i]*arr[i];

            }
            count++;

        }
        System.out.println(count);
    }

}
