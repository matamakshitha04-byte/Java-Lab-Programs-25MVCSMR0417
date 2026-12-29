package week5;

class Sherni{

    void eatingGame(){
        System.out.println("Sherni won");
    }
}

class PuliBidda extends Sherni{
    void eatingGame(){
        System.out.println("Pulibidda won");
    }

}

class PuliChinnaBidda extends PuliBidda{
    void eatingGame(){
        System.out.println("PuliChinnabidda won");
    }

    void ludoGame(){
        System.out.println("PuliChinnabidda ludo won");
    }

}

public class TigerFamily {
    public static void main(String[] args) {
        Sherni obj= new PuliChinnaBidda();
        obj.eatingGame();
    }
}
