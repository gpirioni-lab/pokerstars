package gb;

import gb.z3;
import n8.f;
import o7.e;

public final /* synthetic */ class h3 implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n3 f25656a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f25657b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f25658c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ z3.c f25659d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f f25660e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f25661f;

    public /* synthetic */ h3(n3 n3Var, String str, String str2, z3.c cVar, f fVar, String str3) {
        this.f25656a = n3Var;
        this.f25657b = str;
        this.f25658c = str2;
        this.f25659d = cVar;
        this.f25660e = fVar;
        this.f25661f = str3;
    }

    public final void onResult(Object obj) {
        this.f25656a.t(this.f25657b, this.f25658c, this.f25659d, this.f25660e, this.f25661f, (String) obj);
    }
}
