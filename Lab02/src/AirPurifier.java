enum Color { WHITE, BLACK, GRAY }

enum Mode { AUTO, SLEEP }

record Dimension(double width, double depth, double height) { }

public class AirPurifier {
    Color color;
    int pm25Density;
    double price;
    String model;
    String serialNo;
    Dimension dimension;
    String make;
    boolean isOn;
    int fanSpeed;           // 0-3
    Mode mode;

    static int totalCount;

    AirPurifier(String model, String serialNo, String make, double price,
                Color color, Dimension dimension) {
        this.model = model;
        this.serialNo = serialNo;
        this.make = make;
        this.price = price;
        this.color = color;
        this.dimension = dimension;
        this.isOn = false;
        this.fanSpeed = 0;
        this.mode = Mode.AUTO;
        totalCount++;
    }

    AirPurifier(String model, String serialNo) {
        this(model, serialNo, "Xiaomi", 0.0, Color.WHITE, new Dimension(0, 0, 0));
    }

    void turnOn() {
        isOn = true;
        if (fanSpeed == 0) fanSpeed = 1;
    }

    void turnOff() {
        isOn = false;
        fanSpeed = 0;
    }

    void setFanSpeed(int speed) {
        if (speed < 0 || speed > 3) {
            IO.println("fan speed must be 0-3");
            return;
        }
        if (!isOn) {
            IO.println("turn on the purifier first");
            return;
        }
        fanSpeed = speed;
    }

    void setMode(Mode mode) {
        this.mode = mode;
    }

    void setPm25Density(int value) {
        pm25Density = value;

        if (isOn && mode == Mode.AUTO) {
            fanSpeed = value > 100 ? 3 : value > 35 ? 2 : 1;
        }
    }

    String status() {
        return model + " [" + serialNo + "] on=" + isOn + " fan=" + fanSpeed
                + " mode=" + mode + " pm2.5=" + pm25Density;
    }

    static int getTotalCount() {
        return totalCount;
    }
}