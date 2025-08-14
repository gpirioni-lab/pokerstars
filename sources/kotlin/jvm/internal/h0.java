package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.l;

public abstract class h0 extends f implements l {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f39134a;

    public h0() {
        this.f39134a = false;
    }

    public c compute() {
        return this.f39134a ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            if (!getOwner().equals(h0Var.getOwner()) || !getName().equals(h0Var.getName()) || !getSignature().equals(h0Var.getSignature()) || !Intrinsics.a(getBoundReceiver(), h0Var.getBoundReceiver())) {
                return false;
            }
            return true;
        } else if (obj instanceof l) {
            return obj.equals(compute());
        } else {
            return false;
        }
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    /* access modifiers changed from: protected */
    /* renamed from: j */
    public l getReflected() {
        if (!this.f39134a) {
            return (l) super.getReflected();
        }
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
    }

    public String toString() {
        c compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        boolean z10 = false;
        this.f39134a = (i10 & 2) == 2 ? true : z10;
    }
}
