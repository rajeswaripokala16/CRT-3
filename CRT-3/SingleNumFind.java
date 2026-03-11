public class SingleNumFind {
    public static void main(String[] args) {
        int[] nums = { 4, 5, 6, 4, 5, 6, 8 };

        int xor = 0;
        for (int i = 0; i < nums.length; i++) {
            xor ^= nums[i];
        }
        System.out.println("The single number is: " + xor);
    }
}
