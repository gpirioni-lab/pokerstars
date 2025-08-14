package kotlin.random;

import java.util.Random;
import org.jetbrains.annotations.NotNull;

public abstract class a extends c {
    public int b(int i10) {
        return d.f(h().nextInt(), i10);
    }

    public int c() {
        return h().nextInt();
    }

    public int d(int i10) {
        return h().nextInt(i10);
    }

    public long f() {
        return h().nextLong();
    }

    @NotNull
    public abstract Random h();
}
