import java.util.*;

    class UsernameChecker {

        private HashMap<String, Integer> usernameMap = new HashMap<>();
        private HashMap<String, Integer> attemptFrequency = new HashMap<>();

        // Register username
        public void register(String username, int userId) {
            usernameMap.put(username, userId);
        }

        // Check availability
        public boolean checkAvailability(String username) {
            attemptFrequency.put(username,
                    attemptFrequency.getOrDefault(username, 0) + 1);

            return !usernameMap.containsKey(username);
        }

        // Suggest alternatives
        public List<String> suggestAlternatives(String username) {

            List<String> suggestions = new ArrayList<>();

            for (int i = 1; i <= 3; i++) {
                suggestions.add(username + i);
            }

            suggestions.add(username.replace("_", "."));

            return suggestions;
        }

        // Get most attempted username
        public String getMostAttempted() {

            String result = "";
            int max = 0;

            for (String key : attemptFrequency.keySet()) {
                if (attemptFrequency.get(key) > max) {
                    max = attemptFrequency.get(key);
                    result = key;
                }
            }

            return result;
        }

        public static void main(String[] args) {

            UsernameChecker uc = new UsernameChecker();

            uc.register("john_doe", 1);

            System.out.println(uc.checkAvailability("john_doe"));
            System.out.println(uc.checkAvailability("jane_smith"));

            System.out.println(uc.suggestAlternatives("john_doe"));

            System.out.println("Most Attempted: " + uc.getMostAttempted());
        }
}
