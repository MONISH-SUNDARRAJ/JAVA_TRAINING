class q46 {
    public static void main(String[] args) {
        int n = 102030, res = 0, p = 1;

        while (n > 0) {
            int d = n % 10;
            if (d != 0) {
                res += d * p;
                p *= 10;
            }
            n /= 10;
        }
        System.out.println(res);
    }
}
