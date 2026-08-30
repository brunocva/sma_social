package br.edu.prototype.resourcecoordination;
import java.util.*;

public final class RecursoAgent {
    private final Recurso resource; private final Random random;
    public RecursoAgent(Recurso resource, long decisionSeed) { this.resource=resource; this.random=new Random(decisionSeed); }
    public Recurso getResource(){return resource;}
    /** Receives the same pending-demand snapshot as every free resource in this decision cycle. */
    public FipaAclMessage<PropostaAtendimento> propor(List<Demanda> pending, GrafoRegioes graph) {
        if(!resource.isAvailable() || pending.isEmpty()) return null;
        int best=Integer.MAX_VALUE; List<Demanda> choices=new ArrayList<Demanda>();
        for(Demanda d:pending) { int cost=graph.menorCusto(resource.getLocation(),d.getNode()); if(cost<best){best=cost;choices.clear();choices.add(d);} else if(cost==best) choices.add(d); }
        Demanda selected=choices.get(random.nextInt(choices.size()));
        return new FipaAclMessage<PropostaAtendimento>(FipaAclMessage.Performative.PROPOSE, resource.getId(), "AmbienteAgent", new PropostaAtendimento(resource,selected,best));
    }
}
