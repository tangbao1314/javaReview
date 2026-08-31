import java.util.Arrays;

/**
 * @ClassName Test
 * @Description none
 * @Author lenovo
 * @Date 2026/3/10 15:51
 * @Version 1.0
 */

public class Test {
    public static  int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int max = nums.length - 1;
        int count = 0;
        for(; max >= 2; ){
            int left = 0;
            int right = max -1;
            while(left < right){
                if(nums[left] + nums[right] > nums[max]){
                    count += (right - left);
                    right--;
                }else{
                    left ++;
                }
            }
            max--;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 3, 4};
        int count;
        count = triangleNumber(arr);
        System.out.println(count);
    }
}
