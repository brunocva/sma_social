package br.edu.prototype.resourcecoordination;
import java.util.List;
public final class ObservadorAgent {
    public RunMetrics finalizar(String runId, Scenario scenario, CoordinationMode mode, int repetition, long seed, List<RecursoAgent> agents, List<Demanda> demands, int conflicts, int rounds, String reason) {
        int served=0; for(Demanda d:demands) if(d.getStatus()==DemandStatus.ATENDIDA) served++;
        int distance=0; for(RecursoAgent a:agents) distance+=a.getResource().getTotalDistance();
        return new RunMetrics(runId,scenario,mode,repetition,seed,agents.size(),demands.size(),served,demands.size()-served,conflicts,distance,rounds,reason);
    }
}
