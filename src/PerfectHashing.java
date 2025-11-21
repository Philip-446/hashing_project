import java.util.*;

class PerfectHashing {

    static final int p = 8191;

    private static class BucketHash {
        int a, b, size;
        int[] table;

        BucketHash(int[] keys) {
            Random r = new Random();
            size = keys.length * keys.length;
            if (size == 0) {
                table = new int[0];
                return;
            }

            while (true) {
                table = new int[size];
                Arrays.fill(table, -1);

                a = r.nextInt(p - 1) + 1;
                b = r.nextInt(p);

                boolean collision = false;

                for (int k : keys) {
                    int pos = ((a * k + b) % p) % size;
                    if (table[pos] != -1) {
                        collision = true;
                        break;
                    }
                    table[pos] = k;
                }

                if (!collision) break;
            }
        }
    }

    private BucketHash[] table;
    private int m;
    private int a, b;

    public PerfectHashing(int m) {
        this.m = m;
        table = new BucketHash[m];

        Random r = new Random();
        a = r.nextInt(p - 1) + 1;
        b = r.nextInt(p);
    }

    private int hash(int x) {
        return ((a * x + b) % p) % m;
    }

    public void build(int[] keys) {

        ArrayList<Integer>[] buckets = new ArrayList[m];
        for (int i = 0; i < m; i++) buckets[i] = new ArrayList<>();

        for (int k : keys) {
            int h = hash(k);
            buckets[h].add(k);
        }


        for (int i = 0; i < m; i++) {
            table[i] = new BucketHash(buckets[i].stream().mapToInt(x -> x).toArray());
        }
    }

    public void printTable() {
        for (int i = 0; i < m; i++) {
            System.out.print("Bucket " + i + ": ");
            if (table[i].table.length == 0) {
                System.out.println("empty");
                continue;
            }
            System.out.print("[ ");
            for (int x : table[i].table) {
                if (x == -1) {
                    System.out.print("empty ");
                } else {
                    System.out.print(x + " ");
                }
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> keysList = new ArrayList<>();

        while (sc.hasNextInt()) {
            keysList.add(sc.nextInt());
        }

        int[] keys = keysList.stream().mapToInt(i -> i).toArray();

        PerfectHashing h = new PerfectHashing(67);
        h.build(keys);
        h.printTable();
    }
}
