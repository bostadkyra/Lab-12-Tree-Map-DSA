import java.util.Random;

public class BSTTest {
    private static final Random RNG = new Random();

    private static class Trial{

        Trial(){

        }
    }

    private static Trial runTrial(int n, int k){
        BinarySearchTree tree = new BinarySearchTree();
        int[] values = new int[n];

        for (int i=0; i<n; i++){
            int v = RNG.nextInt(k) + 1; //range of 1 to k (inclusive)
            tree.insert(v);
            values[i] = v;
        }

        for (int v: values){
            boolean r = tree.find(v);
            if (!r){
                throw new IllegalStateException("Value " + v + " should be in the tree");
            }
        }
        return new Trial();
    }

    public static void main(String[] args){
        final int trials = 10;
        final int[] counts = {100, 1000, 10000};

        System.out.printf("%7s %9s %7s %11s %15s%n", //printf used to format the strings
            "N", "K", "Trials", "Avg Height", "Avg Nodes/Find");
        System.out.println("-".repeat(55));

        for (int n : counts){
            int k = 10000; //same range as lab example

            for (int t = 0; t < trials; t++){
                Trial result = runTrial(n,k);
            }
            System.out.printf("%7d %9d %7d %11.2f %15.2f%n", //.2 rounds to two decimal places
                    n, k, trials,  / trials, /trials);
        }
    }
}
