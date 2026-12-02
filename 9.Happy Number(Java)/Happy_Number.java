
import java.util.*;

class Solution {

    public static void main(String[] args) {
        Solution number = new Solution();

        System.out.println(number.isHappy(2));

    }

    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        while (n != 0) {
            int next = sumOfSquares(n);
            if (next == 1) {
                return true;
            } else if (!set.contains(n)) {
                set.add(n);
                n = next;
            } else {
                break;
            }
        }
        return false;
    }

    public int sumOfSquares(int n) {
        int sum = 0;
        while (n > 0) {
            sum += (n % 10) * (n % 10);
            n = n / 10;
        }
        return sum;
    }
}
