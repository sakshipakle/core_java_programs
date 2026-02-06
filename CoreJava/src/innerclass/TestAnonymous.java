package innerclass;

interface Greeting {
    public void sayHello();
}

public class TestAnonymous {

    public static void main(String[] args) {

        Greeting greet = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello from anonymous class");
            }
        };

        greet.sayHello();
    }
}
