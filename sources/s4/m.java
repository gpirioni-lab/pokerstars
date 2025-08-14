package s4;

import androidx.annotation.Nullable;
import l4.j0;
import l4.k;
import n4.c;
import n4.q;
import t4.b;

public class m implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14847a;

    /* renamed from: b  reason: collision with root package name */
    private final r4.m<Float, Float> f14848b;

    public m(String str, r4.m<Float, Float> mVar) {
        this.f14847a = str;
        this.f14848b = mVar;
    }

    @Nullable
    public c a(j0 j0Var, k kVar, b bVar) {
        return new q(j0Var, bVar, this);
    }

    public r4.m<Float, Float> b() {
        return this.f14848b;
    }

    public String c() {
        return this.f14847a;
    }
}
