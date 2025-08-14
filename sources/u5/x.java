package u5;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import n6.g;
import n6.k;
import r5.f;
import r5.h;
import r5.l;
import v5.b;

final class x implements f {

    /* renamed from: j  reason: collision with root package name */
    private static final g<Class<?>, byte[]> f15590j = new g<>(50);

    /* renamed from: b  reason: collision with root package name */
    private final b f15591b;

    /* renamed from: c  reason: collision with root package name */
    private final f f15592c;

    /* renamed from: d  reason: collision with root package name */
    private final f f15593d;

    /* renamed from: e  reason: collision with root package name */
    private final int f15594e;

    /* renamed from: f  reason: collision with root package name */
    private final int f15595f;

    /* renamed from: g  reason: collision with root package name */
    private final Class<?> f15596g;

    /* renamed from: h  reason: collision with root package name */
    private final h f15597h;

    /* renamed from: i  reason: collision with root package name */
    private final l<?> f15598i;

    x(b bVar, f fVar, f fVar2, int i10, int i11, l<?> lVar, Class<?> cls, h hVar) {
        this.f15591b = bVar;
        this.f15592c = fVar;
        this.f15593d = fVar2;
        this.f15594e = i10;
        this.f15595f = i11;
        this.f15598i = lVar;
        this.f15596g = cls;
        this.f15597h = hVar;
    }

    private byte[] c() {
        g<Class<?>, byte[]> gVar = f15590j;
        byte[] g10 = gVar.g(this.f15596g);
        if (g10 != null) {
            return g10;
        }
        byte[] bytes = this.f15596g.getName().getBytes(f.f14270a);
        gVar.k(this.f15596g, bytes);
        return bytes;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f15591b.f(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f15594e).putInt(this.f15595f).array();
        this.f15593d.b(messageDigest);
        this.f15592c.b(messageDigest);
        messageDigest.update(bArr);
        l<?> lVar = this.f15598i;
        if (lVar != null) {
            lVar.b(messageDigest);
        }
        this.f15597h.b(messageDigest);
        messageDigest.update(c());
        this.f15591b.put(bArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (this.f15595f != xVar.f15595f || this.f15594e != xVar.f15594e || !k.c(this.f15598i, xVar.f15598i) || !this.f15596g.equals(xVar.f15596g) || !this.f15592c.equals(xVar.f15592c) || !this.f15593d.equals(xVar.f15593d) || !this.f15597h.equals(xVar.f15597h)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = (((((this.f15592c.hashCode() * 31) + this.f15593d.hashCode()) * 31) + this.f15594e) * 31) + this.f15595f;
        l<?> lVar = this.f15598i;
        if (lVar != null) {
            hashCode = (hashCode * 31) + lVar.hashCode();
        }
        return (((hashCode * 31) + this.f15596g.hashCode()) * 31) + this.f15597h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f15592c + ", signature=" + this.f15593d + ", width=" + this.f15594e + ", height=" + this.f15595f + ", decodedResourceClass=" + this.f15596g + ", transformation='" + this.f15598i + '\'' + ", options=" + this.f15597h + '}';
    }
}
