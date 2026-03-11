class EvenOrOdd {
    public static void main(String[] args) {
        int num = 5;
        if ((num & 1) == 0) {
            System.out.println(num + " is an even number.");
        } else {
            System.out.println(num + " is an odd number.");
        }
    }
}