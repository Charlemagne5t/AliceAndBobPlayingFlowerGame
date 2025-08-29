class Solution {
    public long flowerGame(int n, int m) {
        long res = 0L;
        res += odds(m) * evens(n);
        res += odds(n) * evens(m);

        return res;
    }

    long odds(int n) {
        return (long) (n % 2 == 1 ? n / 2 + 1 : n / 2);
    }

    long evens(int n) {
        return (long) n / 2;
    }
}