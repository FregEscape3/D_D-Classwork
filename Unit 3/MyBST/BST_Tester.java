public class BST_Tester {
    public static void main(String[] args) {
        MyBST<Integer> testBST = new MyBST<>();
        testBST.add(50);
        testBST.add(20);
        testBST.add(40);
        testBST.add(60);
        testBST.add(70);
        System.out.println(testBST.toString());
        testBST.remove(60);
        testBST.remove(70);
        System.out.println(testBST.toString());
    }
}
