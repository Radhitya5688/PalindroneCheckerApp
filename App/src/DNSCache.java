import java.util.*;

class DNSCache {

    class Entry {
        String ip;
        long expiry;

        Entry(String ip, long ttl) {
            this.ip = ip;
            this.expiry = System.currentTimeMillis() + ttl;
        }
    }

    private HashMap<String, Entry> cache = new HashMap<>();

    public void put(String domain, String ip, long ttl) {
        cache.put(domain, new Entry(ip, ttl));
    }

    public String resolve(String domain) {

        Entry entry = cache.get(domain);

        if (entry != null) {

            if (System.currentTimeMillis() < entry.expiry) {
                return "Cache HIT: " + entry.ip;
            } else {
                cache.remove(domain);
            }
        }

        return "Cache MISS";
    }

    public static void main(String[] args) throws Exception {

        DNSCache dns = new DNSCache();

        dns.put("google.com", "172.217.14.206", 5000);

        System.out.println(dns.resolve("google.com"));

        Thread.sleep(6000);

        System.out.println(dns.resolve("google.com"));
    }
}
