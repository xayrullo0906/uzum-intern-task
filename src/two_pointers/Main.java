package two_pointers;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1,1,1,2,2,3,3,3,3};

        int[] result = removeDuplicates(nums);

        System.out.println(Arrays.toString(result));
    }

    public static int[] removeDuplicates(int[] nums) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int[] unique = new int[set.size()];
        int i = 0;
        for (int num : set) {
            unique[i++] = num;
        }
        return unique;
    }
}
