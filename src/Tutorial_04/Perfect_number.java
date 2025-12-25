package Tutorial_04;

//Số hoàn hảo là tổng các ước của số đó trừ chính nó bằng nó
public class Perfect_number {
    public static void main (String [] args) {
        System.out.println("The four perfect numbers less than 10,000: ");

        for(int n = 2; n < 10000; n++) { //n là số hoàn hảo
            int count = 0;
            for (int i = 1; i < n; i++) { //i là ước
                if(n%i == 0) {
                    count += i;
                }
            }
            if(count == n) {
                System.out.println(n);
            }
        }
    }
}
