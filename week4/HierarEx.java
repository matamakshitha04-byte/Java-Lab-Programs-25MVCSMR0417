package week4;

class Mom{
    void hair(){
        System.out.println("long hair");
    }
}


class Sister extends Mom{

}

class Brother extends Mom{
    void hair(){
        System.out.println("strong hair but short");
    }

}

public class HierarEx {
    public static void main(String[] args) {
        Sister obj = new Sister();
        obj.hair();

        Brother obj1 = new Brother();
        obj1.hair();
    }
}
