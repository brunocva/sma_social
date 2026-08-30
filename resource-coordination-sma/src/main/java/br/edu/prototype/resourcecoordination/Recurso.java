package br.edu.prototype.resourcecoordination;

public final class Recurso {
    private final String id;
    private String location;
    private boolean available = true;
    private int totalDistance;
    private int services;
    public Recurso(String id, String location) { this.id = id; this.location = location; }
    public String getId() { return id; }
    public String getLocation() { return location; }
    public boolean isAvailable() { return available; }
    public int getTotalDistance() { return totalDistance; }
    public int getServices() { return services; }
    public void attend(Demanda demand, int cost) {
        if (!available || cost < 0) throw new IllegalStateException("Invalid resource assignment");
        available = false; demand.assign(); totalDistance += cost; location = demand.getNode(); services++; demand.serve();
    }
    public void becomeAvailable() { available = true; }
}
