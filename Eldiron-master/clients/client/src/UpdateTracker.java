// Java equivalent of misc.rs
package eldiron;

import java.time.Instant;
import java.time.Duration;

public class UpdateTracker {
    private Instant nextRedrawUpdate;
    private Instant nextTickUpdate;

    public UpdateTracker() {
        Instant now = Instant.now();
        this.nextRedrawUpdate = now;
        this.nextTickUpdate = now;
    }

    public boolean[] update(long redrawMs, long tickMs) {
        boolean redrawUpdate = false;
        boolean tickUpdate = false;
        Instant now = Instant.now();
        Duration redrawPeriod = Duration.ofMillis(Math.max(redrawMs, 1));
        Duration tickPeriod = Duration.ofMillis(Math.max(tickMs, 1));

        if (!now.isBefore(nextRedrawUpdate)) {
            redrawUpdate = true;
            while (!nextRedrawUpdate.isAfter(now)) {
                nextRedrawUpdate = nextRedrawUpdate.plus(redrawPeriod);
            }
        }

        if (!now.isBefore(nextTickUpdate)) {
            tickUpdate = true;
            while (!nextTickUpdate.isAfter(now)) {
                nextTickUpdate = nextTickUpdate.plus(tickPeriod);
            }
        }

        return new boolean[] { redrawUpdate, tickUpdate };
    }
}