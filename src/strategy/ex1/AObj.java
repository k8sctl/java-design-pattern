package strategy.ex1;

public class AObj {

    Ainterface ainterface;

    public AObj() {
        ainterface = new AinterfaceImpl();
    }

    public void funcAA() {
        // System.out.println("AA");
        // System.out.println("AA");

        // 어떤 기능을 구현할 때, 그 책임을 다른 객체로 떠넘기는 것
        // 특정 객체의 기능을 사용하기 위해 다른 객체의 기능을 호출하는 것
        ainterface.funcA();
        ainterface.funcA();
    }
}
