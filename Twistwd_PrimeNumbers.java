public class Twisted_PrimeNumber {
public static String checktwistedprime(int num){
       int rev=0;
		while(num>0) {
			rev=rev*10+num%10;
			num/=10;
			if(num==0) {
				int i=2;
				for(;i<rev;i++) {                		
					if(rev%i==0)
						break;
				}
				return(i==rev?"Prime":"Not a prime");
			}
			
		}
		return " ";
}
	public static void main(String[] args) {
		int num=73;
		String twisted=checktwistedprime(num);
		System.out.println(twisted);

	}

}
