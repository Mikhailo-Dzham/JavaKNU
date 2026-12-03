import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

class Dzham8_2 {
    public static void main(String[] args) throws InterruptedException {
        if (args.length != 0 && args.length != 3) {
            System.out.println("Параметри: потягів з кожного боку, час очікування і час проїзду в мс.");
            return;
        }

        int trainsPerSide = args.length == 0 ? 4 : Integer.parseInt(args[0]);
        int waitTime = args.length == 0 ? 30 : Integer.parseInt(args[1]);
        int travelTime = args.length == 0 ? 80 : Integer.parseInt(args[2]);
        if (trainsPerSide < 0 || waitTime < 0 || travelTime < 0) {
            System.out.println("Параметри мають бути невід’ємними.");
            return;
        }

        Semaphore[] tunnels = {new Semaphore(1, true), new Semaphore(1, true)};
        List<Thread> trains = new ArrayList<>();
        for (int i = 0; i < trainsPerSide; i++) {
            int preferred = i % 2;
            int id = 2 * i + 1;
            trains.add(new Thread(() -> cross(tunnels, id, "на схід", preferred, waitTime, travelTime)));
            trains.add(new Thread(() -> cross(tunnels, id + 1, "на захід", preferred, waitTime, travelTime)));
        }

        for (Thread train : trains) {
            train.start();
        }
        for (Thread train : trains) {
            train.join();
        }
        System.out.println("Усі потяги проїхали.");
    }

    static void cross(Semaphore[] tunnels, int train, String direction, int preferred,
                      int waitTime, int travelTime) {
        int tunnel = preferred;
        try {
            if (!tunnels[tunnel].tryAcquire(waitTime, TimeUnit.MILLISECONDS)) {
                tunnel = 1 - preferred;
                System.out.printf("Потяг %d перенаправлено до тунелю %d.%n", train, tunnel + 1);
                tunnels[tunnel].acquire();
            }

            try {
                System.out.printf("В’їзд: потяг %d, тунель %d, %s.%n", train, tunnel + 1, direction);
                Thread.sleep(travelTime);
                System.out.printf("Виїзд: потяг %d, тунель %d.%n", train, tunnel + 1);
            } finally {
                tunnels[tunnel].release();
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}
