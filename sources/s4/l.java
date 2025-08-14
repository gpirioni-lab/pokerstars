package s4;

import androidx.annotation.Nullable;
import l4.j0;
import l4.k;
import n4.c;
import n4.p;
import r4.b;

public class l implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14842a;

    /* renamed from: b  reason: collision with root package name */
    private final b f14843b;

    /* renamed from: c  reason: collision with root package name */
    private final b f14844c;

    /* renamed from: d  reason: collision with root package name */
    private final r4.l f14845d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f14846e;

    public l(String str, b bVar, b bVar2, r4.l lVar, boolean z10) {
        this.f14842a = str;
        this.f14843b = bVar;
        this.f14844c = bVar2;
        this.f14845d = lVar;
        this.f14846e = z10;
    }

    @Nullable
    public c a(j0 j0Var, k kVar, t4.b bVar) {
        return new p(j0Var, bVar, this);
    }

    public b b() {
        return this.f14843b;
    }

    public String c() {
        return this.f14842a;
    }

    public b d() {
        return this.f14844c;
    }

    public r4.l e() {
        return this.f14845d;
    }

    public boolean f() {
        return this.f14846e;
    }
}
