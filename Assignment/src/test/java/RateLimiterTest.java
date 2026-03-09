import org.example.RateLimiter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class RateLimiterTest {

    @Test
    void testAllowRequestsWithinLimit() {
        RateLimiter limiter = new RateLimiter(3, 10);

        assertTrue(limiter.allowRequest("A", 1));
        assertTrue(limiter.allowRequest("A", 2));
        assertTrue(limiter.allowRequest("A", 3));
    }

    @Test
    void testBlockWhenLimitExceeded() {
        RateLimiter limiter = new RateLimiter(3, 10);

        limiter.allowRequest("A", 1);
        limiter.allowRequest("A", 2);
        limiter.allowRequest("A", 3);

        assertFalse(limiter.allowRequest("A", 5));
    }

    @Test
    void testWindowExpiration() {
        RateLimiter limiter = new RateLimiter(3, 10);

        limiter.allowRequest("A", 1);
        limiter.allowRequest("A", 2);
        limiter.allowRequest("A", 3);

        assertTrue(limiter.allowRequest("A", 12));
    }

    @Test
    void testDifferentUsers() {
        RateLimiter limiter = new RateLimiter(2, 10);

        assertTrue(limiter.allowRequest("A", 1));
        assertTrue(limiter.allowRequest("B", 1));
        assertTrue(limiter.allowRequest("A", 2));
        assertFalse(limiter.allowRequest("A", 3));
    }

}
