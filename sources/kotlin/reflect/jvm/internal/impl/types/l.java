package kotlin.reflect.jvm.internal.impl.types;

import bn.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pl.d1;
import pl.e;
import pl.f1;

public class l extends b {

    /* renamed from: d  reason: collision with root package name */
    private final e f43100d;

    /* renamed from: e  reason: collision with root package name */
    private final List<f1> f43101e;

    /* renamed from: f  reason: collision with root package name */
    private final Collection<g0> f43102f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(@NotNull e eVar, @NotNull List<? extends f1> list, @NotNull Collection<g0> collection, @NotNull n nVar) {
        super(nVar);
        if (eVar == null) {
            u(0);
        }
        if (list == null) {
            u(1);
        }
        if (collection == null) {
            u(2);
        }
        if (nVar == null) {
            u(3);
        }
        this.f43100d = eVar;
        this.f43101e = Collections.unmodifiableList(new ArrayList(list));
        this.f43102f = Collections.unmodifiableCollection(collection);
    }

    private static /* synthetic */ void u(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3)];
        switch (i10) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (!(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        throw ((i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Collection<g0> g() {
        Collection<g0> collection = this.f43102f;
        if (collection == null) {
            u(6);
        }
        return collection;
    }

    @NotNull
    public List<f1> getParameters() {
        List<f1> list = this.f43101e;
        if (list == null) {
            u(4);
        }
        return list;
    }

    public boolean o() {
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public d1 p() {
        d1.a aVar = d1.a.f45494a;
        if (aVar == null) {
            u(7);
        }
        return aVar;
    }

    public String toString() {
        return pm.e.m(this.f43100d).b();
    }

    @NotNull
    /* renamed from: v */
    public e n() {
        e eVar = this.f43100d;
        if (eVar == null) {
            u(5);
        }
        return eVar;
    }
}
