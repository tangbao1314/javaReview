import javax.swing.tree.TreeNode;
import java.util.Scanner;
import java.util.Stack;

/**
 * @ClassName Tap2
 * @Description none
 * @Author lenovo
 * @Date 2026/3/7 7:37
 * @Version 1.0
 */
public class Tap2 {
    class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }
    int preIndex;
    int[] preorder;
    int[] inorder;
    public TreeNode builderTree(int[] preorder, int[] inorder){
        this.preorder = preorder;
        this.inorder = inorder;
        return build(0, inorder.length - 1);
    }

    private TreeNode build(int l, int r) {
        if(l > r){
            return null;
        }
        //找到第一个要生成的跟
        //其次创建出来节点
        //preIndex++
        //找到中序数组里的值
        int rootVal = preorder[preIndex];
        TreeNode root = new TreeNode(rootVal);

        preIndex++;
        int mid = findMid(rootVal, l, r);

        root.left = build(l, mid - 1);
        root.right = build(mid + 1, r);

        return root;
    }

    private int findMid (int val, int l , int r){
        for (int i = l; i <= r; i++) {
            if (inorder[i] == val){
                return i;
            }
        }
        return -1;
    }

}
