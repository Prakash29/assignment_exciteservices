package org.example;
import java.util.*;
public class RateLimiter {

    private final int limit;
    private final int windowSeconds;

    // userId -> timestamps
    private Map<String, List<Integer>> userRequestMap;

    public RateLimiter(int limit, int windowSeconds) {
        this.limit = limit;
        this.windowSeconds = windowSeconds;
        this.userRequestMap = new HashMap<>();
    }

    public boolean allowRequest(String userId, int timestampSeconds) {

        userRequestMap.putIfAbsent(userId, new ArrayList<>());
        List<Integer> timestamps = userRequestMap.get(userId);

        // Remove expired requests
        Iterator<Integer> iterator = timestamps.iterator();
        while (iterator.hasNext()) {
            int time = iterator.next();
            if (timestampSeconds - time >= windowSeconds) {
                iterator.remove();
            }
        }

        // Check request limit
        if (timestamps.size() < limit) {
            timestamps.add(timestampSeconds);
            return true;
        }

        return false;
    }
}
