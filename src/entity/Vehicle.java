package entity;

public abstract class Vehicle {
    protected String id;
    protected boolean isPriority;

    public Vehicle(String id, boolean isPriority) {
        this.id = id;
        this.isPriority = isPriority;
    }

    public String getId() {
        return id;
    }

    public boolean isPriority() {
        return isPriority;
    }
}