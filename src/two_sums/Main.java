package two_sums;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1, 2, 5, 6, 7, 8};
        int target = 11;

        findTwoSums(nums, target);
    }

    public static void findTwoSums(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int sum = nums[left] + nums[right];

            if (sum == target) {
                System.out.println(nums[left] + " + " + nums[right] + " = " + target);
                return;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("Mos keladigan sonlar topilmadi!");
    }
}
