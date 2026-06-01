package strategy;

public class SleepInBusStrategy implements ArrivalStrategy {
    @Override
    public void arrive() {
        System.out.println("пристига след спане в автобуса.");
    }
}
