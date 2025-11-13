package pl.gornik.ex4;

public class Main {
    public static void main(String[] args) {
        TrafficLight light = TrafficLight.YELLOW;
        setLight(light, 3000);
    }

    private static void setLight(TrafficLight light, int duration) {
        long stop = System.currentTimeMillis() + duration;

        while (System.currentTimeMillis() < stop) {
            System.out.println(light.getInformation());
        }

        TrafficLight newLight = switch (light) {
            case TrafficLight.RED -> TrafficLight.YELLOW;
            case TrafficLight.YELLOW -> TrafficLight.GREEN;
            case TrafficLight.GREEN -> TrafficLight.RED;
        };

        System.out.println(newLight.getInformation());
    }
}
