package nc;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f;
import gf.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class b implements e {

    /* renamed from: a  reason: collision with root package name */
    private boolean f27204a;

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f27205l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "FIRApp | will report `crashed` health counter";
        }
    }

    /* renamed from: nc.b$b  reason: collision with other inner class name */
    static final class C0396b extends t implements Function1<MfAppHealthClient, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0396b f27206l = new C0396b();

        C0396b() {
            super(1);
        }

        public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
            mfAppHealthClient.z(com.pokerstars.casinog.analytics.reporting.b.Crashed);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((MfAppHealthClient) obj);
            return Unit.f39065a;
        }
    }

    public b(@NotNull Context context) {
        FirebaseApp.initializeApp(context);
    }

    public void a(@NotNull String str) {
        if (f()) {
            FirebaseCrashlytics.getInstance().setUserId(str);
            g(true);
        }
    }

    public void b(@NotNull Throwable th2) {
        FirebaseCrashlytics.getInstance().recordException(th2);
    }

    public void c() {
        FirebaseCrashlytics.getInstance().setUserId("");
        g(false);
    }

    public void d(@NotNull String str, @NotNull String str2) {
        FirebaseCrashlytics.getInstance().setCustomKey(str, str2);
    }

    public void e() {
        if (FirebaseCrashlytics.getInstance().didCrashOnPreviousExecution()) {
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, a3Var, f.GENERAL, (com.pokerstars.mf.e) null, (f[]) null, a.f27205l, 6, (Object) null);
            MfAppHealthClient.f23736g.g(C0396b.f27206l);
        }
    }

    public boolean f() {
        return this.f27204a;
    }

    public void g(boolean z10) {
        this.f27204a = z10;
    }

    public void log(@NotNull String str) {
        FirebaseCrashlytics.getInstance().log(str);
    }
}
