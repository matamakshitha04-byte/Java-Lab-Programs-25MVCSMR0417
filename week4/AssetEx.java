package week4;

class Rajkumar{
    int asset(){
        return 500000;
    }

}

class Viha extends Rajkumar{
    int asset(){
        return 600000;
    }
}

public class AssetEx {
    public static void main(String[] args) {

        Rajkumar obj = new Rajkumar();
        System.out.println(obj.asset());

        Viha obj1 = new Viha();
        System.out.println(obj1.asset());

    }
}
