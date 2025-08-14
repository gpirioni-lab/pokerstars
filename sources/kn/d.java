package kn;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import wk.a;
import wk.b;

public enum d {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);
    
    @NotNull
    private final TimeUnit timeUnit;

    static {
        d[] $values;
        $ENTRIES = b.a($values);
    }

    private d(TimeUnit timeUnit2) {
        this.timeUnit = timeUnit2;
    }

    @NotNull
    public static a<d> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final TimeUnit getTimeUnit$kotlin_stdlib() {
        return this.timeUnit;
    }
}
