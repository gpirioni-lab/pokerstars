package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.b;
import androidx.appcompat.app.r;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.t2;
import androidx.core.os.k;
import java.lang.ref.WeakReference;
import java.util.Iterator;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    static r.a f576a = new r.a(new r.b());

    /* renamed from: b  reason: collision with root package name */
    private static int f577b = -100;

    /* renamed from: c  reason: collision with root package name */
    private static k f578c = null;

    /* renamed from: d  reason: collision with root package name */
    private static k f579d = null;

    /* renamed from: e  reason: collision with root package name */
    private static Boolean f580e = null;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f581f = false;

    /* renamed from: g  reason: collision with root package name */
    private static final androidx.collection.b<WeakReference<g>> f582g = new androidx.collection.b<>();

    /* renamed from: h  reason: collision with root package name */
    private static final Object f583h = new Object();

    /* renamed from: i  reason: collision with root package name */
    private static final Object f584i = new Object();

    /* renamed from: j  reason: collision with root package name */
    public static final /* synthetic */ int f585j = 0;

    @RequiresApi
    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    @RequiresApi
    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    g() {
    }

    static void D(@NonNull g gVar) {
        synchronized (f583h) {
            E(gVar);
        }
    }

    private static void E(@NonNull g gVar) {
        synchronized (f583h) {
            Iterator<WeakReference<g>> it = f582g.iterator();
            while (it.hasNext()) {
                g gVar2 = (g) it.next().get();
                if (gVar2 == gVar || gVar2 == null) {
                    it.remove();
                }
            }
        }
    }

    public static void G(boolean z10) {
        t2.c(z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void P(android.content.Context r3) {
        /*
            boolean r0 = t(r3)
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            boolean r0 = androidx.core.os.a.c()
            if (r0 == 0) goto L_0x001c
            boolean r0 = f581f
            if (r0 != 0) goto L_0x0054
            androidx.appcompat.app.r$a r0 = f576a
            androidx.appcompat.app.f r1 = new androidx.appcompat.app.f
            r1.<init>(r3)
            r0.execute(r1)
            goto L_0x0054
        L_0x001c:
            java.lang.Object r0 = f584i
            monitor-enter(r0)
            androidx.core.os.k r1 = f578c     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x0040
            androidx.core.os.k r1 = f579d     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x0031
            java.lang.String r3 = androidx.appcompat.app.r.b(r3)     // Catch:{ all -> 0x0055 }
            androidx.core.os.k r3 = androidx.core.os.k.c(r3)     // Catch:{ all -> 0x0055 }
            f579d = r3     // Catch:{ all -> 0x0055 }
        L_0x0031:
            androidx.core.os.k r3 = f579d     // Catch:{ all -> 0x0055 }
            boolean r3 = r3.g()     // Catch:{ all -> 0x0055 }
            if (r3 == 0) goto L_0x003b
            monitor-exit(r0)     // Catch:{ all -> 0x0055 }
            return
        L_0x003b:
            androidx.core.os.k r3 = f579d     // Catch:{ all -> 0x0055 }
            f578c = r3     // Catch:{ all -> 0x0055 }
            goto L_0x0053
        L_0x0040:
            androidx.core.os.k r2 = f579d     // Catch:{ all -> 0x0055 }
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x0053
            androidx.core.os.k r1 = f578c     // Catch:{ all -> 0x0055 }
            f579d = r1     // Catch:{ all -> 0x0055 }
            java.lang.String r1 = r1.i()     // Catch:{ all -> 0x0055 }
            androidx.appcompat.app.r.a(r3, r1)     // Catch:{ all -> 0x0055 }
        L_0x0053:
            monitor-exit(r0)     // Catch:{ all -> 0x0055 }
        L_0x0054:
            return
        L_0x0055:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0055 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g.P(android.content.Context):void");
    }

    static void b(@NonNull g gVar) {
        synchronized (f583h) {
            E(gVar);
            f582g.add(new WeakReference(gVar));
        }
    }

    @NonNull
    public static g f(@NonNull Activity activity, @Nullable e eVar) {
        return new h(activity, eVar);
    }

    @NonNull
    public static g g(@NonNull Dialog dialog, @Nullable e eVar) {
        return new h(dialog, eVar);
    }

    @NonNull
    public static k i() {
        if (androidx.core.os.a.c()) {
            Object n10 = n();
            if (n10 != null) {
                return k.j(b.a(n10));
            }
        } else {
            k kVar = f578c;
            if (kVar != null) {
                return kVar;
            }
        }
        return k.e();
    }

    public static int k() {
        return f577b;
    }

    @RequiresApi
    static Object n() {
        Context j10;
        Iterator<WeakReference<g>> it = f582g.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next().get();
            if (gVar != null && (j10 = gVar.j()) != null) {
                return j10.getSystemService("locale");
            }
        }
        return null;
    }

    @Nullable
    static k p() {
        return f578c;
    }

    static boolean t(Context context) {
        if (f580e == null) {
            try {
                Bundle bundle = p.a(context).metaData;
                if (bundle != null) {
                    f580e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f580e = Boolean.FALSE;
            }
        }
        return f580e.booleanValue();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void u(Context context) {
        r.c(context);
        f581f = true;
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C();

    public abstract boolean F(int i10);

    public abstract void H(int i10);

    public abstract void I(View view);

    public abstract void J(View view, ViewGroup.LayoutParams layoutParams);

    @RequiresApi
    public void K(@Nullable OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void L(@Nullable Toolbar toolbar);

    public void M(int i10) {
    }

    public abstract void N(@Nullable CharSequence charSequence);

    @Nullable
    public abstract androidx.appcompat.view.b O(@NonNull b.a aVar);

    public abstract void c(View view, ViewGroup.LayoutParams layoutParams);

    @Deprecated
    public void d(Context context) {
    }

    @NonNull
    public Context e(@NonNull Context context) {
        d(context);
        return context;
    }

    @Nullable
    public abstract <T extends View> T h(int i10);

    @Nullable
    public Context j() {
        return null;
    }

    @Nullable
    public abstract b.C0014b l();

    public int m() {
        return -100;
    }

    public abstract MenuInflater o();

    @Nullable
    public abstract a q();

    public abstract void r();

    public abstract void s();

    public abstract void v(Configuration configuration);

    public abstract void w(Bundle bundle);

    public abstract void x();

    public abstract void y(Bundle bundle);

    public abstract void z();
}
