package BST_CODE;

import java.util.Scanner;

class Node{
        int data;
        Node left,right;
        public Node(int val){
            data=val;
            left=right=null;
        }
    }

public class code {
    
        Node root;
        //create Node
        Node insert(Node root,int val){
            if(root==null){
                return new Node(val);
            }
            if(val<root.data){
                root.left=insert(root.left, val);
            }
            else if(val>root.data){
                root.right=insert(root.right, val);
            }
            return root;
        }
        //Search
        boolean search(Node root,int key){
            if(root==null) return false;
            if(root.data==key) return true;
            if(key<root.data){
                return search(root.left, key);
            }else{
                return search(root.right, key);
            }
        }
        Node findMin(Node root){
            while (root.left!=null) {
                root=root.left;
            }
            return root;
        }
        //Delet Node
        Node delete(Node root,int key){
            if(root==null) return null;
            if(key<root.data){
                root.left=delete(root.left, key);
            }
            else if(key>root.data){
                root.right=delete(root.right, key);
            }else{
                if(root.left==null){
                    return root.right;
                }else if(root.right==null){
                    return root.left;
                }
                Node temp=findMin(root.right);
                root.data=temp.data;
                root.right=delete(root.right, temp.data);
            }
            return root;
        }
        void inorder(Node root){
            if(root==null) return;
            inorder(root.left);
            System.out.println(root.data+" ");
            inorder(root.right);
        }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        code tree=new code();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            tree.root=tree.insert(tree.root, x);
        }
        tree.inorder(tree.root);
        System.out.println(tree.search(tree.root, 10));
        tree.root=tree.delete(tree.root, 10);
        tree.inorder(tree.root);
        sc.close();
        
    }
}
