public class GaraAuto {
    public static void main(String[] args) throws InterruptedException {
        Giudice giudice = new Giudice();

        Thread t1 = new Thread(new Auto("Ferrari", 60, 500, giudice));
        Thread t2 = new Thread(new Auto("Lamborghini", 55, 500, giudice));
        Thread t3 = new Thread(new Auto("Porsche", 50, 500, giudice));

        t1.start();
        t2.start();
        t3.start();

        // piccolo ritardo prima di dare il via
        Thread.sleep(1000);
        giudice.daiIlVia();

        // aspetta che i thread terminino
        t1.join();
        t2.join();
        t3.join();

        giudice.stampaClassifica();
    }
}
