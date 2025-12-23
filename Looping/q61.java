class q61 {
     public static void main(String[] a){
        int[] x={2,3,4,-1};
        int s=0;
        for(int i:x){if(i<0)
            break;
        s+=i;
    }
    System.out.print(s);
}
}
