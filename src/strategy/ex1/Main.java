package strategy.ex1;

public class Main {

    public static void main(String[] args) {
        Ainterface ainterface = new AinterfaceImpl();

        System.out.println("인터페이스");
        ainterface.funcA();

        System.out.println("델리게이트");
        AObj aObj = new AObj();
        aObj.funcAA();
    }
}
