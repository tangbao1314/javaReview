import java.util.Scanner;
import java.util.Stack;

/**
 * @ClassName Tap1
 * @Description none
 * @Author lenovo
 * @Date 2026/3/4 16:31
 * @Version 1.0
 */
public class Tap1 {

    /*
    * 1.二分查找方法
    * 2.设置两个索引
    *3.通过mid = （left + right） / 2可以求平均值，也可以有效防止值溢出
    *4.不断修正左右索引，最终试出来值在哪里
    * 5.如果最终发现没有，那么就返回- 1
    * */

    public static int BinarySearch(int[] array, int target){
        if (array == null || array.length == 0){
            return -1;
        }
        int left = 0;
        int right = array.length - 1;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if (array[mid] == target){
                return mid;
            }else if(array[mid] > target){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return -1;
    }

    public void mobileZero(int[] array){
        int cur = 0;
        int des = -1;
        while(cur < array.length){
            if (array[cur] == 0){
            }else{
                des ++;
                swap(array, des, cur);
            }
            cur ++;
        }
    }

    public void swap(int[] array, int i , int j){
        int tem = array[i];
        array[i] = array[j];
        array[j] = tem;
    }
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            // 注意 hasNext 和 hasNextLine 的区别
            while (in.hasNextInt()) { // 注意 while 处理多个 case
                String str = in.nextLine();
                Stack<Character> stack1 = new Stack<>();
                func(str, stack1);
            }
        }
        public static String func(String str, Stack  stack1){
            for(int i = 0; i < str.length() ; i ++){
                Character ch = str.charAt(i);
                if(stack1.isEmpty() || stack1.peek() != ch ){
                    stack1.push(ch);
                }
            }
            Stack<Character> stack2 = new Stack<>();
            for(int j = 0; j < stack1.size(); j ++){
                stack2.push((Character)stack1.pop());
            }

            if(stack2.isEmpty()){
                return "0";
            }
            StringBuilder sb = new StringBuilder();
            for(int i = 0; i < stack2.size(); i ++){
                sb.append(stack2.pop());
            }
            return sb.toString();
        }
    }
