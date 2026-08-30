package br.edu.prototype.resourcecoordination;
import java.util.*;

/** Uses the specified simple greedy allocation; it does not claim optimality. */
public final class CoordenadorAgent {
    public List<FipaAclMessage<PropostaAtendimento>> alocar(List<RecursoAgent> agents, List<Demanda> pending, GrafoRegioes graph) {
        List<RecursoAgent> resources=new ArrayList<RecursoAgent>(); for(RecursoAgent a:agents) if(a.getResource().isAvailable()) resources.add(a);
        List<Demanda> demands=new ArrayList<Demanda>(pending); List<FipaAclMessage<PropostaAtendimento>> allocations=new ArrayList<FipaAclMessage<PropostaAtendimento>>();
        while(!resources.isEmpty() && !demands.isEmpty()) {
            RecursoAgent chosenResource=null; Demanda chosenDemand=null; int best=Integer.MAX_VALUE;
            for(RecursoAgent agent:resources) for(Demanda demand:demands) { int cost=graph.menorCusto(agent.getResource().getLocation(),demand.getNode());
                if(cost<best || (cost==best && tieBefore(agent,demand,chosenResource,chosenDemand))) { best=cost; chosenResource=agent; chosenDemand=demand; }
            }
            allocations.add(new FipaAclMessage<PropostaAtendimento>(FipaAclMessage.Performative.INFORM,"CoordenadorAgent","AmbienteAgent",new PropostaAtendimento(chosenResource.getResource(),chosenDemand,best)));
            resources.remove(chosenResource); demands.remove(chosenDemand);
        }
        return allocations;
    }
    private boolean tieBefore(RecursoAgent resource, Demanda demand, RecursoAgent priorResource, Demanda priorDemand) {
        if(priorResource==null) return true; int r=resource.getResource().getId().compareTo(priorResource.getResource().getId()); return r<0 || (r==0 && demand.getId().compareTo(priorDemand.getId())<0);
    }
}
