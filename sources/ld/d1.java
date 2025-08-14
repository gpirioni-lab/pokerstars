package ld;

import android.app.Activity;
import android.widget.Toast;
import com.pokerstars.casinog.activities.ActivityExternalHolder;
import com.pokerstars.mf.MfPreferencesDelegate;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import gf.k;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public abstract class d1 extends PlatformApplication {

    /* renamed from: a  reason: collision with root package name */
    private je.b f26590a;

    /* renamed from: b  reason: collision with root package name */
    private MfPreferencesDelegate f26591b = new c(this);

    static final class a extends t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d1 f26592l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d1 d1Var) {
            super(0);
            this.f26592l = d1Var;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f26592l.w());
        }
    }

    static final class b extends t implements Function1<Activity, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d1 f26593l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(d1 d1Var) {
            super(1);
            this.f26593l = d1Var;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull Activity activity) {
            return Boolean.valueOf(this.f26593l.u(activity) || this.f26593l.t(activity));
        }
    }

    public static final class c extends MfPreferencesDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d1 f26594a;

        c(d1 d1Var) {
            this.f26594a = d1Var;
        }

        public void c(@NotNull String str) {
            if (!Intrinsics.a(str, "mfprefs_ext_act_help")) {
                return;
            }
            if (je.b.f26319e.a()) {
                this.f26594a.v();
            } else {
                this.f26594a.q();
            }
        }
    }

    static final class d extends t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f26595l = new d();

        d() {
            super(0);
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(je.b.f26319e.a());
        }
    }

    static final class e extends t implements Function1<Activity, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d1 f26596l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(d1 d1Var) {
            super(1);
            this.f26596l = d1Var;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull Activity activity) {
            return Boolean.valueOf(this.f26596l.u(activity) || this.f26596l.t(activity));
        }
    }

    /* access modifiers changed from: private */
    public final void q() {
        je.b bVar = this.f26590a;
        if (bVar != null) {
            bVar.d();
        }
        this.f26590a = null;
    }

    /* access modifiers changed from: private */
    public final boolean t(Activity activity) {
        return activity instanceof ActivityExternalHolder;
    }

    /* access modifiers changed from: private */
    public final boolean u(Activity activity) {
        k l10 = ff.a.f38392a.a().l();
        if (l10 != null) {
            return l10.b(activity);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void v() {
        if (je.b.f26319e.a()) {
            PlatformApplicationImpl.navigator();
            je.b bVar = new je.b();
            this.f26590a = bVar;
            bVar.l(getApplicationContext(), d.f26595l);
        }
    }

    public void onCreate() {
        super.onCreate();
        v();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.j();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDestroyedExternalActivity(@org.jetbrains.annotations.NotNull android.app.Activity r3) {
        /*
            r2 = this;
            je.b r0 = r2.f26590a
            r1 = 0
            if (r0 == 0) goto L_0x0012
            java.lang.ref.WeakReference r0 = r0.j()
            if (r0 == 0) goto L_0x0012
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r0)
            if (r3 == 0) goto L_0x0021
            je.b r3 = r2.f26590a
            if (r3 != 0) goto L_0x001e
            goto L_0x0021
        L_0x001e:
            r3.p(r1)
        L_0x0021:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.d1.onDestroyedExternalActivity(android.app.Activity):void");
    }

    public void onLastActivityStopped(@NotNull Activity activity) {
        je.b bVar;
        if (u(activity) && (bVar = this.f26590a) != null) {
            bVar.o(getApplicationContext(), activity, new a(this));
        }
        MfPreferencesDelegate mfPreferencesDelegate = this.f26591b;
        if (mfPreferencesDelegate != null) {
            mfPreferencesDelegate.b();
        }
        this.f26591b = null;
        q();
    }

    public void onPauseExternalActivity(@NotNull Activity activity) {
        je.b bVar;
        HashMap<ActivityExternalHolder.c, WeakReference<Activity>> k10;
        HashMap<ActivityExternalHolder.c, WeakReference<Activity>> k11;
        if (u(activity)) {
            je.b bVar2 = this.f26590a;
            if (bVar2 != null && (k11 = bVar2.k()) != null) {
                WeakReference remove = k11.remove(ActivityExternalHolder.c.PLAID);
            }
        } else if (t(activity) && (bVar = this.f26590a) != null && (k10 = bVar.k()) != null) {
            WeakReference remove2 = k10.remove(ActivityExternalHolder.c.EXTERNAL_ACTIVITY_HOLDER);
        }
    }

    public void onPauseNonDestroyedActivities(@NotNull HashSet<WeakReference<Activity>> hashSet) {
        boolean z10;
        je.b bVar = this.f26590a;
        if (bVar == null || !bVar.e(hashSet, new b(this))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            Toast makeText = Toast.makeText(getApplicationContext(), z2.r("TXTMOB_XXBrandXX_will_be_restarted_du_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
            makeText.setGravity(17, 0, 0);
            makeText.show();
        }
    }

    public void onResumeExternalActivity(@NotNull Activity activity) {
        je.b bVar;
        HashMap<ActivityExternalHolder.c, WeakReference<Activity>> k10;
        HashMap<ActivityExternalHolder.c, WeakReference<Activity>> k11;
        je.b bVar2 = this.f26590a;
        if (bVar2 != null) {
            bVar2.p(new WeakReference(activity));
        }
        if (u(activity)) {
            je.b bVar3 = this.f26590a;
            if (bVar3 != null && (k11 = bVar3.k()) != null) {
                WeakReference put = k11.put(ActivityExternalHolder.c.PLAID, new WeakReference(activity));
            }
        } else if (t(activity) && (bVar = this.f26590a) != null && (k10 = bVar.k()) != null) {
            WeakReference put2 = k10.put(ActivityExternalHolder.c.EXTERNAL_ACTIVITY_HOLDER, new WeakReference(activity));
        }
    }

    public final void r() {
        je.b bVar = this.f26590a;
        if (bVar != null) {
            bVar.g();
        }
    }

    public final je.b s() {
        return this.f26590a;
    }

    public boolean w() {
        if (!k1.EXTERNAL_ACTIVITY_HANDLING.on()) {
            return false;
        }
        je.b bVar = this.f26590a;
        return bVar != null ? bVar.q(new e(this)) : false;
    }

    public final Unit x(@NotNull ActivityExternalHolder.d dVar) {
        je.b bVar = this.f26590a;
        if (bVar == null) {
            return null;
        }
        bVar.r(dVar, getApplicationContext());
        return Unit.f39065a;
    }
}
