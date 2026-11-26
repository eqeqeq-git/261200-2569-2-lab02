public class Lab02 {
    public static void main(String[] args) {
        AirPurifier a = new AirPurifier("Xiaomi Pro", "K69", "Xiaomi", 6767.0,
                Color.WHITE, new Dimension(24, 24, 52));
        AirPurifier b = new AirPurifier("Xiaomi Pro", "K70");
        AirPurifier c = new AirPurifier("Xiaomi 4 Lite", "L01");

        IO.println(a.status());
        a.setFanSpeed(2);
        a.turnOn();
        IO.println(a.status());
        a.setFanSpeed(3);
        a.setMode(Mode.SLEEP);
        IO.println(a.status());
        a.setFanSpeed(9);              // ค่าไม่ถูกต้อง
        a.setMode(Mode.AUTO);
        a.setPm25Density(120);
        IO.println(a.fanSpeed);
        a.setPm25Density(50);
        IO.println(a.fanSpeed);
        a.setPm25Density(10);
        IO.println(a.fanSpeed);
        IO.println(a.status());
        a.turnOff();
        IO.println(a.status());

        IO.println("b: " + b.status());
        IO.println("totalCount = " + AirPurifier.getTotalCount());
    }
}