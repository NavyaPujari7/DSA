class exa{
    int rec(int num) {
        if(num<=1){
            return num;
        }
        return rec(num-1)+rec(num-2);
    }
    public static void main(String[] args) {
        exa ob = new exa();
        for(int i=0;i<10;i++)
            System.out.println(ob.rec(i));
    }
} 