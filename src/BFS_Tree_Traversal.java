import javax.swing.tree.TreeNode;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFS_Tree_Traversal {
    public static void main(String[] args) {
        BFS_Tree_Traversal tree = new BFS_Tree_Traversal();

    }

    private class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
    }

    private TreeNode root;

    public List<List<Integer>> levelOrder(TreeNode root) {
       List<List<Integer>> list = new ArrayList<>();

       if(root == null){
           return list;
       }

        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.offer(root);

        while(!queue.isEmpty()){
            int levelSize = queue.size();
            List<Integer> levelList = new ArrayList<>(levelSize);
            for(int i=0; i<levelSize; i++){
                TreeNode node = queue.poll();
                levelList.add(node.val);
                if(node.left != null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.left);
                }
            }
            list.add(levelList);
        }
        return list;
    }

    public int levelOrderSuccessor(int key){
        return levelOrderSuccessor(root, key).val; 
    }

    //Level Order Successor -> the element in the tree which is just after the given key
    private TreeNode levelOrderSuccessor(TreeNode node, int key){
        if(node == null){
            return null;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(node);

        while(!queue.isEmpty()){
            int levelSize = queue.size();
            for(int i=0; i<levelSize; i++){
                TreeNode cur = queue.poll();
                if(cur.left != null){
                    queue.offer(cur.left);
                }
                if(cur.right != null){
                    queue.offer(cur.right);
                }
                if(cur.val == key){
                    return queue.poll();
                }
            }
        }
        return null;
    }
}
