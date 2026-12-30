import net.superkat.youwereslain.DeathRules;
public class DeathTest {
    public static void main(String[] args) {
        int count = 0;
        for (int mask = 0; mask < 8; mask++) {
            if (DeathRules.needsFallback((mask&1)!=0, (mask&2)!=0, (mask&4)!=0) != (mask==0))
                throw new AssertionError("Fallback " + mask);
            count++;
        }
        for (int seconds = -1; seconds <= 101; seconds++) {
            int ticks = DeathRules.delayTicks(seconds);
            if (ticks != 20 * Math.min(100, Math.max(1, seconds))) throw new AssertionError();
            count++;
            for (int i = 0; i <= ticks; i++) {
                String expected = "T " + (int)Math.ceil(i / 20.0);
                if (!DeathRules.message("T <time>", i).equals(expected)) throw new AssertionError(i);
                count++;
            }
        }
        System.out.println("Death rules checks passed: " + count);
    }
}
