class BusReservation {

    boolean seatAvailable = true;

    // Without synchronization
    void bookSeat(String name) {

        if (seatAvailable) {

            System.out.println(name + " is trying to book the seat");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            seatAvailable = false;

            System.out.println(name + " successfully booked the seat");

        } else {
            System.out.println(name + " failed! Seat already booked");
        }
    }

    // With synchronization
    synchronized void bookSeatSync(String name) {

        if (seatAvailable) {

            System.out.println(name + " is trying to book the seat");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            seatAvailable = false;

            System.out.println(name + " successfully booked the seat");

        } else {
            System.out.println(name + " failed! Seat already booked");
        }
    }
}

class User extends Thread {

    BusReservation bus;
    String userName;
    boolean sync;

    User(BusReservation bus, String name, boolean sync) {
        this.bus = bus;
        this.userName = name;
        this.sync = sync;
    }

    public void run() {

        if (sync) {
            bus.bookSeatSync(userName);
        } else {
            bus.bookSeat(userName);
        }
    }
}

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("Dhruv Prakash - 1BM25CS114");

        BusReservation bus = new BusReservation();

        System.out.println("WITHOUT SYNCHRONIZATION");

        User u1 = new User(bus, "User 1", false);
        User u2 = new User(bus, "User 2", false);

        u1.start();
        u2.start();

        u1.join();
        u2.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        bus.seatAvailable = true;

        User u3 = new User(bus, "User 3", true);
        User u4 = new User(bus, "User 4", true);

        u3.start();
        u4.start();

        u3.join();
        u4.join();
    }
}
