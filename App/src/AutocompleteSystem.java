import java.util.*;

class AutocompleteSystem {

    HashMap<String, Integer> queryFreq = new HashMap<>();

    public void updateFrequency(String query) {

        queryFreq.put(query, queryFreq.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {

        List<String> result = new ArrayList<>();

        for (String query : queryFreq.keySet()) {

            if (query.startsWith(prefix)) {
                result.add(query);
            }
        }

        result.sort((a, b) -> queryFreq.get(b) - queryFreq.get(a));

        return result.size() > 10 ? result.subList(0, 10) : result;
    }

    public static void main(String[] args) {

        AutocompleteSystem system = new AutocompleteSystem();

        system.updateFrequency("java tutorial");
        system.updateFrequency("java script");
        system.updateFrequency("java download");

        System.out.println(system.search("jav"));
    }
}
