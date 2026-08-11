package CoreJavaMethodAndArguments;

public class WithRetunAndWithArguments {
        public int addValues(int a,int b) {
        	int sum=a+b;
        	return sum;
        }
        public static void main(String[]args) {
        	WithRetunAndWithArguments obj= new WithRetunAndWithArguments();
        	int res=obj.addValues(8, 5);
        	System.out.println(res);
        }

}
