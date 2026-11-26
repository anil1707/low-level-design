package org.example.machineCoding.RateLimiter;

import java.util.HashMap;
import java.util.Map;

public class RateLimiter {
    private final int maxReq;
    private final long timeWindow;
    private final Map<String, User> map;
    public RateLimiter(int maxRequests, long timeWindowInMillis) {
        if (maxRequests <= 0 || timeWindowInMillis <= 0) {
            throw new IllegalArgumentException();
        }
        this.maxReq = maxRequests;
        this.timeWindow = timeWindowInMillis;
        this.map = new HashMap<>();
    }

    public boolean allowRequest(String userId, long timestamp) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("Invalid userId");
        }

        User user = map.get(userId);

//        first request from this user
        if (user == null) {
            map.put(userId, new User(timestamp));
            return true;
        }

        // Check whether current window has expired
        if (timestamp >= user.getStartTime() + timeWindow) {

            user.resetWindow(timestamp);
            return true;
        }

        // Check request limit
        if (user.getReqCount() < maxReq) {
            user.incrementRequestCount();
            return true;
        }

        return false;
    }
}
