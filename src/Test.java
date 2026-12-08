import java.util.ArrayList;
import java.util.Random;
import java.util.TreeMap;

public class Test {
    private static final Random RNG = new Random();

    private static class Trial {
        private final long treeTimeNanos;
        private final long mapTimeNanos;

        Trial(long treeTimeNanos, long mapTimeNanos){
            this.treeTimeNanos = treeTimeNanos;
            this.mapTimeNanos = mapTimeNanos;
        }

        long getTreeTimeNanos(){
            return treeTimeNanos;
        }

        long getMapTimeNanos(){
            return mapTimeNanos;
        }
    }

    private static Trial runTrial(int n, int k){
        BinarySearchTree tree = new BinarySearchTree();
        TreeMap<Integer,Integer> map = new TreeMap<>();
        int[] treeValues = new int[n];
        ArrayList<Integer> mapValues = new ArrayList<>();

        for (int i=0; i < n; i++){
            int v = RNG.nextInt(k) + 1; //range of 1 to k (inclusive)
            tree.insert(v);
            map.put(v,v);
            treeValues[i] = v;
            mapValues.add(v);
        }

        long totalTreeTime = 0;
        for (int v: treeValues){
            long startTime = System.nanoTime();
            boolean r = tree.find(v);
            long endTime = System.nanoTime();
            totalTreeTime += endTime - startTime; //will convert to ms at the end to avoid short operations rounding to 0
            if (!r){
                throw new IllegalStateException("Value " + v + " should be in the tree");
            }
        }

        long totalMapTime = 0;
        for (Integer v: mapValues){ //Integer use instead of int because .get() takes an object and you don't want to count the conversion from int to Integer in the timing
            long startTime = System.nanoTime();
            Integer r = map.get(v);
            long endTime = System.nanoTime();
            totalMapTime += endTime - startTime;
            if (r == null){
                throw new IllegalStateException("Value " + v + " should be in the map");
            }
        }
        return new Trial(totalTreeTime, totalMapTime);
    }

    public static void main(String[] args){
        final int trials = 10;
        final int[] counts = {1000, 10000, 100000};

        System.out.printf("%7s %9s %7s %18s %18s%n", //printf used to format the strings
            "N", "K", "Trials", "Avg BST Time (ms)", "Avg Map Time (ms)");
        System.out.println("-".repeat(65));

        for (int n : counts){
            int k = 1000000; //same range for every trial, large enough so duplicate values are rare even at higher N values

            long treeSum = 0;
            long mapSum = 0;

            for (int t = 0; t < trials; t++){
                Trial result = runTrial(n,k);
                treeSum += result.getTreeTimeNanos();
                mapSum += result.getMapTimeNanos();
            }

            double avgTreeMs = treeSum / (double) trials / 1000000; //important to cast trials as a double so the division does not drop the remainder
            double avgMapMs = mapSum / (double) trials / 1000000; //1000000 converts nanoseconds to milliseconds

            System.out.printf("%7d %9d %7d %18.3f %18.3f%n", //.3 rounds to three decimal places
                    n, k, trials, avgTreeMs, avgMapMs);
        }
    }
}
