package advent2026;

import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import utils.AdventInputReader;

public class Day1 {
    static final String FILENAME = "2026input/day1.txt";
    static final List<String> containerData = new AdventInputReader().getStringStream(FILENAME).collect(Collectors.toList());
    static final HashMap<Integer, Integer> containers = new HashMap<Integer, Integer>();

    public static void main(String[] args) {
    	containerData.stream().forEach(containerId -> processContainerIds(containerId));
        System.out.println("Answer to 1a is: " + solveAdvent1a(containerData));
        System.out.println("Answer to 1b is: " + solveAdvent1b(containerData));
    }
    
    private static void processContainerIds(String containerId) {
		int id = Integer.parseInt(containerId);
		if (containers.containsKey(id)) {
			containers.put(id, containers.get(id).intValue() + 1);
		}else {
			containers.put(id, 1);
		}
		
	}
    
    private static int solveAdvent1a(List<String> data) {
    	// get the ids of 3 containers with the most items into a set
    	Set<Integer> three_ids = containers.entrySet().stream().sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue())).limit(3).map(e -> e.getKey()).collect(Collectors.toSet());
    	
    	// multiply the ids of the 3 containers with the most items
    	return three_ids.stream().mapToInt(id -> id).reduce(1, (a, b) -> a * b);
    	
    }

    private static long solveAdvent1b(List<String> data) {
    	// get the ids of 3 containers with the least items into a set
    	Set<Integer> three_ids = containers.entrySet().stream().sorted((e1, e2) -> e1.getValue().compareTo(e2.getValue())).limit(3).map(e -> e.getKey()).collect(Collectors.toSet());
    	// multiply the ids of the 3 containers with the least items
    	return three_ids.stream().mapToInt(id -> id).reduce(1, (a, b) -> a * b);
    }
}