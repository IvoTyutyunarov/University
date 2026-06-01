package strategy;

public class RunAndSkipStrategy implements ArrivalStrategy {
    @Override
    public void arrive() {
        System.out.println("пристига с тичане и подскачане.");
    }
}
