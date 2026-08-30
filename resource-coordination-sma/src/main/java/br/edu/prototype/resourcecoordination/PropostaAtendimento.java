package br.edu.prototype.resourcecoordination;
public final class PropostaAtendimento {
    private final Recurso resource; private final Demanda demand; private final int cost;
    public PropostaAtendimento(Recurso resource, Demanda demand, int cost){this.resource=resource;this.demand=demand;this.cost=cost;}
    public Recurso getResource(){return resource;} public Demanda getDemand(){return demand;} public int getCost(){return cost;}
}
