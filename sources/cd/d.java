package cd;

import com.nimbusds.jose.shaded.gson.v;
import java.sql.Timestamp;
import java.util.Date;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f20721a;

    /* renamed from: b  reason: collision with root package name */
    public static final ad.d<? extends Date> f20722b;

    /* renamed from: c  reason: collision with root package name */
    public static final ad.d<? extends Date> f20723c;

    /* renamed from: d  reason: collision with root package name */
    public static final v f20724d;

    /* renamed from: e  reason: collision with root package name */
    public static final v f20725e;

    /* renamed from: f  reason: collision with root package name */
    public static final v f20726f;

    class a extends ad.d<java.sql.Date> {
        a(Class cls) {
            super(cls);
        }
    }

    class b extends ad.d<Timestamp> {
        b(Class cls) {
            super(cls);
        }
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f20721a = z10;
        if (z10) {
            f20722b = new a(java.sql.Date.class);
            f20723c = new b(Timestamp.class);
            f20724d = a.f20715b;
            f20725e = b.f20717b;
            f20726f = c.f20719b;
            return;
        }
        f20722b = null;
        f20723c = null;
        f20724d = null;
        f20725e = null;
        f20726f = null;
    }
}
