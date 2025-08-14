package qg;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import vg.b;

public class s {

    /* renamed from: l  reason: collision with root package name */
    private static final String f39564l = "s";

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, String> f39565a = new HashMap<>();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    String f39566b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    String f39567c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    String f39568d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    String f39569e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    String f39570f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    String f39571g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    String f39572h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    b f39573i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    b f39574j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    Integer f39575k;

    public s(@NonNull Context context, @Nullable t tVar) {
        e();
        c();
        d(context);
        if (tVar != null) {
            if (tVar.p() != null) {
                l(tVar.p());
            }
            if (tVar.r() != null) {
                i(tVar.r());
            }
            if (tVar.b() != null) {
                f(tVar.b());
            }
            if (tVar.n() != null) {
                m(tVar.n());
            }
            if (tVar.e() != null) {
                g(tVar.e());
            }
            if (tVar.y() != null) {
                k(tVar.y());
            }
            if (tVar.q() != null) {
                h(tVar.q());
            }
            if (tVar.j() != null) {
                b j10 = tVar.j();
                j(j10.b(), j10.a());
            }
            if (tVar.B() != null) {
                b B = tVar.B();
                n(B.b(), B.a());
            }
            if (tVar.m() != null) {
                b(tVar.m().intValue());
            }
        }
        i.j(f39564l, "Subject created successfully.", new Object[0]);
    }

    private void c() {
        h(Locale.getDefault().getDisplayLanguage());
    }

    private void e() {
        k(Calendar.getInstance().getTimeZone().getID());
    }

    @NonNull
    public Map<String, String> a(boolean z10) {
        if (!z10) {
            return this.f39565a;
        }
        HashMap hashMap = new HashMap(this.f39565a);
        hashMap.remove("uid");
        hashMap.remove("duid");
        hashMap.remove("tnuid");
        hashMap.remove("ip");
        return hashMap;
    }

    public void b(int i10) {
        this.f39575k = Integer.valueOf(i10);
        this.f39565a.put("cd", Integer.toString(i10));
    }

    public void d(@NonNull Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        j(point.x, point.y);
    }

    public void f(@NonNull String str) {
        this.f39568d = str;
        this.f39565a.put("duid", str);
    }

    public void g(@NonNull String str) {
        this.f39570f = str;
        this.f39565a.put("ip", str);
    }

    public void h(@NonNull String str) {
        this.f39572h = str;
        this.f39565a.put("lang", str);
    }

    public void i(@NonNull String str) {
        this.f39567c = str;
        this.f39565a.put("tnuid", str);
    }

    public void j(int i10, int i11) {
        this.f39573i = new b(i10, i11);
        this.f39565a.put("res", Integer.toString(i10) + "x" + Integer.toString(i11));
    }

    public void k(@NonNull String str) {
        this.f39571g = str;
        this.f39565a.put("tz", str);
    }

    public void l(@NonNull String str) {
        this.f39566b = str;
        this.f39565a.put("uid", str);
    }

    public void m(@NonNull String str) {
        this.f39569e = str;
        this.f39565a.put("ua", str);
    }

    public void n(int i10, int i11) {
        this.f39574j = new b(i10, i11);
        this.f39565a.put("vp", Integer.toString(i10) + "x" + Integer.toString(i11));
    }
}
