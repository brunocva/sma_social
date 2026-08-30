package br.edu.prototype.resourcecoordination;

import java.util.Arrays;
import java.util.List;

public enum Scenario {
    NORMAL(8, Arrays.asList("A", "D", "G", "J"), false),
    ALTA_DEMANDA(14, Arrays.asList("A", "D", "G", "J"), false),
    RECURSOS_CONCENTRADOS(8, Arrays.asList("A", "A", "B", "B"), false),
    OBSTRUCAO(8, Arrays.asList("A", "D", "G", "J"), true);

    private final int demandCount;
    private final List<String> resourceLocations;
    private final boolean blocksFg;
    Scenario(int demandCount, List<String> resourceLocations, boolean blocksFg) {
        this.demandCount = demandCount; this.resourceLocations = resourceLocations; this.blocksFg = blocksFg;
    }
    public int demandCount() { return demandCount; }
    public List<String> resourceLocations() { return resourceLocations; }
    public boolean blocksFg() { return blocksFg; }
}
