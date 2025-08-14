package o2;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import bl.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<f<?>> f13162a = new ArrayList();

    public final <T extends u0> void a(@NotNull d<T> dVar, @NotNull Function1<? super a, ? extends T> function1) {
        this.f13162a.add(new f(a.b(dVar), function1));
    }

    @NotNull
    public final x0.b b() {
        f[] fVarArr = (f[]) this.f13162a.toArray(new f[0]);
        return new b((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
