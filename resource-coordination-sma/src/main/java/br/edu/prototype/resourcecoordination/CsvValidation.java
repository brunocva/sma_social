package br.edu.prototype.resourcecoordination;
import java.io.IOException; import java.nio.charset.StandardCharsets; import java.nio.file.*; import java.util.*;
/** Read-only validation; unexpected result values are reported, never removed. */
public final class CsvValidation {
    private CsvValidation(){}
    public static String validate(Path csv) throws IOException {
        List<String> rows=Files.readAllLines(csv,StandardCharsets.UTF_8); Map<String,Integer> scenario=new TreeMap<String,Integer>(),mode=new TreeMap<String,Integer>(),pair=new TreeMap<String,Integer>(); Set<String> ids=new HashSet<String>(), seeds=new TreeSet<String>(); int duplicates=0, missing=0, unserved=0,max=0,coordConflicts=0,noCoordConflicts=0,negative=0; double distance=0; int rounds=0;
        for(int i=1;i<rows.size();i++){String[] c=rows.get(i).split(",",-1);if(c.length!=14){missing++;continue;}for(String x:c)if(x.trim().isEmpty())missing++;if(!ids.add(c[0]))duplicates++;scenario.put(c[1],scenario.getOrDefault(c[1],0)+1);mode.put(c[2],mode.getOrDefault(c[2],0)+1);String k=c[1]+"/"+c[2];pair.put(k,pair.getOrDefault(k,0)+1);seeds.add(c[4]);int uns=Integer.parseInt(c[8]),con=Integer.parseInt(c[9]),dist=Integer.parseInt(c[10]),round=Integer.parseInt(c[12]);unserved+=uns;distance+=dist;rounds+=round;if("MAX_ROUNDS_REACHED".equals(c[13]))max++;if("COM_COORDENACAO".equals(c[2]))coordConflicts+=con;else noCoordConflicts+=con;if(uns<0||con<0||dist<0||round<0||Double.parseDouble(c[11])<0)negative++;}
        int data=rows.size()-1; return "CSV validation\nlines (including header): "+rows.size()+"\ndata rows: "+data+"\nby scenario: "+scenario+"\nby coordination: "+mode+"\nby scenario/coordination: "+pair+"\nseeds: "+seeds+"\nduplicate run_ids: "+duplicates+"\nmissing values: "+missing+"\nunserved demands: "+unserved+"\nMAX_ROUNDS_REACHED: "+max+"\nconflicts COM_COORDENACAO: "+coordConflicts+"\nconflicts SEM_COORDENACAO: "+noCoordConflicts+"\nimpossible negative values: "+negative+"\nmean total distance: "+(data==0?0:distance/data)+"\nmean rounds: "+(data==0?0:((double)rounds/data));
    }
}
