public class KadensMaxSubArrSum {

    public static void main(String[] args) {
        int[] arr = { 2, 4, 5, 6, 8, 9, 7, 10, 1 };
        int currsum = arr[0];
        int maxsum = arr[0];

        for (int i = 0; i < arr.length; i++) {
            currsum = Math.max(currsum + arr[i], arr[i]);
            maxsum = Math.max(maxsum, currsum);

        }

        System.out.println("Max Sum Sub Array:" + maxsum);
    }

}
