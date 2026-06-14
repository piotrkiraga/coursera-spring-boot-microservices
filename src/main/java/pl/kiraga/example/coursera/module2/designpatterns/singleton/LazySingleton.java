package pl.kiraga.example.coursera.module2.designpatterns.singleton;

public class LazySingleton {

    // volatile guarantees that value changes will be immediately visible to other threads
    private static volatile LazySingleton instance;

    private LazySingleton() {
        System.out.println("LazySingleton: I'm creating the instance only now!");
    }

    public static LazySingleton getInstance() {

        // First check (no synchronization - for performance)
        if (instance == null) {

            // Synchronized block - only one thread enters
            synchronized (LazySingleton.class) {

                // Second check (inside lock)
                if (instance == null) {
                    instance = new LazySingleton();
                }
            }
        }

        return instance;

    }

    public void doSomething() {
        System.out.println("LazySingleton works fine...");
    }

}
