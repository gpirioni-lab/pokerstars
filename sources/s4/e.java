package s4;

import android.graphics.Path;
import androidx.annotation.Nullable;
import l4.j0;
import l4.k;
import n4.h;
import r4.b;
import r4.c;
import r4.d;
import r4.f;

public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private final g f14796a;

    /* renamed from: b  reason: collision with root package name */
    private final Path.FillType f14797b;

    /* renamed from: c  reason: collision with root package name */
    private final c f14798c;

    /* renamed from: d  reason: collision with root package name */
    private final d f14799d;

    /* renamed from: e  reason: collision with root package name */
    private final f f14800e;

    /* renamed from: f  reason: collision with root package name */
    private final f f14801f;

    /* renamed from: g  reason: collision with root package name */
    private final String f14802g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final b f14803h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final b f14804i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f14805j;

    public e(String str, g gVar, Path.FillType fillType, c cVar, d dVar, f fVar, f fVar2, b bVar, b bVar2, boolean z10) {
        this.f14796a = gVar;
        this.f14797b = fillType;
        this.f14798c = cVar;
        this.f14799d = dVar;
        this.f14800e = fVar;
        this.f14801f = fVar2;
        this.f14802g = str;
        this.f14803h = bVar;
        this.f14804i = bVar2;
        this.f14805j = z10;
    }

    public n4.c a(j0 j0Var, k kVar, t4.b bVar) {
        return new h(j0Var, kVar, bVar, this);
    }

    public f b() {
        return this.f14801f;
    }

    public Path.FillType c() {
        return this.f14797b;
    }

    public c d() {
        return this.f14798c;
    }

    public g e() {
        return this.f14796a;
    }

    public String f() {
        return this.f14802g;
    }

    public d g() {
        return this.f14799d;
    }

    public f h() {
        return this.f14800e;
    }

    public boolean i() {
        return this.f14805j;
    }
}
