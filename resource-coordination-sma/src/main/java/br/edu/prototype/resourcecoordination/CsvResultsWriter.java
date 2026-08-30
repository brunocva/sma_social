package br.edu.prototype.resourcecoordination;
import java.io.*; import java.nio.charset.StandardCharsets; import java.nio.file.*; import java.util.*;
public final class CsvResultsWriter {
    private CsvResultsWriter(){}
    public static void write(Path target,List<RunMetrics> metrics) throws IOException { if(target.getParent()!=null) Files.createDirectories(target.getParent()); List<String> lines=new ArrayList<String>(); lines.add(RunMetrics.header()); for(RunMetrics m:metrics)lines.add(m.toCsv()); Files.write(target,lines,StandardCharsets.UTF_8); }
}
