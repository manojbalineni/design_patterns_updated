package creational.singleton;

public class DemoMultiThread {

    public static void main(String[] args) {
        System.out.println("If you see the same value, then singleton was reused (yay!)" + "\n" +
                "If you see different values, then 2 singletons were created (booo!!)" + "\n\n" +
                "RESULT:" + "\n");
        Thread threadManoj = new Thread(() -> {
            Singleton singleton = Singleton.getInstance("MANOJ");
            System.out.println(singleton.value);
        });
        Thread threadSwapna = new Thread(() -> {
            Singleton singleton = Singleton.getInstance("SWAPNA");
            System.out.println(singleton.value);
        });
        threadManoj.start();
        threadSwapna.start();
    }

}
