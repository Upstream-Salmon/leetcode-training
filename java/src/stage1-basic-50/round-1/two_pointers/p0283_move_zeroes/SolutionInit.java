package two_pointers.p0283_move_zeroes;

import java.util.Arrays;

public class SolutionInit {
    public void moveZeroes(int[] nums) {
        int lastNonZeroIdx = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[lastNonZeroIdx] = nums[i];
                lastNonZeroIdx++;
            }
        }
        for (int i = lastNonZeroIdx; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    public static void main(String[] args) {
        SolutionInit sol = new SolutionInit();
        int[] arr = {0, 1, 0, 3, 12};
        sol.moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
    }
}
