package pl.kiraga.example.coursera.module2.designpatterns.singleton;

public class Main {

    public static void main(String[] args) {

        EagerSingleton eagerSingleton1 = EagerSingleton.getInstance();
        EagerSingleton eagerSingleton2 = EagerSingleton.getInstance();

        System.out.println(eagerSingleton1 == eagerSingleton2);

    }

}
