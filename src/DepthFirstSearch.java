//Is same tree chalenger
public class DepthFirstSearch {
  
  public boolean isSameTree(TreeNode p, TreeNode q){
    if (p == null && q == null) {
      return true;
    }

    if (p == null || q == null || p.val != q.val) {
      return false;
    }

    return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
  }

  public static void main(String[] args) {
    DepthFirstSearch dfs = new DepthFirstSearch();
    TreeNode p = new TreeNode(1);
    TreeNode q = new TreeNode(1);
    System.out.println(dfs.isSameTree(p, q));
  }

}
