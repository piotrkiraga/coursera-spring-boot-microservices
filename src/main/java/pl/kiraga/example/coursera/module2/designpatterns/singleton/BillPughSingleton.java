package pl.kiraga.example.coursera.module2.designpatterns.singleton;

public class BillPughSingleton {

    private BillPughSingleton() {
        System.out.println("BillPughSingleton: I'm creating the instance from my inner holder only now!");
    }

    // The inner class is not loaded into memory until someone calls the getInstance() method
    private static class SingletonHolder {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance() {
        return SingletonHolder.INSTANCE;
    }

}
