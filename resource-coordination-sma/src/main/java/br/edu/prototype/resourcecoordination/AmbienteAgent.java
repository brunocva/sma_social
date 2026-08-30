package br.edu.prototype.resourcecoordination;
import java.util.*;

/** A round is one allocation/decision cycle, not physical travel time. Assigned demands are served immediately; resources return in the following round. */
public final class AmbienteAgent {
    public static final int MAX_ROUNDS=100;
    private final GrafoRegioes graph; private final List<Demanda> demands; private final List<RecursoAgent> agents; private final Random resolutionRandom;
    private int conflicts;
    public AmbienteAgent(GrafoRegioes graph,List<Demanda> demands,List<RecursoAgent> agents,long seed){this.graph=graph;this.demands=demands;this.agents=agents;this.resolutionRandom=new Random(seed ^ 0x9E3779B97F4A7C15L);}
    public RunMetrics executar(String runId,Scenario scenario,CoordinationMode mode,int repetition,long seed) {
        int rounds=0; CoordenadorAgent coordinator=new CoordenadorAgent();
        while(hasPending() && rounds<MAX_ROUNDS) { rounds++; for(RecursoAgent a:agents) a.getResource().becomeAvailable(); List<Demanda> snapshot=pending(); List<PropostaAtendimento> selected=new ArrayList<PropostaAtendimento>();
            if(mode==CoordinationMode.SEM_COORDENACAO) { Map<String,List<PropostaAtendimento>> byDemand=new TreeMap<String,List<PropostaAtendimento>>();
                for(RecursoAgent a:agents) { FipaAclMessage<PropostaAtendimento> m=a.propor(snapshot,graph); if(m!=null) byDemand.computeIfAbsent(m.getContent().getDemand().getId(), k -> new ArrayList<PropostaAtendimento>()).add(m.getContent()); }
                for(List<PropostaAtendimento> proposals:byDemand.values()){ if(proposals.size()>1) conflicts+=proposals.size()-1; selected.add(selectWinner(proposals)); }
            } else { for(FipaAclMessage<PropostaAtendimento> message: coordinator.alocar(agents,snapshot,graph)) selected.add(message.getContent()); }
            for(PropostaAtendimento p:selected) p.getResource().attend(p.getDemand(),p.getCost());
        }
        String reason=hasPending()?"MAX_ROUNDS_REACHED":"ALL_DEMANDS_SERVED";
        return new ObservadorAgent().finalizar(runId,scenario,mode,repetition,seed,agents,demands,conflicts,rounds,reason);
    }
    private PropostaAtendimento selectWinner(List<PropostaAtendimento> proposals) { int best=Integer.MAX_VALUE; List<PropostaAtendimento> ties=new ArrayList<PropostaAtendimento>(); for(PropostaAtendimento p:proposals){if(p.getCost()<best){best=p.getCost();ties.clear();ties.add(p);}else if(p.getCost()==best)ties.add(p);} return ties.get(resolutionRandom.nextInt(ties.size())); }
    private boolean hasPending(){for(Demanda d:demands)if(d.getStatus()==DemandStatus.PENDENTE)return true;return false;}
    private List<Demanda> pending(){List<Demanda> r=new ArrayList<Demanda>();for(Demanda d:demands)if(d.getStatus()==DemandStatus.PENDENTE)r.add(d);return r;}
    public int getConflicts(){return conflicts;}
}
