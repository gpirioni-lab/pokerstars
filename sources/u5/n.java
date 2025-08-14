package u5;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;
import n6.j;
import r5.f;
import r5.h;
import r5.l;

class n implements f {

    /* renamed from: b  reason: collision with root package name */
    private final Object f15544b;

    /* renamed from: c  reason: collision with root package name */
    private final int f15545c;

    /* renamed from: d  reason: collision with root package name */
    private final int f15546d;

    /* renamed from: e  reason: collision with root package name */
    private final Class<?> f15547e;

    /* renamed from: f  reason: collision with root package name */
    private final Class<?> f15548f;

    /* renamed from: g  reason: collision with root package name */
    private final f f15549g;

    /* renamed from: h  reason: collision with root package name */
    private final Map<Class<?>, l<?>> f15550h;

    /* renamed from: i  reason: collision with root package name */
    private final h f15551i;

    /* renamed from: j  reason: collision with root package name */
    private int f15552j;

    n(Object obj, f fVar, int i10, int i11, Map<Class<?>, l<?>> map, Class<?> cls, Class<?> cls2, h hVar) {
        this.f15544b = j.d(obj);
        this.f15549g = (f) j.e(fVar, "Signature must not be null");
        this.f15545c = i10;
        this.f15546d = i11;
        this.f15550h = (Map) j.d(map);
        this.f15547e = (Class) j.e(cls, "Resource class must not be null");
        this.f15548f = (Class) j.e(cls2, "Transcode class must not be null");
        this.f15551i = (h) j.d(hVar);
    }

    public void b(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (!this.f15544b.equals(nVar.f15544b) || !this.f15549g.equals(nVar.f15549g) || this.f15546d != nVar.f15546d || this.f15545c != nVar.f15545c || !this.f15550h.equals(nVar.f15550h) || !this.f15547e.equals(nVar.f15547e) || !this.f15548f.equals(nVar.f15548f) || !this.f15551i.equals(nVar.f15551i)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        if (this.f15552j == 0) {
            int hashCode = this.f15544b.hashCode();
            this.f15552j = hashCode;
            int hashCode2 = (((((hashCode * 31) + this.f15549g.hashCode()) * 31) + this.f15545c) * 31) + this.f15546d;
            this.f15552j = hashCode2;
            int hashCode3 = (hashCode2 * 31) + this.f15550h.hashCode();
            this.f15552j = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.f15547e.hashCode();
            this.f15552j = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f15548f.hashCode();
            this.f15552j = hashCode5;
            this.f15552j = (hashCode5 * 31) + this.f15551i.hashCode();
        }
        return this.f15552j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f15544b + ", width=" + this.f15545c + ", height=" + this.f15546d + ", resourceClass=" + this.f15547e + ", transcodeClass=" + this.f15548f + ", signature=" + this.f15549g + ", hashCode=" + this.f15552j + ", transformations=" + this.f15550h + ", options=" + this.f15551i + '}';
    }
}
