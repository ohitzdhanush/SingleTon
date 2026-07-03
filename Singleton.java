public class Singleton{
	public static void main(String[] args){
	 
        A instance1 = A.getInstance();
        A instance2 = A.getInstance();

        instance1.m1();
        instance2.m1();

        System.out.println(instance1.hashCode());
        System.out.println(instance2.hashCode());
	}
}
class A
{
	private static final A instance =new A();

	private A(){
	}
	
	public static A getInstance()
	{
	 return instance;
	}
	public void m1(){
	System.out.println("m1() method is called.");
}
}