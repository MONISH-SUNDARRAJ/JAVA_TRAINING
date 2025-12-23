class q47 {
    public static void main(String[] args) {
        int n = 123, sq = 0, cu = 0;

        while (n > 0) {
            int d = n % 10;
            sq += d * d;
            cu += d * d * d;
            n /= 10;
        }
        System.out.println(sq + " " + cu);
    }
}
