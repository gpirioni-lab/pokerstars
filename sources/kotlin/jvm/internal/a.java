package kotlin.jvm.internal;

import java.io.Serializable;

public class a implements n, Serializable {
    private final int arity;
    private final int flags;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    /* access modifiers changed from: protected */
    public final Object receiver;
    private final String signature;

    public a(int i10, Object obj, Class cls, String str, String str2, int i11) {
        boolean z10;
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        if ((i11 & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.isTopLevel = z10;
        this.arity = i10;
        this.flags = i11 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.isTopLevel != aVar.isTopLevel || this.arity != aVar.arity || this.flags != aVar.flags || !Intrinsics.a(this.receiver, aVar.receiver) || !Intrinsics.a(this.owner, aVar.owner) || !this.name.equals(aVar.name) || !this.signature.equals(aVar.signature)) {
            return false;
        }
        return true;
    }

    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        int i10;
        int i11;
        Object obj = this.receiver;
        int i12 = 0;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = i10 * 31;
        Class cls = this.owner;
        if (cls != null) {
            i12 = cls.hashCode();
        }
        int hashCode = (((((i13 + i12) * 31) + this.name.hashCode()) * 31) + this.signature.hashCode()) * 31;
        if (this.isTopLevel) {
            i11 = 1231;
        } else {
            i11 = 1237;
        }
        return ((((hashCode + i11) * 31) + this.arity) * 31) + this.flags;
    }

    public String toString() {
        return n0.l(this);
    }
}
