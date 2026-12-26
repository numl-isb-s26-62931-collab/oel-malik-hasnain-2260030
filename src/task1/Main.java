package task1;

class Rover {
    private int roverId;
    private String name;
    private int x;
    private int y;
    private int batteryPercent;

    public Rover() {
        roverId = 0;
        name = "Unknown";
        x = 0;
        y = 0;
        batteryPercent = 100;
    }

    public Rover(int roverId, String name, int batteryPercent) {
        this.roverId = roverId;
        this.name = name;
        this.x = 0;
        this.y = 0;
        this.batteryPercent = batteryPercent;
    }

    public int getRoverId() {
        return roverId;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getBatteryPercent() {
        return batteryPercent;
    }

    public void move(int dx, int dy) {
        int units = Math.abs(dx) + Math.abs(dy);
        if (units > batteryPercent) {
            System.out.println("Error: " + name + " does not have enough battery to move "
                    + units + " units");
            return;
        }
        x += dx;
        y += dy;
        batteryPercent -= units;
    }

    public void charge(int amount) {
        batteryPercent = batteryPercent + amount;
        if (batteryPercent > 100) {
            batteryPercent = 100;
        }
    }

    @Override
    public String toString() {
        return "Rover[id=" + roverId + ", name=" + name + ", position=(" + x + "," + y
                + "), battery=" + batteryPercent + "%]";
    }
}

public class Main {
    public static void main(String[] args) {
        Rover[] rovers = new Rover[3];
        rovers[0] = new Rover(1, "Scout-1", 100);
        rovers[1] = new Rover(2, "Scout-2", 5);
        rovers[2] = new Rover(3, "Scout-3", 100);

        rovers[0].move(3, 4);
        rovers[1].move(6, 4);
        rovers[2].move(-6, 8);

        for (Rover rover : rovers) {
            System.out.println(rover);
        }

        Rover farthest = rovers[0];
        double maxDistance = 0;
        for (int i = 0; i < rovers.length; i++) {
            int x = rovers[i].getX();
            int y = rovers[i].getY();
            double distance = Math.sqrt(x * x + y * y);
            if (distance > maxDistance) {
                maxDistance = distance;
                farthest = rovers[i];
            }
        }
        System.out.println("Farthest from base: " + farthest.getName());
    }
}
