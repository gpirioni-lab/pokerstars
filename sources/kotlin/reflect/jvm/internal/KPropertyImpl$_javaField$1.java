package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.k;
import mm.d;
import mm.i;
import pl.e;
import pl.m;
import pl.u0;
import sk.r;

final class KPropertyImpl$_javaField$1 extends t implements Function0<Field> {
    final /* synthetic */ KPropertyImpl<V> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KPropertyImpl$_javaField$1(KPropertyImpl<? extends V> kPropertyImpl) {
        super(0);
        this.this$0 = kPropertyImpl;
    }

    public final Field invoke() {
        Class<?> cls;
        k f10 = c0.f42612a.f(this.this$0.A());
        if (f10 instanceof k.c) {
            k.c cVar = (k.c) f10;
            u0 b10 = cVar.b();
            d.a d10 = i.d(i.f44011a, cVar.e(), cVar.d(), cVar.g(), false, 8, (Object) null);
            if (d10 == null) {
                return null;
            }
            KPropertyImpl<V> kPropertyImpl = this.this$0;
            if (xl.k.e(b10) || i.f(cVar.e())) {
                cls = kPropertyImpl.y().j().getEnclosingClass();
            } else {
                m b11 = b10.b();
                if (b11 instanceof e) {
                    cls = g0.p((e) b11);
                } else {
                    cls = kPropertyImpl.y().j();
                }
            }
            if (cls == null) {
                return null;
            }
            try {
                return cls.getDeclaredField(d10.c());
            } catch (NoSuchFieldException unused) {
                return null;
            }
        } else if (f10 instanceof k.a) {
            return ((k.a) f10).b();
        } else {
            if ((f10 instanceof k.b) || (f10 instanceof k.d)) {
                return null;
            }
            throw new r();
        }
    }
}
