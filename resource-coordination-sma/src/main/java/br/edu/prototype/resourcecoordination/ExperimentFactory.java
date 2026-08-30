package br.edu.prototype.resourcecoordination;
import java.util.*;

public final class ExperimentFactory {
    private static final String[] NODES={"A","B","C","D","E","F","G","H","I","J"};
    private ExperimentFactory(){}
    public static long seedFor(Scenario scenario,int repetition){return 20260830L + scenario.ordinal()*1000L + repetition;}
    public static List<Demanda> createDemands(Scenario scenario,long seed){ Random r=new Random(seed); List<Demanda> result=new ArrayList<Demanda>(); for(int i=1;i<=scenario.demandCount();i++)result.add(new Demanda("D"+i,NODES[r.nextInt(NODES.length)]));return result; }
    public static List<RecursoAgent> createResourceAgents(Scenario scenario,long seed){ List<RecursoAgent> result=new ArrayList<RecursoAgent>(); for(int i=0;i<scenario.resourceLocations().size();i++){Recurso resource=new Recurso("R"+(i+1),scenario.resourceLocations().get(i));result.add(new RecursoAgent(resource,seed+31L*(i+1)));}return result; }
    public static RunMetrics run(Scenario scenario, CoordinationMode mode, int repetition) {
        long seed=seedFor(scenario,repetition); GrafoRegioes graph=GrafoRegioes.padrao(); if(scenario.blocksFg())graph.bloquearAresta("F","G");
        String runId=scenario+"-"+mode+"-R"+repetition; return new AmbienteAgent(graph,createDemands(scenario,seed),createResourceAgents(scenario,seed),seed).executar(runId,scenario,mode,repetition,seed);
    }
}
