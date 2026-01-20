package Apple;

public class Mackbook_air {
		//property variables
		String brand;
		String model;
		int ram;	//in GB
		int storage;	//in GB
		double price;
		// USING METHOD DISPLAY THE LAPTOP DETAILS
		void display() {
			System.out.println("Laptop Brand : "+ brand);
			System.out.println("Laptop Model: "+ model);
			System.out.println("Laptop Ram: "+ ram);
			System.out.println("Laptop Storage : "+ storage);
			System.out.println("Laptop Price : "+ price);
		}
		public static void main(String[] args) {
			Mackbook_air M = new Mackbook_air();
			M.brand = "APPLE";
			M.model ="MACKBOOK 13";
			M.ram = 16;
			M.storage =512;
			M.price = 100000.00;
			
			
			
			
		}
		
		


}
