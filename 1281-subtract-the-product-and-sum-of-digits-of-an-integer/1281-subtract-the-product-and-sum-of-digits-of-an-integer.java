class Solution {
    public int subtractProductAndSum(int n) {
        return Product(n) - Sum(n);
    }

    private int Product(int n) {
        if (n < 10) {
            return n;
        }
        return (n % 10) * Product(n / 10);
    }

    private int Sum(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + Sum(n / 10);
    }
}