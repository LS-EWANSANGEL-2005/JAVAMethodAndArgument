package CoreJavaMethodAndArguments;
import java.util.Scanner;
public class ReverseMethod {
      public int reversenumber(int n) {
    	  int rev=0;
    	  while(n>0) {
    		  int rem=n%10;
    		  rev=rev*10+rem;
    		  n=n/10;
    		  }
    	  return rev;
    	  }
	public static void main(String[] args) {
		/*....Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int result=obj.reversenumber(num);
		System.out.println(result);..*/
        ReverseMethod obj=new ReverseMethod();
        System.out.println("Reverse the 1234:"+obj.reversenumber(1234));
        System.out.println("Reverse the 5678:"+obj.reversenumber(5678));
	}

}
