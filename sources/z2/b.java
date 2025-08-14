package z2;

import androidx.annotation.NonNull;
import c3.j;

public abstract class b {
    public final int endVersion;
    public final int startVersion;

    public b(int i10, int i11) {
        this.startVersion = i10;
        this.endVersion = i11;
    }

    public abstract void migrate(@NonNull j jVar);
}
