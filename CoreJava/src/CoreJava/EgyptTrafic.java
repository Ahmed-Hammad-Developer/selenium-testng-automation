package CoreJava;

public class EgyptTrafic implements InterfaceClass { // public class EgyptTrafic implements InterfaceClass,antherInterfaceClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// EgyptTrafic a = new EgyptTrafic();
		InterfaceClass a = new EgyptTrafic();
		a.green();
		a.red();
		a.flashingYellow();
		// a.walkOnSymbol(); // error 
		EgyptTrafic b = new EgyptTrafic();
		b.walkOnSymbol();
	}

	@Override
	public void green() {
		// TODO Auto-generated method stub
		System.out.println("Move Implmentation" ); 
	}

	@Override
	public void red() {
		// TODO Auto-generated method stub
		System.out.println("Stop Implmentation" ); 

	}

	@Override
	public void flashingYellow() {
		// TODO Auto-generated method stub
		System.out.println("Wait Implmentation" ); 

	}
	
	public void walkOnSymbol()
	{
		System.out.println("wlak Implmentation" ); 
	}

}
