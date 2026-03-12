class Code {
    void rec(int num){
        if(num>10){
            return;
        }
        System.out.println(num);
        rec(num+1);
    }
    public static void main(String[] args) {
        Code ob = new Code();
        ob.rec(1);
    }
}