package nl;

import bn.n;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.e;
import org.jetbrains.annotations.NotNull;
import pl.y;

public final class c extends e {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f44037a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                nl.b[] r0 = nl.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                nl.b r1 = nl.b.Function     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                nl.b r1 = nl.b.SuspendFunction     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f44037a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.c.a.<clinit>():void");
        }
    }

    public c(@NotNull n nVar, @NotNull FunctionClassDescriptor functionClassDescriptor) {
        super(nVar, functionClassDescriptor);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<y> i() {
        int i10 = a.f44037a[((FunctionClassDescriptor) l()).R0().ordinal()];
        if (i10 == 1) {
            return q.e(d.E.a((FunctionClassDescriptor) l(), false));
        }
        if (i10 != 2) {
            return r.j();
        }
        return q.e(d.E.a((FunctionClassDescriptor) l(), true));
    }
}
