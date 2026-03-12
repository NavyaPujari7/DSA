class first {
    int rec(int num) {
        if(num==1) {
            return 1;
        }
        return num+rec(num-1);
    }
    public static void main(String[] args) {
        first ob = new first();
        System.out.println(ob.rec(10));
    }
}