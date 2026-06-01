package strategy;

public class TeleportStrategy implements ArrivalStrategy {
    @Override
    public void arrive() {
        System.out.println("пристига чрез телепортация.");
    }
}
