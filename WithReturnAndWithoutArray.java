package CoreJava;

public class WithReturnAndWithoutArray {
    public int addValue() {
    	int a=5;
    	int b=8;
    	int sum=a+b;
    	return sum;	
    }
	public static void main(String[] args) {
		WithReturnAndWithoutArray obj=new WithReturnAndWithoutArray();
		int res=obj.addValue();
		System.out.println("res:"+res);
	}

}
