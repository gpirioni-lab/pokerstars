package rl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.o1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.a1;
import pl.b;
import pl.e0;
import pl.f1;
import pl.m;
import pl.t0;
import pl.u;
import pl.u0;
import pl.x0;
import pl.y;

public abstract class b0 extends k implements t0 {

    /* renamed from: e  reason: collision with root package name */
    private boolean f46142e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f46143f;

    /* renamed from: g  reason: collision with root package name */
    private final e0 f46144g;

    /* renamed from: h  reason: collision with root package name */
    private final u0 f46145h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f46146i;

    /* renamed from: j  reason: collision with root package name */
    private final b.a f46147j;

    /* renamed from: k  reason: collision with root package name */
    private u f46148k;

    /* renamed from: l  reason: collision with root package name */
    private y f46149l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b0(@NotNull e0 e0Var, @NotNull u uVar, @NotNull u0 u0Var, @NotNull g gVar, @NotNull f fVar, boolean z10, boolean z11, boolean z12, b.a aVar, @NotNull a1 a1Var) {
        super(u0Var.b(), gVar, fVar, a1Var);
        if (e0Var == null) {
            f0(0);
        }
        if (uVar == null) {
            f0(1);
        }
        if (u0Var == null) {
            f0(2);
        }
        if (gVar == null) {
            f0(3);
        }
        if (fVar == null) {
            f0(4);
        }
        if (a1Var == null) {
            f0(5);
        }
        this.f46149l = null;
        this.f46144g = e0Var;
        this.f46148k = uVar;
        this.f46145h = u0Var;
        this.f46142e = z10;
        this.f46143f = z11;
        this.f46146i = z12;
        this.f46147j = aVar;
    }

    private static /* synthetic */ void f0(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    public boolean A0() {
        return false;
    }

    public boolean B() {
        return false;
    }

    public void B0(@NotNull Collection<? extends b> collection) {
        if (collection == null) {
            f0(16);
        }
    }

    public boolean E() {
        return this.f46142e;
    }

    public boolean E0() {
        return false;
    }

    @NotNull
    /* renamed from: H0 */
    public t0 w(m mVar, e0 e0Var, u uVar, b.a aVar, boolean z10) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    public x0 I() {
        return T().I();
    }

    @NotNull
    /* renamed from: I0 */
    public abstract t0 a();

    /* access modifiers changed from: protected */
    @NotNull
    public Collection<t0> J0(boolean z10) {
        Object obj;
        ArrayList arrayList = new ArrayList(0);
        for (u0 u0Var : T().e()) {
            if (z10) {
                obj = u0Var.d();
            } else {
                obj = u0Var.g();
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public void K0(boolean z10) {
        this.f46142e = z10;
    }

    public x0 L() {
        return T().L();
    }

    public void L0(y yVar) {
        this.f46149l = yVar;
    }

    public void M0(u uVar) {
        this.f46148k = uVar;
    }

    @NotNull
    public u0 T() {
        u0 u0Var = this.f46145h;
        if (u0Var == null) {
            f0(13);
        }
        return u0Var;
    }

    public boolean V() {
        return false;
    }

    @NotNull
    public y c(@NotNull o1 o1Var) {
        if (o1Var == null) {
            f0(7);
        }
        return this;
    }

    public boolean e0() {
        return false;
    }

    @NotNull
    public b.a getKind() {
        b.a aVar = this.f46147j;
        if (aVar == null) {
            f0(6);
        }
        return aVar;
    }

    @NotNull
    public List<f1> getTypeParameters() {
        List<f1> emptyList = Collections.emptyList();
        if (emptyList == null) {
            f0(9);
        }
        return emptyList;
    }

    @NotNull
    public u getVisibility() {
        u uVar = this.f46148k;
        if (uVar == null) {
            f0(11);
        }
        return uVar;
    }

    public boolean isExternal() {
        return this.f46143f;
    }

    public boolean isInfix() {
        return false;
    }

    public boolean isInline() {
        return this.f46146i;
    }

    public boolean isOperator() {
        return false;
    }

    public boolean isSuspend() {
        return false;
    }

    public <V> V j0(a.C0841a<V> aVar) {
        return null;
    }

    public boolean k0() {
        return false;
    }

    @NotNull
    public e0 q() {
        e0 e0Var = this.f46144g;
        if (e0Var == null) {
            f0(10);
        }
        return e0Var;
    }

    public y r0() {
        return this.f46149l;
    }

    @NotNull
    public List<x0> v0() {
        List<x0> v02 = T().v0();
        if (v02 == null) {
            f0(14);
        }
        return v02;
    }
}
