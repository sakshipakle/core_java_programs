package inheritance;

class Students {
    // private data members
    private int rollNo;
    private String name;

    // setter methods
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    // getter methods
    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }
}

public class EncapsulationDemo {

    public static void main(String[] args) {

        Students s1 = new Students();

        // setting values using setters
        s1.setRollNo(1326);
        s1.setName("Sakshi");

        // getting values using getters
        System.out.println("Roll No: " + s1.getRollNo());
        System.out.println("Name: " + s1.getName());
    }
}
