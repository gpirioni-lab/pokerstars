package ic;

import com.google.android.gms.tasks.Task;
import com.google.firebase.ktx.Firebase;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.remoteconfig.ktx.RemoteConfigKt;
import com.pokerstars.mf.a3;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f26169a = new c();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f26170b;

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f26171l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f26171l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f26171l;
            return "Connecting with remote config: " + str;
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f26172l = new b();

        b() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Connecting using local params";
        }
    }

    /* renamed from: ic.c$c  reason: collision with other inner class name */
    static final class C0378c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0378c f26173l = new C0378c();

        C0378c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Remote config fetch";
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Task<Boolean> f26174l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Task<Boolean> task) {
            super(0);
            this.f26174l = task;
        }

        @NotNull
        public final String invoke() {
            Boolean result = this.f26174l.getResult();
            return "Remote config activated. Cfg updated: " + result;
        }
    }

    public static final class e implements ConfigUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FirebaseRemoteConfig f26175a;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ FirebaseRemoteConfigException f26176l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(FirebaseRemoteConfigException firebaseRemoteConfigException) {
                super(0);
                this.f26176l = firebaseRemoteConfigException;
            }

            @NotNull
            public final String invoke() {
                FirebaseRemoteConfigException.Code code = this.f26176l.getCode();
                String message = this.f26176l.getMessage();
                return "Config update error with code: " + code + ", " + message;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ ConfigUpdate f26177l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(ConfigUpdate configUpdate) {
                super(0);
                this.f26177l = configUpdate;
            }

            @NotNull
            public final String invoke() {
                Set<String> updatedKeys = this.f26177l.getUpdatedKeys();
                return "Updated keys: " + updatedKeys;
            }
        }

        /* renamed from: ic.c$e$c  reason: collision with other inner class name */
        static final class C0379c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ ConfigUpdate f26178l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0379c(ConfigUpdate configUpdate) {
                super(0);
                this.f26178l = configUpdate;
            }

            @NotNull
            public final String invoke() {
                Set<String> updatedKeys = this.f26178l.getUpdatedKeys();
                return "Activated keys: " + updatedKeys;
            }
        }

        e(FirebaseRemoteConfig firebaseRemoteConfig) {
            this.f26175a = firebaseRemoteConfig;
        }

        /* access modifiers changed from: private */
        public static final void b(e eVar, ConfigUpdate configUpdate, Task task) {
            a3.J(a3.f30956a, eVar, com.pokerstars.mf.f.RCFG_CLIENT, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0379c(configUpdate), 6, (Object) null);
        }

        public void onError(@NotNull FirebaseRemoteConfigException firebaseRemoteConfigException) {
            a3.F(a3.f30956a, this, com.pokerstars.mf.f.RCFG_CLIENT, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(firebaseRemoteConfigException), 6, (Object) null);
        }

        public void onUpdate(@NotNull ConfigUpdate configUpdate) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.RCFG_CLIENT, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(configUpdate), 6, (Object) null);
            this.f26175a.activate().addOnCompleteListener(new d(this, configUpdate));
        }
    }

    static final class f extends t implements Function1<FirebaseRemoteConfigSettings.Builder, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f26179l = new f();

        f() {
            super(1);
        }

        public final void a(@NotNull FirebaseRemoteConfigSettings.Builder builder) {
            builder.setMinimumFetchIntervalInSeconds(3600);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((FirebaseRemoteConfigSettings.Builder) obj);
            return Unit.f39065a;
        }
    }

    private c() {
    }

    /* access modifiers changed from: private */
    public static final void e(FirebaseRemoteConfig firebaseRemoteConfig, Task task) {
        a3.v(a3.f30956a, firebaseRemoteConfig, com.pokerstars.mf.f.RCFG_CLIENT, a3.q(Boolean.valueOf(task.isSuccessful())), (com.pokerstars.mf.f[]) null, C0378c.f26173l, 4, (Object) null);
        if (task.isSuccessful()) {
            firebaseRemoteConfig.activate().addOnCompleteListener(new b(firebaseRemoteConfig));
        }
    }

    /* access modifiers changed from: private */
    public static final void f(FirebaseRemoteConfig firebaseRemoteConfig, Task task) {
        a3.J(a3.f30956a, firebaseRemoteConfig, com.pokerstars.mf.f.RCFG_CLIENT, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d(task), 6, (Object) null);
    }

    @NotNull
    public final String c() {
        String str;
        boolean z10;
        if (f26170b) {
            str = r.L(RemoteConfigKt.getRemoteConfig(Firebase.INSTANCE).getString(WebComponentsConstants.CONNECT), "\\n", "\n", false, 4, (Object) null);
        } else {
            str = "";
        }
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.RCFG_CLIENT, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(str), 6, (Object) null);
        } else {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.RCFG_CLIENT, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, b.f26172l, 6, (Object) null);
        }
        return str;
    }

    public final void d() {
        if (!f26170b) {
            f26170b = true;
            FirebaseRemoteConfig remoteConfig = RemoteConfigKt.getRemoteConfig(Firebase.INSTANCE);
            remoteConfig.setConfigSettingsAsync(RemoteConfigKt.remoteConfigSettings(f.f26179l));
            remoteConfig.fetch().addOnCompleteListener(new a(remoteConfig));
            remoteConfig.addOnConfigUpdateListener(new e(remoteConfig));
        }
    }
}
