public class PrimeNumCheck {
    public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=17;
		int count=0;
		
		for(int i=1;i<=n;i++) {
			if(n%2==0) { // n%i==0 OR  (n%2!=0) means thn count should not be 0
				count++;
			}
		}
		if(count==0) {
			System.out.println(n+" is  prime");
		}else {
			System.out.println(n+" is not prime");
		}
	}
}
