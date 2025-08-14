package l4;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import u4.b;
import u4.f;
import u4.g;
import u4.h;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f11925a = false;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f11926b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f11927c = true;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f11928d = true;

    /* renamed from: e  reason: collision with root package name */
    private static f f11929e;

    /* renamed from: f  reason: collision with root package name */
    private static u4.e f11930f;

    /* renamed from: g  reason: collision with root package name */
    private static volatile h f11931g;

    /* renamed from: h  reason: collision with root package name */
    private static volatile g f11932h;

    /* renamed from: i  reason: collision with root package name */
    private static ThreadLocal<x4.h> f11933i;

    public static void b(String str) {
        if (f11926b) {
            e().a(str);
        }
    }

    public static float c(String str) {
        if (!f11926b) {
            return 0.0f;
        }
        return e().b(str);
    }

    public static boolean d() {
        return f11928d;
    }

    private static x4.h e() {
        x4.h hVar = f11933i.get();
        if (hVar != null) {
            return hVar;
        }
        x4.h hVar2 = new x4.h();
        f11933i.set(hVar2);
        return hVar2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ File f(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    @Nullable
    public static g g(@NonNull Context context) {
        if (!f11927c) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        g gVar = f11932h;
        if (gVar == null) {
            synchronized (g.class) {
                gVar = f11932h;
                if (gVar == null) {
                    u4.e eVar = f11930f;
                    if (eVar == null) {
                        eVar = new d(applicationContext);
                    }
                    gVar = new g(eVar);
                    f11932h = gVar;
                }
            }
        }
        return gVar;
    }

    @NonNull
    public static h h(@NonNull Context context) {
        h hVar = f11931g;
        if (hVar == null) {
            synchronized (h.class) {
                hVar = f11931g;
                if (hVar == null) {
                    g g10 = g(context);
                    f fVar = f11929e;
                    if (fVar == null) {
                        fVar = new b();
                    }
                    hVar = new h(g10, fVar);
                    f11931g = hVar;
                }
            }
        }
        return hVar;
    }
}
