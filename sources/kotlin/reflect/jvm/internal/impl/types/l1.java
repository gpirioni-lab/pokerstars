package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.g;
import org.jetbrains.annotations.NotNull;

public class l1 extends k1 {

    /* renamed from: a  reason: collision with root package name */
    private final v1 f43103a;

    /* renamed from: b  reason: collision with root package name */
    private final g0 f43104b;

    public l1(@NotNull v1 v1Var, @NotNull g0 g0Var) {
        if (v1Var == null) {
            c(0);
        }
        if (g0Var == null) {
            c(1);
        }
        this.f43103a = v1Var;
        this.f43104b = g0Var;
    }

    private static /* synthetic */ void c(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 4 || i10 == 5) ? 2 : 3)];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = SessionDescription.ATTR_TYPE;
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (!(i10 == 4 || i10 == 5)) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String format = String.format(str, objArr);
        throw ((i10 == 4 || i10 == 5) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    public boolean a() {
        return false;
    }

    @NotNull
    public v1 b() {
        v1 v1Var = this.f43103a;
        if (v1Var == null) {
            c(4);
        }
        return v1Var;
    }

    @NotNull
    public g0 getType() {
        g0 g0Var = this.f43104b;
        if (g0Var == null) {
            c(5);
        }
        return g0Var;
    }

    @NotNull
    public j1 m(@NotNull g gVar) {
        if (gVar == null) {
            c(6);
        }
        return new l1(this.f43103a, gVar.h(this.f43104b));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public l1(@NotNull g0 g0Var) {
        this(v1.INVARIANT, g0Var);
        if (g0Var == null) {
            c(2);
        }
    }
}
