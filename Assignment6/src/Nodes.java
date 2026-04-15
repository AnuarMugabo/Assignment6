public class Nodes {
    public class Node {
        char character;
        int frequency;
        Node left;
        Node right;


        public Node(char c, int freq, Node l, Node r) {
            this.character = c;
            this.frequency = freq;
            this.left = l;
            this.right = r;
        }
        public class Node2 {
            int val;
            Node2 left;
            Node2 right;

            public Node2(int val) {
                this.val = val;
                this.left = null;
                this.right = null;
            }
        }
    }
}
