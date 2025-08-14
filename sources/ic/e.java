package ic;

import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.metrics.Trace;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f26182a = new e();

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f26183l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f26184m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ Trace f26185n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, String str2, Trace trace) {
            super(0);
            this.f26183l = str;
            this.f26184m = str2;
            this.f26185n = trace;
        }

        @NotNull
        public final String invoke() {
            String str = this.f26183l;
            String str2 = this.f26184m;
            Trace trace = this.f26185n;
            return "setAttribute   [" + str + ", " + str2 + "]  for trace=" + trace;
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f26186l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Trace f26187m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(f fVar, Trace trace) {
            super(0);
            this.f26186l = fVar;
            this.f26187m = trace;
        }

        @NotNull
        public final String invoke() {
            String traceTypeName = this.f26186l.getTraceTypeName();
            Trace trace = this.f26187m;
            return "startTrace for " + traceTypeName + "  trace=" + trace;
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Trace f26188l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(Trace trace) {
            super(0);
            this.f26188l = trace;
        }

        @NotNull
        public final String invoke() {
            Trace trace = this.f26188l;
            return "stopTrace  trace=" + trace;
        }
    }

    private e() {
    }

    public final void a(@NotNull Trace trace, @NotNull String str, @NotNull String str2) {
        a3.f(a3.f30956a, this, (f) null, (com.pokerstars.mf.e) null, (f[]) null, new a(str, str2, trace), 7, (Object) null);
        trace.putAttribute(str, str2);
    }

    @NotNull
    public final Trace b(@NotNull f fVar) {
        Trace startTrace = FirebasePerformance.startTrace(fVar.getTraceTypeName());
        a3.f(a3.f30956a, this, (f) null, (com.pokerstars.mf.e) null, (f[]) null, new b(fVar, startTrace), 7, (Object) null);
        return startTrace;
    }

    public final void c(@NotNull Trace trace) {
        a3.f(a3.f30956a, this, (f) null, (com.pokerstars.mf.e) null, (f[]) null, new c(trace), 7, (Object) null);
        trace.stop();
    }
}
