class Parent {
    void function() {
        System.out.println("Parent class method");
    }
}

class Child extends Parent {
    
    void function() {
        super.function(); 
        System.out.println("Child class method");
    }
}

public class Multi_Level {
    public static void main(String[] args) {
        Child c = new Child();
        c.function();
    }
}
