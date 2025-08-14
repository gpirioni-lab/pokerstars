package ln;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;

public final class a3 extends CancellationException {

    /* renamed from: a  reason: collision with root package name */
    public final transient y1 f43716a;

    public a3(@NotNull String str, y1 y1Var) {
        super(str);
        this.f43716a = y1Var;
    }

    public a3(@NotNull String str) {
        this(str, (y1) null);
    }
}
