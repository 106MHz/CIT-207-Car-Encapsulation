public class Main {
    static class Car {
        
        // private attributes
        private String brand;
        private String model;
        private int year;
        private boolean isRunning;

		// constructor
        public Car(String brand, String model, int year) {
            this.brand = brand;
            this.model = model;
            this.year = year;
            isRunning = false;
        }

		// getters
        public String getBrand() {
        	return brand;
        }
        	
        public String getModel() {
        	return model;
        }
        
        public int getYear() {
        	return year;
        }
        
        public boolean isRunning() {
        	return isRunning;
        }
        

		// setters
        public void setBrand(String brand) {
        	this.brand = brand;
        }
        
        public void setModel(String model) {
        	this.model = model;
        }

		// if the engine starts or stopped
        public void startEngine() {
            isRunning = true;
            System.out.println("The " + brand + " " + model + " engine has started.");
        }

        public void stopEngine() {
            isRunning = false;
            System.out.println("The " + brand + " " + model + " engine has stopped.");
        }
        
        // displaying info
        public void displayInfo() {
            System.out.println("   Car info:   ");
            System.out.println("---------------");
            System.out.println("Brand: " + brand);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
            System.out.println("Engine running: " + (isRunning ? "Yes" : "No"));
        }
    }

	// main program
    public static void main(String[] args) {
        Car car = new Car("Hyundai", "Sonata", 1985);

		// displaying car info when the engine has started 
        car.displayInfo();
        car.startEngine();
        System.out.println();
        
        
        // displaying car info when the engine has stopped
        car.displayInfo();
        car.stopEngine();
        System.out.println();

		// changed car model
        car.setModel("Tucson");
        System.out.println("Car model changed to Tucson.");
        System.out.println();
        car.displayInfo();
    }
}
