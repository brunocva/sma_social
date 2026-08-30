package br.edu.prototype.resourcecoordination;

import java.util.*;

public final class GrafoRegioes {
    private final Map<String, Map<String, Integer>> edges = new TreeMap<String, Map<String, Integer>>();
    private final Set<String> blocked = new HashSet<String>();
    public void adicionarNo(String node) { edges.putIfAbsent(node, new TreeMap<String, Integer>()); }
    public void adicionarAresta(String a, String b, int cost) {
        if (cost <= 0) throw new IllegalArgumentException("Cost must be positive");
        adicionarNo(a); adicionarNo(b); edges.get(a).put(b, cost); edges.get(b).put(a, cost);
    }
    public void bloquearAresta(String a, String b) { requireEdge(a,b); blocked.add(key(a,b)); }
    public void desbloquearAresta(String a, String b) { blocked.remove(key(a,b)); }
    public boolean estaBloqueada(String a, String b) { return blocked.contains(key(a,b)); }
    public GraphPath menorCaminho(String start, String end) {
        if (!edges.containsKey(start) || !edges.containsKey(end)) throw new IllegalArgumentException("Unknown node");
        Map<String,Integer> dist = new HashMap<String,Integer>(); Map<String,String> previous = new HashMap<String,String>();
        for(String node: edges.keySet()) dist.put(node, Integer.MAX_VALUE);
        dist.put(start, 0);
        PriorityQueue<String> queue = new PriorityQueue<String>(new Comparator<String>() { public int compare(String a, String b) { int c = Integer.compare(dist.get(a), dist.get(b)); return c != 0 ? c : a.compareTo(b); }});
        queue.add(start);
        while(!queue.isEmpty()) { String current = queue.poll(); if(current.equals(end)) break; int base = dist.get(current);
            for(Map.Entry<String,Integer> edge: edges.get(current).entrySet()) if(!estaBloqueada(current, edge.getKey())) { int candidate = base + edge.getValue(); if(candidate < dist.get(edge.getKey())) { dist.put(edge.getKey(), candidate); previous.put(edge.getKey(), current); queue.remove(edge.getKey()); queue.add(edge.getKey()); }}
        }
        if(dist.get(end) == Integer.MAX_VALUE) throw new IllegalStateException("No path available");
        List<String> nodes = new ArrayList<String>(); for(String at=end; at != null; at=previous.get(at)) nodes.add(at); Collections.reverse(nodes); return new GraphPath(dist.get(end),nodes);
    }
    public int menorCusto(String start, String end) { return menorCaminho(start,end).getCost(); }
    private void requireEdge(String a, String b) { if(!edges.containsKey(a) || !edges.get(a).containsKey(b)) throw new IllegalArgumentException("Unknown edge"); }
    private String key(String a,String b) { return a.compareTo(b) < 0 ? a+"|"+b : b+"|"+a; }
    public static GrafoRegioes padrao() {
        GrafoRegioes g=new GrafoRegioes(); String[] n={"A","B","C","D","E","F","G","H","I","J"}; for(String x:n)g.adicionarNo(x);
        g.adicionarAresta("A","B",2); g.adicionarAresta("B","C",2); g.adicionarAresta("C","D",3); g.adicionarAresta("A","E",3); g.adicionarAresta("B","F",2); g.adicionarAresta("C","G",2); g.adicionarAresta("D","H",3); g.adicionarAresta("E","F",2); g.adicionarAresta("F","G",2); g.adicionarAresta("G","H",2); g.adicionarAresta("E","I",3); g.adicionarAresta("F","I",2); g.adicionarAresta("F","J",4); g.adicionarAresta("G","J",2); g.adicionarAresta("H","J",3); g.adicionarAresta("I","J",2); return g;
    }
}
