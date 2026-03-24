import java.util.HashMap;

class RateLimiter {

    class TokenBucket {
        int tokens;
        int maxTokens;
        long lastRefillTime;

        TokenBucket(int maxTokens) {
            this.tokens = maxTokens;
            this.maxTokens = maxTokens;
            this.lastRefillTime = System.currentTimeMillis();
        }
    }

    private HashMap<String, TokenBucket> clients = new HashMap<>();
    private int LIMIT = 1000; // per hour

    public boolean checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket(LIMIT));

        TokenBucket bucket = clients.get(clientId);

        if (bucket.tokens > 0) {
            bucket.tokens--;
            System.out.println("Allowed, remaining: " + bucket.tokens);
            return true;
        } else {
            System.out.println("Denied: Rate limit exceeded");
            return false;
        }
    }

    public static void main(String[] args) {

        RateLimiter rl = new RateLimiter();

        rl.checkRateLimit("abc123");
        rl.checkRateLimit("abc123");
    }
}