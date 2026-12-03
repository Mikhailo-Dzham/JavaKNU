import java.util.Objects;

class Dzham4_10 {
    public static void main(String[] args) {
        Ship[] fleet = {
            new AircraftCarrier("Оріон", 28, 24),
            new AircraftCarrier("Атлант", 30, 40)
        };

        for (Ship ship : fleet) {
            System.out.println(ship);
            System.out.println(ship.mission());
        }
    }

    interface Ship {
        String mission();
    }

    abstract static class Warship implements Ship {
        private final String name;
        private final int speed;

        Warship(String name, int speed) {
            this.name = name;
            this.speed = speed;
        }

        Warship(String name) {
            this(name, 30);
        }

        @Override
        public String toString() {
            return name + ", швидкість: " + speed + " вузлів";
        }

        @Override
        public boolean equals(Object object) {
            return object != null && getClass() == object.getClass() &&
                    speed == ((Warship) object).speed && name.equals(((Warship) object).name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, speed);
        }
    }

    static final class AircraftCarrier extends Warship {
        private final int aircraft;

        AircraftCarrier(String name, int speed, int aircraft) {
            super(name, speed);
            this.aircraft = aircraft;
        }

        AircraftCarrier(String name, int aircraft) {
            super(name);
            this.aircraft = aircraft;
        }

        @Override
        public String mission() {
            return "Авіаносець забезпечує зліт і посадку літаків.";
        }

        @Override
        public String toString() {
            return super.toString() + ", літаків: " + aircraft;
        }

        @Override
        public boolean equals(Object object) {
            return super.equals(object) && aircraft == ((AircraftCarrier) object).aircraft;
        }

        @Override
        public int hashCode() {
            return 31 * super.hashCode() + aircraft;
        }
    }
}
