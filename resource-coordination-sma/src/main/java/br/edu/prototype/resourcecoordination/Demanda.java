package br.edu.prototype.resourcecoordination;

public final class Demanda {
    private final String id;
    private final String node;
    private DemandStatus status = DemandStatus.PENDENTE;
    public Demanda(String id, String node) { this.id = id; this.node = node; }
    public String getId() { return id; }
    public String getNode() { return node; }
    public DemandStatus getStatus() { return status; }
    public void assign() { if (status != DemandStatus.PENDENTE) throw new IllegalStateException("Demand is not pending: " + id); status = DemandStatus.ATRIBUIDA; }
    public void serve() { if (status != DemandStatus.ATRIBUIDA) throw new IllegalStateException("Demand cannot be served: " + id); status = DemandStatus.ATENDIDA; }
}
