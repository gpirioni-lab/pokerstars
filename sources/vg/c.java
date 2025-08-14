package vg;

import androidx.annotation.NonNull;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class c implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final long f40556a;

    /* renamed from: b  reason: collision with root package name */
    public final TimeUnit f40557b;

    public c(long j10, @NonNull TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit);
        this.f40556a = j10;
        this.f40557b = timeUnit;
    }

    public long a(@NonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.f40556a, this.f40557b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (a(timeUnit) == ((c) obj).a(timeUnit)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f40556a;
        return (((int) (j10 ^ (j10 >>> 32))) * 31) + this.f40557b.hashCode();
    }

    @NonNull
    public String toString() {
        return "TimeMeasure{value=" + this.f40556a + ", unit=" + this.f40557b + '}';
    }
}
