package pc;

import android.annotation.SuppressLint;
import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import gf.f;
import gf.m;
import gf.q;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"VisibleForTests"})
public final class a implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final GoogleAnalytics f27666a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f27667b;

    /* renamed from: pc.a$a  reason: collision with other inner class name */
    public static final class C0413a implements gf.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final HitBuilders.ScreenViewBuilder f27668a = new HitBuilders.ScreenViewBuilder();

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Tracker f27669b;

        /* renamed from: pc.a$a$a  reason: collision with other inner class name */
        public static final class C0414a implements gf.c {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final HitBuilders.EventBuilder f27670a = new HitBuilders.EventBuilder();

            C0414a() {
            }

            @NotNull
            public gf.c a(@NotNull String str) {
                this.f27670a.setCategory(str);
                return this;
            }

            @NotNull
            public gf.c b(@NotNull String str) {
                this.f27670a.setLabel(str);
                return this;
            }

            @NotNull
            public Map<String, String> build() {
                return this.f27670a.build();
            }

            @NotNull
            public gf.c c(@NotNull String str) {
                this.f27670a.setAction(str);
                return this;
            }

            @NotNull
            public gf.c d(long j10) {
                this.f27670a.setValue(j10);
                return this;
            }
        }

        /* renamed from: pc.a$a$b */
        public static final class b implements m {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ C0413a f27671a;

            b(C0413a aVar) {
                this.f27671a = aVar;
            }

            public void a(int i10, @NotNull String str) {
                this.f27671a.h().setCustomDimension(i10, str);
            }

            @NotNull
            public Map<String, String> build() {
                return this.f27671a.h().build();
            }
        }

        /* renamed from: pc.a$a$c */
        public static final class c implements q {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final HitBuilders.TimingBuilder f27672a = new HitBuilders.TimingBuilder();

            c() {
            }

            @NotNull
            public q a(@NotNull String str) {
                this.f27672a.setCategory(str);
                return this;
            }

            @NotNull
            public q b(@NotNull String str) {
                this.f27672a.setLabel(str);
                return this;
            }

            @NotNull
            public Map<String, String> build() {
                return this.f27672a.build();
            }
        }

        C0413a(Tracker tracker) {
            this.f27669b = tracker;
        }

        public void a(@NotNull String str) {
            this.f27669b.setScreenName(str);
        }

        @NotNull
        public q b() {
            return new c();
        }

        @NotNull
        public gf.c c() {
            return new C0414a();
        }

        @NotNull
        public m d() {
            return new b(this);
        }

        public void e(boolean z10) {
            this.f27669b.enableExceptionReporting(z10);
        }

        public void f(boolean z10) {
            this.f27669b.enableAutoActivityTracking(z10);
        }

        public void g(@NotNull Map<String, String> map) {
            this.f27669b.send(map);
        }

        public String get(@NotNull String str) {
            return this.f27669b.get(str);
        }

        @NotNull
        public final HitBuilders.ScreenViewBuilder h() {
            return this.f27668a;
        }
    }

    public a(@NotNull Context context) {
        GoogleAnalytics instance = GoogleAnalytics.getInstance(context);
        this.f27666a = instance;
        this.f27667b = instance.getAppOptOut();
    }

    public void a(int i10) {
        this.f27666a.setLocalDispatchPeriod(i10);
    }

    @NotNull
    public gf.a b(@NotNull String str) {
        return new C0413a(this.f27666a.newTracker(str));
    }

    public boolean c() {
        return this.f27667b;
    }

    public void d(boolean z10) {
        this.f27666a.setAppOptOut(z10);
    }
}
