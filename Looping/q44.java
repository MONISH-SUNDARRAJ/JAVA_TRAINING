class q44 {
    public static void main(String[] args) {
        int n = 2468;
        boolean even = false, odd = false;

        while (n > 0) {
            int d = n % 10;
            if (d % 2 == 0) even = true;
            else odd = true;
            n /= 10;
        }

        if (even && odd) System.out.println("Mixed");
        else if (even) System.out.println("All Even");
        else System.out.println("All Odd");
    }
}
