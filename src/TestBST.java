public class TestBST {
    public static void main(String[] args) {
        BinarySearchTree<Integer, String> tree = new BinarySearchTree<>();

        tree.put(5, "A");
        tree.put(2, "B");
        tree.put(8, "C");
        tree.put(1, "D");

        for (var elem : tree) {
            System.out.println("key = " + elem.getKey() +
                    ", value = " + elem.getValue());
        }
    }
}
