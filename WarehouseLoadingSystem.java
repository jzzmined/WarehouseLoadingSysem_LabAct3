package LabExam;

import java.util.Scanner;
import java.util.ArrayDeque;

class Item {
	private String code;
	private String name;
	private int quantity;
	
	public Item(String code, String name, int quantity) {
		this.code = code;
		this.name = name;
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return code + " | " + name + " | " +"qty= "+ quantity;
	}
}
class Truck {
	private String plate;
	private String driver;
	
	public Truck(String plate,String driver) {
		this.plate = plate;
		this.driver = driver;
	}
	@Override
	public String toString() {
		return plate + " | " +driver;
	}
}
public class WarehouseLoadingSystem{
  private static ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
  private static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
  
  public static void  StoreItem() { Scanner scan = new Scanner(System.in);
		System.out.println("Enter Code: ");
		String code = scan.nextLine();
		
		System.out.println("Enter Name: ");
		String name = scan.nextLine();
		
		System.out.println("Enter Quantity: ");
		int quantity = scan.nextInt();
		
	 Item items = new Item(code,name,quantity);
	 warehouseStack.push(items);
	 System.out.println("Stored: " + items);
  }
  private static void ViewWarehouseStack(){
      if(warehouseStack.isEmpty()){
          System.out.println("No containers stored.");
          return;
      }
      System.out.println("\nTOP -> ");
      for (Item items : warehouseStack){
          System.out.println(items);
      }
      System.out.println("<- BOTTOM");
  }
  private static void RegisterArrivingTruck(){ Scanner scan = new Scanner(System.in);
  	System.out.println("Enter Truck Plate: ");
  	String plate = scan.nextLine();

  	System.out.println("Enter Name of the Driver: ");
  	String driverName = scan.nextLine();

  	Truck trucks = new Truck(plate,driverName);
  	truckQueue.offer(trucks);
  	System.out.println("Registered: " + trucks);
  }
  private static void ViewWaitingTruck(){
   	if(truckQueue.isEmpty()){
   	System.out.println("No containers available to load.");
   	return;
   		}
   		System.out.println("\nFRONT -> ");
   		for (Truck trucks : truckQueue){
   		System.out.println(trucks);
   		}
   		System.out.println("<- REAR");
   	}
   	private static void LoadNextTruck() {
   		if (warehouseStack.isEmpty()) {
   			System.out.println("No containers stored.");
   			return;
   }
   if (truckQueue.isEmpty()) {
       System.out.println("No containers available to load.");
       return;
   }
   Item items = warehouseStack.pop();
   Truck trucks = truckQueue.poll();

   System.out.println("Loaded: " + items + " -> " + trucks +'\n'
                    + "Remaining Containers: "  +warehouseStack.size() +"\n"
                    + "Remaining Ships Waiting: " +truckQueue.size());
   		}
   public static void main(String[] args) {
   Scanner scan = new Scanner(System.in);
   int choice = 0;
   
   do {
	   System.out.print("\n=== Warehouse Loading System === \n\n"
			   		  + "[1] Store item (push) \n"
			   		  +	"[2] View warehouse stack \n"
			   		  + "[3] Register arriving truck (enqueue) \n"
			   		  + "[4] View waiting trucks \n"
			   		  + "[5] Load next truck (pop item + poll truck) \n"
			   		  + "[0] Exit"
			   		  + "\n\nEnter Choice:");
	   				choice = scan.nextInt();
	   				scan.nextLine();
	   				
	
	   	
	   	switch(choice) {
	   	case 1: StoreItem(); break;
	   	case 2: ViewWarehouseStack(); break;
	   	case 3: RegisterArrivingTruck(); break;
	   	case 4: ViewWaitingTruck(); break;
	   	case 5: LoadNextTruck(); break;
	   	default: System.out.print("Exit Program...."); break;
	   	}
   		}while(choice != 0);
	       scan.close();
	   }
}

   
    
