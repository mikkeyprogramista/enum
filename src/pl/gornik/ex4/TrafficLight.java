package pl.gornik.ex4;

public enum TrafficLight {
    RED ("STOP"),
    YELLOW ("WAIT"),
    GREEN ("GO");

    private final String information;

    TrafficLight(String information) {
        this.information = information;
    }

    public String getInformation() {
        return information;
    }
}
