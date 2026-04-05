package array_hash.p1299_replace_elements_with_greatest_elements_on_right_side;

public class SolutionV2 {
    public int[] replaceElements(int[] arr) {
        if (arr == null)
            return new int[0];
        int[] result = new int[arr.length];
        int rightMax = -1;
        for (int i = arr.length - 1; i >= 0; i--) {
            result[i] = rightMax;
            rightMax = Math.max(rightMax, arr[i]);
        }
        return result;
    }

    public int[] replaceElementsTemp(int[] arr) {
        if (arr == null)
            return new int[0];
        int rightMax = -1;
        for (int i = arr.length - 1; i >= 0; i--) {
            int temp = arr[i];
            arr[i] = rightMax;
            rightMax = Math.max(rightMax, temp);
        }
        return arr;
    }
}
