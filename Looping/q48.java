class q48 {
    public static void main(String[] args) {
        int n = 123;
        String[] w = {"Zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};

        String s = Integer.toString(n);
        for (int i = 0; i < s.length(); i++)
            System.out.print(w[s.charAt(i)-'0'] + " ");
    }
}
