public class EncryptedTree {
        public static boolean findTarget(int[] bt, int t) {
            return dfs(bt, t, 0, 1);
        }
        private static boolean dfs(int[] bt, int t, int index, int value) {
            if (index >= bt.length || bt[index] == -1) {
                return false;
            }
            if (value == t) {
                return true;
            }
            int leftIdx = 2 * index + 1;
            int rightIdx = 2 * index + 2;
            return dfs(bt, t, leftIdx, 3 * value + 1) ||
                    dfs(bt, t, rightIdx, 2 * value + 5);
        }
        public static void main(String[] args) {
            int[] bt = {-2, -2, -1, -2, -1};
            int t = 1;
            System.out.println(findTarget(bt, t));
            System.out.println(findTarget(bt, 4));
            System.out.println(findTarget(bt, 7));
            System.out.println(findTarget(bt, 13));
        }
    }

