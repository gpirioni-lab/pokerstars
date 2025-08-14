package b1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class y0 {
    y0() {
    }

    @NonNull
    static y0 d(long j10, long j11, @NonNull b bVar) {
        boolean z10;
        boolean z11 = true;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "duration must be positive value.");
        if (j11 < 0) {
            z11 = false;
        }
        i.b(z11, "bytes must be positive value.");
        return new k(j10, j11, bVar);
    }

    @NonNull
    public abstract b a();

    public abstract long b();

    public abstract long c();
}
