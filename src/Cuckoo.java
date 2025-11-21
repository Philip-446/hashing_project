import java.util.*;

public class Cuckoo {
    static final int p = 8191;

    private static class Table {
        private int a;
        private int b;
        int[] table;
        public Random rand = new Random();

        Table() {
            a = rand.nextInt(p - 1) + 1;
            b = rand.nextInt(p);
            table = new int[67];
            Arrays.fill(table, -1);
        }

        public int getA() { return a; }
        public int getB() { return b; }
        public int[] getTable() { return table; }

        public void rehash() {
            a = rand.nextInt(p - 1) + 1;
            b = rand.nextInt(p);
        }
    }

    private Table T1;
    private Table T2;

    public Cuckoo() {
        this.T1 = new Table();
        this.T2 = new Table();
    }

    private int hashValue(int key, Table tab) {
        long calc = ((long) tab.getA() * (long) key + tab.getB()) % p;
        if (calc < 0) calc += p;
        return (int)(calc % 67);
    }

    public void hash(int key) {
        while (true) {
            boolean onFirst = true;

            for (int i = 0; i < 2*67; i++) {

                if (onFirst) {
                    int idx = hashValue(key, T1);

                    if (T1.getTable()[idx] == -1) {
                        T1.getTable()[idx] = key;
                        return;
                    } else {
                        int temp = T1.getTable()[idx];
                        T1.getTable()[idx] = key;
                        key = temp;
                        onFirst = false;
                    }

                } else {
                    int idx = hashValue(key, T2);

                    if (T2.getTable()[idx] == -1) {
                        T2.getTable()[idx] = key;
                        return;
                    } else {
                        int temp = T2.getTable()[idx];
                        T2.getTable()[idx] = key;
                        key = temp;
                        onFirst = true;
                    }
                }
            }

            T1.rehash();
            T2.rehash();
        }
        //hash(key);
    }

    public void printTable() {
        System.out.println(" TABLE 1 ");
        for (int i = 0; i < 67; i++) {
            System.out.print("Bucket " + i + ": ");
            if (T1.getTable()[i] == -1)
                System.out.println("empty");
            else
                System.out.println(T1.getTable()[i]);
        }

        System.out.println("\n TABLE 2 ");
        for (int i = 0; i < 67; i++) {
            System.out.print("Bucket " + i + ": ");
            if (T2.getTable()[i] == -1)
                System.out.println("empty");
            else
                System.out.println(T2.getTable()[i]);
        }
    }

    public static void main(String[] args) {


        int[] keys = {
                327, 91, 5081, 774, 216, 9830, 441, 6722, 155, 803, 1299, 4401, 72, 991,
                5208, 3817, 640, 2889, 7412, 190, 557, 6801, 312, 4299, 77, 2310, 915, 7741, 508, 3199,
                6602, 284
        };


        Cuckoo cuckoo = new Cuckoo();
        for (int key : keys) {

            cuckoo.hash(key);
        }
        cuckoo.printTable();
    }
}
