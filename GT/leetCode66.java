package GT;
import java.util.*;

public class leetCode66 {
    public static int[] plusOne(int[] digits) {
        int i = digits.length - 1;
        while ( i >= 0 ) {
            if (digits[i] < 9) {
                digits[i] ++;
                return digits;
            }
            else {
                digits[i] = 0;
                i --;
            }
        } 
        int n = digits.length + 1;
        int[] digits2 = new int[n];
        for (int j = 0; j < n; j ++) {
            if (j == 0) {
                digits2[j] = 1;
                continue;
            }
            digits2[j] = 0;
        }
        return digits2;

    }
    public static void main(String[] args) {
        // int[] digits ;
        int[] digits = {9};
        System.out.println(Arrays.toString(plusOne(digits)));

    }
}
