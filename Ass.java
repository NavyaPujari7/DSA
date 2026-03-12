class Ass{
    void recA(int num) {
        if(num>10) {
            return;
        }
        System.out.println(num);
        recB(num+1);
    }
    void recB(int num) {
        if(num>10) {
            return;
        }
        System.out.println(num);
        recA(num+1);
    }
    public static void main(String[] args) {
        Ass ob = new Ass();
        ob.recA(1);
    }
}