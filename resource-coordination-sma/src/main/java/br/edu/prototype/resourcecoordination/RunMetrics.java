package br.edu.prototype.resourcecoordination;

public final class RunMetrics {
    public final String runId; public final Scenario scenario; public final CoordinationMode coordination; public final int repetition; public final long seed;
    public final int resourcesTotal, demandsTotal, demandsServed, demandsUnserved, allocationConflicts, totalDistance, rounds; public final double averageDistancePerService; public final String terminationReason;
    public RunMetrics(String runId,Scenario scenario,CoordinationMode coordination,int repetition,long seed,int resourcesTotal,int demandsTotal,int demandsServed,int demandsUnserved,int allocationConflicts,int totalDistance,int rounds,String terminationReason) {
        this.runId=runId;this.scenario=scenario;this.coordination=coordination;this.repetition=repetition;this.seed=seed;this.resourcesTotal=resourcesTotal;this.demandsTotal=demandsTotal;this.demandsServed=demandsServed;this.demandsUnserved=demandsUnserved;this.allocationConflicts=allocationConflicts;this.totalDistance=totalDistance;this.rounds=rounds;this.terminationReason=terminationReason; this.averageDistancePerService=demandsServed==0?0.0:((double)totalDistance)/demandsServed;
    }
    public String toCsv(){return runId+","+scenario+","+coordination+","+repetition+","+seed+","+resourcesTotal+","+demandsTotal+","+demandsServed+","+demandsUnserved+","+allocationConflicts+","+totalDistance+","+averageDistancePerService+","+rounds+","+terminationReason;}
    public static String header(){return "run_id,scenario,coordination,repetition,seed,resources_total,demands_total,demands_served,demands_unserved,allocation_conflicts,total_distance,average_distance_per_service,rounds,termination_reason";}
}
