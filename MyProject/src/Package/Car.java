package Package;

public class Car extends Vehicle {
	
	public void start()
	{
		System.out.println("Car is started");
	}

	public static void main(String[] args) {
		Car c = new Car();
		c.start();
		c.stop();
		System.out.println();
		Vehicle v = new Vehicle();
		v.start();
		v.stop();

	}

}
