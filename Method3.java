package CoreJavaMethodAndArguments;

public class Method3 {
    public void addValue(int a,int b) {
    	int sum=a+b;
    	System.out.println("sum:"+sum);
    }
	public static void main(String[] args) {
		Method3 obj=new Method3();
		obj.addValue(5,10);
		obj.addValue(3, 6);

	}

}
