package br.edu.prototype.resourcecoordination;
/** Usage: IndividualRunRunner NORMAL SEM_COORDENACAO 1 */
public final class IndividualRunRunner {
    public static void main(String[] args) { if(args.length!=3)throw new IllegalArgumentException("Usage: <SCENARIO> <COORDINATION> <REPETITION>"); RunMetrics m=ExperimentFactory.run(Scenario.valueOf(args[0]),CoordinationMode.valueOf(args[1]),Integer.parseInt(args[2]));System.out.println(RunMetrics.header());System.out.println(m.toCsv()); }
}
