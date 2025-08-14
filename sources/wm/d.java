package wm;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.a;

public class d extends a {

    /* renamed from: c  reason: collision with root package name */
    private final a f46701c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(@NotNull a aVar, @NotNull g0 g0Var, g gVar) {
        super(g0Var, gVar);
        if (aVar == null) {
            c(0);
        }
        if (g0Var == null) {
            c(1);
        }
        this.f46701c = aVar;
    }

    private static /* synthetic */ void c(int i10) {
        String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 != 2 ? 3 : 2)];
        if (i10 == 1) {
            objArr[0] = "receiverType";
        } else if (i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else if (i10 != 3) {
            objArr[0] = "callableDescriptor";
        } else {
            objArr[0] = "newType";
        }
        if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else {
            objArr[1] = "getDeclarationDescriptor";
        }
        if (i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "replaceType";
            }
        }
        String format = String.format(str, objArr);
        throw (i10 != 2 ? new IllegalArgumentException(format) : new IllegalStateException(format));
    }

    public String toString() {
        return getType() + ": Ext {" + this.f46701c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
