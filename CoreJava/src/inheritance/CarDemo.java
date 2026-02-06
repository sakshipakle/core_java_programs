package inheritance;

class Vehicle
{
    public void brand()
    {
        System.out.println("Vehicle Brand: Honda");
    }
}

class CarDemo extends Vehicle
{
    public void drive()
    {
        System.out.println("Car is driving");
    }

    public static void main(String[] args) {
        CarDemo c = new CarDemo();
        c.brand();
        c.drive();
    }
}