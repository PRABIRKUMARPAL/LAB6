public class GreetingMain {

    public static void main(String[] args) {

        Greeting g = new Greeting() {

            public void sayHello() {
                System.out.println("Hello! Welcome to Java programming.");
            }
        };

        g.sayHello();
    }
}

interface Greeting {

    void sayHello();
}
