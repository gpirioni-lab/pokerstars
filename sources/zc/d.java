package zc;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import ed.b;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;

public final class d implements v, Cloneable {

    /* renamed from: g  reason: collision with root package name */
    public static final d f29088g = new d();

    /* renamed from: a  reason: collision with root package name */
    private double f29089a = -1.0d;

    /* renamed from: b  reason: collision with root package name */
    private int f29090b = 136;

    /* renamed from: c  reason: collision with root package name */
    private boolean f29091c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f29092d;

    /* renamed from: e  reason: collision with root package name */
    private List<com.nimbusds.jose.shaded.gson.a> f29093e = Collections.emptyList();

    /* renamed from: f  reason: collision with root package name */
    private List<com.nimbusds.jose.shaded.gson.a> f29094f = Collections.emptyList();

    class a extends u<T> {

        /* renamed from: a  reason: collision with root package name */
        private u<T> f29095a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f29096b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f29097c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f29098d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ dd.a f29099e;

        a(boolean z10, boolean z11, e eVar, dd.a aVar) {
            this.f29096b = z10;
            this.f29097c = z11;
            this.f29098d = eVar;
            this.f29099e = aVar;
        }

        private u<T> d() {
            u<T> uVar = this.f29095a;
            if (uVar != null) {
                return uVar;
            }
            u<T> h10 = this.f29098d.h(d.this, this.f29099e);
            this.f29095a = h10;
            return h10;
        }

        public void c(b bVar, T t10) throws IOException {
            if (this.f29097c) {
                bVar.X();
            } else {
                d().c(bVar, t10);
            }
        }
    }

    private boolean e(Class<?> cls) {
        if (this.f29089a != -1.0d && !n((yc.d) cls.getAnnotation(yc.d.class), (yc.e) cls.getAnnotation(yc.e.class))) {
            return true;
        }
        if ((this.f29091c || !j(cls)) && !i(cls)) {
            return false;
        }
        return true;
    }

    private boolean f(Class<?> cls, boolean z10) {
        List<com.nimbusds.jose.shaded.gson.a> list;
        if (z10) {
            list = this.f29093e;
        } else {
            list = this.f29094f;
        }
        for (com.nimbusds.jose.shaded.gson.a shouldSkipClass : list) {
            if (shouldSkipClass.shouldSkipClass(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean i(Class<?> cls) {
        if (Enum.class.isAssignableFrom(cls) || k(cls) || (!cls.isAnonymousClass() && !cls.isLocalClass())) {
            return false;
        }
        return true;
    }

    private boolean j(Class<?> cls) {
        return cls.isMemberClass() && !k(cls);
    }

    private boolean k(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean l(yc.d dVar) {
        if (dVar == null) {
            return true;
        }
        if (this.f29089a >= dVar.value()) {
            return true;
        }
        return false;
    }

    private boolean m(yc.e eVar) {
        if (eVar == null) {
            return true;
        }
        if (this.f29089a < eVar.value()) {
            return true;
        }
        return false;
    }

    private boolean n(yc.d dVar, yc.e eVar) {
        return l(dVar) && m(eVar);
    }

    public <T> u<T> a(e eVar, dd.a<T> aVar) {
        boolean z10;
        boolean z11;
        Class<? super T> c10 = aVar.c();
        boolean e10 = e(c10);
        if (e10 || f(c10, true)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (e10 || f(c10, false)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 || z11) {
            return new a(z11, z10, eVar, aVar);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    /* renamed from: b */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean c(Class<?> cls, boolean z10) {
        if (e(cls) || f(cls, z10)) {
            return true;
        }
        return false;
    }

    public boolean h(Field field, boolean z10) {
        List<com.nimbusds.jose.shaded.gson.a> list;
        yc.a aVar;
        if ((this.f29090b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f29089a != -1.0d && !n((yc.d) field.getAnnotation(yc.d.class), (yc.e) field.getAnnotation(yc.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f29092d && ((aVar = (yc.a) field.getAnnotation(yc.a.class)) == null || (!z10 ? !aVar.deserialize() : !aVar.serialize()))) {
            return true;
        }
        if ((!this.f29091c && j(field.getType())) || i(field.getType())) {
            return true;
        }
        if (z10) {
            list = this.f29093e;
        } else {
            list = this.f29094f;
        }
        if (list.isEmpty()) {
            return false;
        }
        com.nimbusds.jose.shaded.gson.b bVar = new com.nimbusds.jose.shaded.gson.b(field);
        for (com.nimbusds.jose.shaded.gson.a a10 : list) {
            if (a10.a(bVar)) {
                return true;
            }
        }
        return false;
    }
}
