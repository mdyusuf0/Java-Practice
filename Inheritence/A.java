class A {
    void function() {
        System.out.println("Parent class method");
    }
}

class B extends A {
    
    void function() {
        super.function(); 
        System.out.println("Child class method");
    }
}

public class Main {
    public static void main(String[] args) {
        Child c = new Child();
        c.function();
    }
}
