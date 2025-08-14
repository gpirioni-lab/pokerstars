package we;

import androidx.annotation.VisibleForTesting;
import com.pokerstars.mf.w;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class e2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e2 f28663a = new e2();

    private e2() {
    }

    @NotNull
    public static final String b() {
        e2 e2Var = f28663a;
        w.a aVar = w.f31748c;
        String j10 = aVar.j();
        String str = "de";
        if (!Intrinsics.a(w.f31753h, str)) {
            str = q.f39874p0.c().o();
        }
        return e2Var.a(j10, str, aVar.e()).toLowerCase(Locale.ROOT);
    }

    @NotNull
    @VisibleForTesting
    public final String a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        s0 s0Var = s0.f39155a;
        return String.format("v %s-%s:%s", Arrays.copyOf(new Object[]{str, str2, str3}, 3)).toLowerCase(Locale.ROOT);
    }
}
