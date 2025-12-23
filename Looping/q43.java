class q43 {
    public static void main(String[] args) {
        int n = 5834, min = 9;
        while (n > 0) {
            int d = n % 10;
            if (d < min) min = d;
            n /= 10;
        }
        System.out.println(min);
    }
}