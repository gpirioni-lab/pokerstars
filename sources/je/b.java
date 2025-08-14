package je;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.e0;
import com.pokerstars.casinog.activities.ActivityExternalHolder;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import gf.n;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.q;
import we.s;

public final class b {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f26319e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<ActivityExternalHolder.c, WeakReference<Activity>> f26320a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<Activity> f26321b;

    /* renamed from: c  reason: collision with root package name */
    private s f26322c;

    /* renamed from: d  reason: collision with root package name */
    private e0<Boolean> f26323d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return f4.f31157e.a().j("mfprefs_ext_act_help", true);
        }
    }

    /* renamed from: je.b$b  reason: collision with other inner class name */
    static final class C0381b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0381b f26324l = new C0381b();

        C0381b() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "External activity holder will be shown using outer activity";
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f26325l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "External activity holder will be shown using APP CONTEXT and NEW_TASK!";
        }
    }

    private final void b(Context context, String str, boolean z10) {
        int i10;
        Intent intent = new Intent(context, ActivityExternalHolder.class);
        intent.putExtra("ARG_SCREEN_NAME", str);
        if (z10) {
            i10 = 268500992;
        } else {
            i10 = 65536;
        }
        intent.setFlags(i10);
        if (context != null) {
            context.startActivity(intent);
        }
    }

    static /* synthetic */ void c(b bVar, Context context, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        bVar.b(context, str, z10);
    }

    private final void f() {
        Activity h10 = h(ActivityExternalHolder.c.EXTERNAL_ACTIVITY_HOLDER);
        if (h10 != null) {
            h10.finish();
        }
    }

    private final Activity h(ActivityExternalHolder.c cVar) {
        if (this.f26320a.isEmpty()) {
            return null;
        }
        return (Activity) ((WeakReference) q.b(this.f26320a, cVar)).get();
    }

    static /* synthetic */ Activity i(b bVar, ActivityExternalHolder.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = ActivityExternalHolder.c.ANY;
        }
        return bVar.h(cVar);
    }

    /* access modifiers changed from: private */
    public static final void m(Function0 function0, b bVar, Context context, boolean z10) {
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return;
        }
        if (z10) {
            bVar.f();
        } else {
            bVar.r(ActivityExternalHolder.d.RECONNECTING, context);
        }
    }

    public final void d() {
        this.f26320a.clear();
        n();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001a, code lost:
        r1 = r5.invoke(r2).booleanValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(@org.jetbrains.annotations.NotNull java.util.HashSet<java.lang.ref.WeakReference<android.app.Activity>> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super android.app.Activity, java.lang.Boolean> r5) {
        /*
            r3 = this;
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
            r1 = 0
        L_0x0006:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L_0x0027
            java.lang.Object r2 = r4.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r2 = r2.get()
            android.app.Activity r2 = (android.app.Activity) r2
            if (r2 == 0) goto L_0x0006
            java.lang.Object r1 = r5.invoke(r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x0006
            return r0
        L_0x0027:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: je.b.e(java.util.HashSet, kotlin.jvm.functions.Function1):boolean");
    }

    public final void g() {
        Activity activity;
        WeakReference<Activity> weakReference = this.f26321b;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        if (activity != null) {
            activity.setResult(0);
        }
        if (activity != null) {
            activity.finish();
        }
    }

    public final WeakReference<Activity> j() {
        return this.f26321b;
    }

    @NotNull
    public final HashMap<ActivityExternalHolder.c, WeakReference<Activity>> k() {
        return this.f26320a;
    }

    public final void l(Context context, @NotNull Function0<Boolean> function0) {
        if (this.f26322c == null && context != null) {
            this.f26322c = new s(context);
            a aVar = new a(function0, this, context);
            this.f26323d = aVar;
            s sVar = this.f26322c;
            if (sVar != null) {
                sVar.observeForever(aVar);
            }
        }
    }

    public final void n() {
        s sVar = this.f26322c;
        if (sVar != null) {
            e0<Boolean> e0Var = this.f26323d;
            if (!(e0Var == null || sVar == null)) {
                sVar.removeObserver(e0Var);
            }
            this.f26323d = null;
            this.f26322c = null;
        }
    }

    public final void o(Context context, @NotNull Activity activity, @NotNull Function0<Boolean> function0) {
        n n10;
        if (function0.invoke().booleanValue() && (n10 = ff.a.f38392a.a().n()) != null) {
            n10.a(activity);
        }
    }

    public final void p(WeakReference<Activity> weakReference) {
        this.f26321b = weakReference;
    }

    public final boolean q(@NotNull Function1<? super Activity, Boolean> function1) {
        boolean z10;
        Activity activity;
        WeakReference<Activity> weakReference = this.f26321b;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            z10 = false;
        } else {
            z10 = function1.invoke(activity).booleanValue();
        }
        if (((!this.f26320a.isEmpty()) || z10) && k1.EXTERNAL_ACTIVITY_HANDLING.on()) {
            return true;
        }
        return false;
    }

    public final void r(@NotNull ActivityExternalHolder.d dVar, Context context) {
        Unit unit = null;
        Activity i10 = i(this, (ActivityExternalHolder.c) null, 1, (Object) null);
        if (i10 != null) {
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, a3Var, f.EXT_ACTIVITY, (e) null, (f[]) null, C0381b.f26324l, 6, (Object) null);
            if (i10 instanceof ActivityExternalHolder) {
                ((ActivityExternalHolder) i10).A(dVar);
            } else {
                c(this, i10, dVar.name(), false, 4, (Object) null);
            }
            unit = Unit.f39065a;
        }
        if (unit == null) {
            a3 a3Var2 = a3.f30956a;
            a3.v(a3Var2, a3Var2, f.EXT_ACTIVITY, e.WARNING, (f[]) null, c.f26325l, 4, (Object) null);
            b(context, dVar.name(), true);
        }
    }
}
