class q42 {
    public static void main(String[] args) {
        int n = 5834, max = 0;
        while (n > 0) {
            int d = n % 10;
            if (d > max) max = d;
            n /= 10;
        }
        System.out.println(max);
    }
}
