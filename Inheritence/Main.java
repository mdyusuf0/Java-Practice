class Parent {
    void display() {
        System.out.println("Md Tabrez Alam");
    }
}

class Child extends Parent {
   
    void display() {
        System.out.println("Md Yusuf");
    }
}

public class Main{
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.display();
		Child childobj = (Child) obj;
		childobj.display();
    }
}
