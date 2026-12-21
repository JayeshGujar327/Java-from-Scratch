public class ConstructorChain {

    ConstructorChain()
    {
        this(100);

        System.out.println("First constructor");
    }

    ConstructorChain(int a)
    {
        System.out.println("Second constructor");
        System.out.println("Value: " + a);
    }

    public static void main(String[] args)
    {
        ConstructorChain obj = new ConstructorChain();
    }
}