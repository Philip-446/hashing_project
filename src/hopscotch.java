import java.util.*;

public class hopscotch {
    static final int p = 8191;

    private static class Table {
        private int a, b;
        int[] table;
        Random rand = new Random();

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
            Arrays.fill(table, -1);
        }
    }

    private Table T1;
    private int[] bitmap;

    public hopscotch() {
        T1 = new Table();
        bitmap = new int[67];
        Arrays.fill(bitmap, 0);
    }

    private int hashValue(int key, Table tab) {
        int calc = (tab.getA() * key + tab.getB()) % p;
        if (calc < 0) calc += p;
        return calc % 67;
    }

    public void hash(int key) {
        int home = hashValue(key, T1);

        for (int i = 0; i < 4; i++) {
            int pos = (home + i) % 67;

            if (T1.getTable()[pos] == -1) {
                T1.getTable()[pos] = key;
                setBit(home, i);
                return;
            }
        }

        T1.rehash();
        Arrays.fill(bitmap, 0);
        hash(key);
    }

    private void setBit(int home, int offset) {
        int bit = 3 - offset;
        bitmap[home] |= (1 << bit);
    }

    public void printTable() {
        System.out.println();
        for (int i = 0; i < 67; i++) {
            System.out.print("Bucket " + i + ": ");
            if (T1.getTable()[i] == -1)
                System.out.print("empty");
            else
                System.out.print(T1.getTable()[i]);

            String bits = String.format("%4s", Integer.toBinaryString(bitmap[i])).replace(' ', "0".charAt(0));
            System.out.println("   " + bits);
        }
    }

    public static void main(String[] args) {
        int[] keys = {
                327, 91, 5081, 774, 216, 9830, 441, 6722, 155, 803, 1299, 4401, 72, 991,
                5208, 3817, 640, 2889, 7412, 190, 557, 6801, 312, 4299, 77, 2310, 915,
                7741, 508, 3199, 6602, 284
        };

        hopscotch h = new hopscotch();
        for (int k : keys)
            h.hash(k);

        h.printTable();
    }
}
