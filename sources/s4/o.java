package s4;

import android.graphics.Path;
import androidx.annotation.Nullable;
import l4.j0;
import l4.k;
import n4.c;
import n4.g;
import r4.a;
import r4.d;
import t4.b;

public class o implements c {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f14852a;

    /* renamed from: b  reason: collision with root package name */
    private final Path.FillType f14853b;

    /* renamed from: c  reason: collision with root package name */
    private final String f14854c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final a f14855d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final d f14856e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f14857f;

    public o(String str, boolean z10, Path.FillType fillType, @Nullable a aVar, @Nullable d dVar, boolean z11) {
        this.f14854c = str;
        this.f14852a = z10;
        this.f14853b = fillType;
        this.f14855d = aVar;
        this.f14856e = dVar;
        this.f14857f = z11;
    }

    public c a(j0 j0Var, k kVar, b bVar) {
        return new g(j0Var, bVar, this);
    }

    @Nullable
    public a b() {
        return this.f14855d;
    }

    public Path.FillType c() {
        return this.f14853b;
    }

    public String d() {
        return this.f14854c;
    }

    @Nullable
    public d e() {
        return this.f14856e;
    }

    public boolean f() {
        return this.f14857f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f14852a + '}';
    }
}
