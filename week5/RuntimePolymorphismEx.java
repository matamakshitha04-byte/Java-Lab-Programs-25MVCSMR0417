package week5;

class Raj {
    void laddu() {
        System.out.println("Dad won");
    }

}

class Viha extends Raj {
    void laddu() {
        System.out.println("viha won");
    }

    void jumka() {
        System.out.println("lakme jumka");
    }
}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {
//        Raj obj1 = new Raj();
        Viha obj2 = new Viha();
        Raj obj = new Viha();
        obj.laddu();
        obj2.jumka();

    }
}
/*
Raj obj    =   new Viha();
reference      actual obj
 */