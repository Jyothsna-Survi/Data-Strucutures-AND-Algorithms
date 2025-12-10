package Trees;


class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}

public class ValidateBinarySearchTree {

    public static boolean isValidBST(TreeNode root) {
        return helper(root, null, null);
    }

    private static boolean helper(TreeNode node, Integer low, Integer high) {
        if (node == null) return true;

        if ((low != null && node.val <= low) || (high != null && node.val >= high)) 
            return false;

        return helper(node.left, low, node.val) && helper(node.right, node.val, high);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);

        System.out.println("Is valid BST? " + isValidBST(root));

        root.right.left = new TreeNode(0); // violates BST
        System.out.println("Is valid BST? " + isValidBST(root));
    }
}
