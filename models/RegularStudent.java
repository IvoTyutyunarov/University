package models;

import strategy.ArrivalStrategy;

public class RegularStudent implements Student {
    private String name;
    private StudentType type;
    private ArrivalStrategy arrivalStrategy;

    public RegularStudent(String name, StudentType type, ArrivalStrategy arrivalStrategy) {
        this.name = name;
        this.type = type;
        this.arrivalStrategy = arrivalStrategy;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public StudentType getType() {
        return type;
    }

    @Override
    public void arrive() {
        System.out.print(name + " ");
        arrivalStrategy.arrive();
    }

    @Override
    public void showPowers() {
        System.out.println(name + " разчита на базовите си знания.");
    }
}
