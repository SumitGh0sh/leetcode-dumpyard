import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            if (item[0] > maxFactor) {
                maxFactor = item[0];
            }
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
        }

        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        long[] gain = new long[n];
        int candCount = 0;
        for (int i = 0; i < n; i++) {
            int f = items[i][0];
            long p = items[i][1];
            long multiplesCount = 0;
            for (int mult = f; mult <= maxFactor; mult += f) {
                multiplesCount += freq[mult];
            }
            gain[i] = multiplesCount - 1;
            if (gain[i] > 0 && p < 2L * minPrice) {
                candCount++;
            }
        }

        long[][] cands = new long[candCount][2];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            long p = items[i][1];
            if (gain[i] > 0 && p < 2L * minPrice) {
                cands[idx][0] = p;
                cands[idx][1] = gain[i];
                idx++;
            }
        }
        Arrays.sort(cands, (a, b) -> Long.compare(a[0], b[0]));

        long rem = budget;
        long boosted = 0;
        long best = rem / minPrice;

        for (long[] cand : cands) {
            long p = cand[0];
            long g = cand[1];
            if (rem < p) {
                break;
            }
            long k = Math.min(g, rem / p);
            rem -= k * p;
            boosted += k;
            long total = 2L * boosted + (rem / minPrice);
            if (total > best) {
                best = total;
            }
        }

        return (int) best;
    }
}