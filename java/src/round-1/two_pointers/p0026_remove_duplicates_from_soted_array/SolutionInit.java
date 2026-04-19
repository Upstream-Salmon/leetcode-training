package two_pointers.p0026_remove_duplicates_from_soted_array;

public class SolutionInit {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0)
            return 0;
        int insertIdx = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[insertIdx] = nums[i];
                insertIdx++;
            }
        }
        return insertIdx;
    }

    public static void main(String args[]) {
        SolutionInit sol = new SolutionInit();
        int result = sol.removeDuplicates(new int[] {1, 1, 2});
        System.out.println(result);
    }
}
