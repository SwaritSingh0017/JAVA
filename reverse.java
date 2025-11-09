public class reverse {
    public static void main(String[] args) {
        int n = 123;
        int rev=0;

        while(n>0){
            int t = n%10;
            n = n/10;
            rev = rev*10 + t;
        }
        System.out.println(rev);
    }   
}
