class q45 {
    public static void main(String[] args) {
        int n = 1234, even = 0, odd = 0;

        while (n > 0) {
            int d = n % 10;
            if (d % 2 == 0) even += d;
            else odd += d;
            n /= 10;
        }
        System.out.println(even - odd);
    }
}
