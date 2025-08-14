package xl;

import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import pl.l0;
import pl.m;
import pl.n1;
import pl.q;
import pl.r;
import pl.t;
import pl.u;
import pm.e;
import wm.g;

public class s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final u f46855a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final u f46856b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final u f46857c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Map<n1, u> f46858d = new HashMap();

    static class a extends r {
        a(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return s.d(qVar, mVar);
        }
    }

    static class b extends r {
        b(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return s.e(gVar, qVar, mVar);
        }
    }

    static class c extends r {
        c(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return s.e(gVar, qVar, mVar);
        }
    }

    static {
        a aVar = new a(sl.a.f46419c);
        f46855a = aVar;
        b bVar = new b(sl.c.f46421c);
        f46856b = bVar;
        c cVar = new c(sl.b.f46420c);
        f46857c = cVar;
        f(aVar);
        f(bVar);
        f(cVar);
    }

    private static /* synthetic */ void a(int i10) {
        String str = (i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 5 || i10 == 6) ? 2 : 3)];
        switch (i10) {
            case 1:
                objArr[0] = Constants.MessagePayloadKeys.FROM;
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i10 == 5 || i10 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i10 == 2 || i10 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i10 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (!(i10 == 5 || i10 == 6)) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String format = String.format(str, objArr);
        throw ((i10 == 5 || i10 == 6) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    /* access modifiers changed from: private */
    public static boolean d(@NotNull m mVar, @NotNull m mVar2) {
        Class<l0> cls = l0.class;
        if (mVar == null) {
            a(2);
        }
        if (mVar2 == null) {
            a(3);
        }
        l0 l0Var = (l0) e.r(mVar, cls, false);
        l0 l0Var2 = (l0) e.r(mVar2, cls, false);
        if (l0Var2 == null || l0Var == null || !l0Var.f().equals(l0Var2.f())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static boolean e(g gVar, @NotNull q qVar, @NotNull m mVar) {
        if (qVar == null) {
            a(0);
        }
        if (mVar == null) {
            a(1);
        }
        if (d(e.M(qVar), mVar)) {
            return true;
        }
        return t.f45536c.e(gVar, qVar, mVar, false);
    }

    private static void f(u uVar) {
        f46858d.put(uVar.b(), uVar);
    }

    @NotNull
    public static u g(@NotNull n1 n1Var) {
        if (n1Var == null) {
            a(4);
        }
        u uVar = f46858d.get(n1Var);
        if (uVar != null) {
            return uVar;
        }
        u j10 = t.j(n1Var);
        if (j10 == null) {
            a(5);
        }
        return j10;
    }
}
