package x2;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.p;
import org.jetbrains.annotations.NotNull;

public abstract class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f16100a = new b((DefaultConstructorMarker) null);

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        public final c a(@NotNull Context context) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AdServicesInfo.version=");
            t2.a aVar = t2.a.f15014a;
            sb2.append(aVar.a());
            Log.d("MeasurementManager", sb2.toString());
            if (aVar.a() >= 5) {
                return new a(context);
            }
            return null;
        }
    }

    public abstract Object a(@NotNull a aVar, @NotNull d<? super Unit> dVar);

    public abstract Object b(@NotNull d<? super Integer> dVar);

    public abstract Object c(@NotNull Uri uri, InputEvent inputEvent, @NotNull d<? super Unit> dVar);

    public abstract Object d(@NotNull Uri uri, @NotNull d<? super Unit> dVar);

    public abstract Object e(@NotNull d dVar, @NotNull d<? super Unit> dVar2);

    public abstract Object f(@NotNull e eVar, @NotNull d<? super Unit> dVar);

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    private static final class a extends c {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final MeasurementManager f16101b;

        public a(@NotNull MeasurementManager measurementManager) {
            this.f16101b = measurementManager;
        }

        /* access modifiers changed from: private */
        public final DeletionRequest k(a aVar) {
            new DeletionRequest.Builder();
            throw null;
        }

        /* access modifiers changed from: private */
        public final WebSourceRegistrationRequest l(d dVar) {
            throw null;
        }

        /* access modifiers changed from: private */
        public final WebTriggerRegistrationRequest m(e eVar) {
            throw null;
        }

        public Object a(@NotNull a aVar, @NotNull d<? super Unit> dVar) {
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            this.f16101b.deleteRegistrations(k(aVar), new b(), androidx.core.os.p.a(pVar));
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            if (z10 == d.f()) {
                return z10;
            }
            return Unit.f39065a;
        }

        public Object b(@NotNull d<? super Integer> dVar) {
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            this.f16101b.getMeasurementApiStatus(new b(), androidx.core.os.p.a(pVar));
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            return z10;
        }

        public Object c(@NotNull Uri uri, InputEvent inputEvent, @NotNull d<? super Unit> dVar) {
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            this.f16101b.registerSource(uri, inputEvent, new b(), androidx.core.os.p.a(pVar));
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            if (z10 == d.f()) {
                return z10;
            }
            return Unit.f39065a;
        }

        public Object d(@NotNull Uri uri, @NotNull d<? super Unit> dVar) {
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            this.f16101b.registerTrigger(uri, new b(), androidx.core.os.p.a(pVar));
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            if (z10 == d.f()) {
                return z10;
            }
            return Unit.f39065a;
        }

        public Object e(@NotNull d dVar, @NotNull d<? super Unit> dVar2) {
            p pVar = new p(c.d(dVar2), 1);
            pVar.C();
            this.f16101b.registerWebSource(l(dVar), new b(), androidx.core.os.p.a(pVar));
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar2);
            }
            if (z10 == d.f()) {
                return z10;
            }
            return Unit.f39065a;
        }

        public Object f(@NotNull e eVar, @NotNull d<? super Unit> dVar) {
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            this.f16101b.registerWebTrigger(m(eVar), new b(), androidx.core.os.p.a(pVar));
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            if (z10 == d.f()) {
                return z10;
            }
            return Unit.f39065a;
        }

        public a(@NotNull Context context) {
            this((MeasurementManager) context.getSystemService(MeasurementManager.class));
        }
    }
}
