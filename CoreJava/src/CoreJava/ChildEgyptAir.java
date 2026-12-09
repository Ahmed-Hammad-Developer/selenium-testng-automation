package CoreJava;

public class ChildEgyptAir extends ParentAirCraft{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildEgyptAir c = new ChildEgyptAir();
		c.engine();
		c.safetyGuidelines();
		c.bodyColor();
		
		// ParentAirCraft p = new ParentAirCraft(); //it's not allow to instantiate that class [any abstract class] 
	}

	@Override
	public void bodyColor() {
		// TODO Auto-generated method stub
		System.out.println("Color is White" ); 

	}

}
