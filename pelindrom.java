public class pelindrom {
    public static void main(String[] args) {
        int n = 11211;
        int temp = n;
        int rev = 0;
        while(temp>0){
            int t = temp%10;
            temp = temp/10;
            rev = rev*10+t;
        }

        System.out.println(rev);

        if(n==rev){
            System.out.println("PELINDROM");
        }
        else{
            System.out.println("NOT PELINDROM");
        }
    }
    
}
