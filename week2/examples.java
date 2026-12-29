package week2;
class employee{
    int salary=500000;
    int experience=5;

    void details(){
        System.out.println("employee is working");
    }

    void show(){
        System.out.println("employee's salary is "+salary+" per month");
        System.out.println("employee's work experience "+experience);
    }
}
public class examples {
    public static void main(String[] args) {

        employee obj = new employee();

        obj.show();
        obj.details();
    }
}
