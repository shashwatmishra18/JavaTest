package OOPs;

public class pgmm2 {
    public static void main(String[] args) {
        int count = 0, sum = 0;

        // Loop from 1 to 100
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {  // check odd
                count++;
                sum += i;
            }
        }

        System.out.println("Total odd numbers between 1 and 100 = " + count);
        System.out.println("Sum of odd numbers = " + sum);
    }
}
