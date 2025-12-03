package constructorchaining;

public class C extends B {

    C() {
        System.out.println("Constructor C is executing");

    }
    C(int x){
        this();
        System.out.println("Parameterized Constructor C is executing");
    }
}
