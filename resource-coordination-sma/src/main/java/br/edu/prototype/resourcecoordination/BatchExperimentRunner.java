package br.edu.prototype.resourcecoordination;
import java.nio.file.*; import java.util.*;
/** Runs the requested 4 x 2 x N battery. No GUI, external APIs, maps or database are used. */
public final class BatchExperimentRunner {
    public static int expectedRuns(int repetitions) { return Scenario.values().length * CoordinationMode.values().length * repetitions; }
    public static void main(String[] args) throws Exception { int repetitions=args.length>0?Integer.parseInt(args[0]):10; Path output=args.length>1?Paths.get(args[1]):Paths.get("resultados-recursos.csv"); List<RunMetrics> results=new ArrayList<RunMetrics>();int errors=0;
        for(Scenario scenario:Scenario.values())for(CoordinationMode mode:CoordinationMode.values())for(int repetition=1;repetition<=repetitions;repetition++){try{results.add(ExperimentFactory.run(scenario,mode,repetition));}catch(RuntimeException e){errors++;System.err.println("Run failed: "+scenario+" "+mode+" "+repetition+": "+e.getMessage());}}
        CsvResultsWriter.write(output,results); int expected=expectedRuns(repetitions); int completed=0;for(RunMetrics m:results)if("ALL_DEMANDS_SERVED".equals(m.terminationReason))completed++;System.out.println("Expected runs: "+expected+"\nExecuted: "+results.size()+"\nCompleted correctly: "+completed+"\nErrors: "+errors+"\nCSV: "+output.toAbsolutePath());System.out.println(CsvValidation.validate(output));
    }
}
