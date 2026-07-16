package sorts;

public class MergeSort {
    public static void main(String[] args) {
        int[] nums = {4, 2, 6, 8, 7, 3, 1, 0, 5};
        for (int n : nums) {
            System.out.printf("%d |", n);
        }
        System.out.println();
        nums = mergeSort(nums);
        for (int n : nums) {
            System.out.printf("%d |", n);
        }
    }

    private static int[] mergeSort(int[] nums) {

        if (nums.length <= 1) {
            return nums;
        }

        int mid = nums.length / 2;

        int[] left = new int[mid];
        int[] right = new int[nums.length - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = nums[i];
        }
        for (int i = mid; i < nums.length; i++) {
            right[i - mid] = nums[i];
        }

        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
    }

    private static int[] merge(int[] left, int[] right) {
        int[] finalRes = new int[left.length + right.length];

        int l = 0;
        int r = 0;
        int f = 0;

        while (l < left.length && r < right.length) {

            if (left[l] <= right[r]) {
                finalRes[f] = left[l];
                l++;
                f++;

            } else {

                finalRes[f] = right[r];
                r++;
                f++;
            }
        }
        while (l < left.length) {
            finalRes[f] = left[l];
            l++;
            f++;
        }

        while (r < right.length) {
            finalRes[f] = right[r];
            r++;
            f++;
        }
        return finalRes;


    }
}