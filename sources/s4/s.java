package s4;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import l4.j0;
import l4.k;
import n4.c;
import n4.u;
import r4.b;

public class s implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14877a;

    /* renamed from: b  reason: collision with root package name */
    private final a f14878b;

    /* renamed from: c  reason: collision with root package name */
    private final b f14879c;

    /* renamed from: d  reason: collision with root package name */
    private final b f14880d;

    /* renamed from: e  reason: collision with root package name */
    private final b f14881e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f14882f;

    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a forId(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public s(String str, a aVar, b bVar, b bVar2, b bVar3, boolean z10) {
        this.f14877a = str;
        this.f14878b = aVar;
        this.f14879c = bVar;
        this.f14880d = bVar2;
        this.f14881e = bVar3;
        this.f14882f = z10;
    }

    public c a(j0 j0Var, k kVar, t4.b bVar) {
        return new u(bVar, this);
    }

    public b b() {
        return this.f14880d;
    }

    public String c() {
        return this.f14877a;
    }

    public b d() {
        return this.f14881e;
    }

    public b e() {
        return this.f14879c;
    }

    public a f() {
        return this.f14878b;
    }

    public boolean g() {
        return this.f14882f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f14879c + ", end: " + this.f14880d + ", offset: " + this.f14881e + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
