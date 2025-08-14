package o0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

@RequiresApi
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final c f13130a;

    @RequiresApi
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final List<b> f13133a;

        /* renamed from: b  reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f13134b;

        /* renamed from: c  reason: collision with root package name */
        private final Executor f13135c;

        /* renamed from: d  reason: collision with root package name */
        private final int f13136d;

        /* renamed from: e  reason: collision with root package name */
        private a f13137e = null;

        /* renamed from: f  reason: collision with root package name */
        private CaptureRequest f13138f = null;

        b(int i10, @NonNull List<b> list, @NonNull Executor executor, @NonNull CameraCaptureSession.StateCallback stateCallback) {
            this.f13136d = i10;
            this.f13133a = Collections.unmodifiableList(new ArrayList(list));
            this.f13134b = stateCallback;
            this.f13135c = executor;
        }

        @Nullable
        public a a() {
            return this.f13137e;
        }

        @NonNull
        public Executor b() {
            return this.f13135c;
        }

        @NonNull
        public CameraCaptureSession.StateCallback c() {
            return this.f13134b;
        }

        @NonNull
        public List<b> d() {
            return this.f13133a;
        }

        @Nullable
        public Object e() {
            return null;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f13137e, bVar.f13137e) && this.f13136d == bVar.f13136d && this.f13133a.size() == bVar.f13133a.size()) {
                    for (int i10 = 0; i10 < this.f13133a.size(); i10++) {
                        if (!this.f13133a.get(i10).equals(bVar.f13133a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public int f() {
            return this.f13136d;
        }

        public void g(@NonNull a aVar) {
            if (this.f13136d != 1) {
                this.f13137e = aVar;
                return;
            }
            throw new UnsupportedOperationException("Method not supported for high speed session types");
        }

        public void h(@NonNull CaptureRequest captureRequest) {
            this.f13138f = captureRequest;
        }

        public int hashCode() {
            int i10;
            int hashCode = this.f13133a.hashCode() ^ 31;
            int i11 = (hashCode << 5) - hashCode;
            a aVar = this.f13137e;
            if (aVar == null) {
                i10 = 0;
            } else {
                i10 = aVar.hashCode();
            }
            int i12 = i10 ^ i11;
            return this.f13136d ^ ((i12 << 5) - i12);
        }
    }

    private interface c {
        @Nullable
        a a();

        @NonNull
        Executor b();

        @NonNull
        CameraCaptureSession.StateCallback c();

        @NonNull
        List<b> d();

        @Nullable
        Object e();

        int f();

        void g(@NonNull a aVar);

        void h(@NonNull CaptureRequest captureRequest);
    }

    public k(int i10, @NonNull List<b> list, @NonNull Executor executor, @NonNull CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f13130a = new b(i10, list, executor, stateCallback);
        } else {
            this.f13130a = new a(i10, list, executor, stateCallback);
        }
    }

    @RequiresApi
    @NonNull
    public static List<OutputConfiguration> h(@NonNull List<b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (b g10 : list) {
            arrayList.add((OutputConfiguration) g10.g());
        }
        return arrayList;
    }

    @RequiresApi
    static List<b> i(@NonNull List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (OutputConfiguration h10 : list) {
            arrayList.add(b.h(h10));
        }
        return arrayList;
    }

    @NonNull
    public Executor a() {
        return this.f13130a.b();
    }

    @Nullable
    public a b() {
        return this.f13130a.a();
    }

    @NonNull
    public List<b> c() {
        return this.f13130a.d();
    }

    public int d() {
        return this.f13130a.f();
    }

    @NonNull
    public CameraCaptureSession.StateCallback e() {
        return this.f13130a.c();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        return this.f13130a.equals(((k) obj).f13130a);
    }

    public void f(@NonNull a aVar) {
        this.f13130a.g(aVar);
    }

    public void g(@NonNull CaptureRequest captureRequest) {
        this.f13130a.h(captureRequest);
    }

    public int hashCode() {
        return this.f13130a.hashCode();
    }

    @Nullable
    public Object j() {
        return this.f13130a.e();
    }

    @RequiresApi
    private static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final SessionConfiguration f13131a;

        /* renamed from: b  reason: collision with root package name */
        private final List<b> f13132b;

        a(@NonNull Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f13131a = sessionConfiguration;
            this.f13132b = Collections.unmodifiableList(k.i(sessionConfiguration.getOutputConfigurations()));
        }

        public a a() {
            return a.b(this.f13131a.getInputConfiguration());
        }

        @NonNull
        public Executor b() {
            return this.f13131a.getExecutor();
        }

        @NonNull
        public CameraCaptureSession.StateCallback c() {
            return this.f13131a.getStateCallback();
        }

        @NonNull
        public List<b> d() {
            return this.f13132b;
        }

        @Nullable
        public Object e() {
            return this.f13131a;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            return Objects.equals(this.f13131a, ((a) obj).f13131a);
        }

        public int f() {
            return this.f13131a.getSessionType();
        }

        public void g(@NonNull a aVar) {
            this.f13131a.setInputConfiguration((InputConfiguration) aVar.a());
        }

        public void h(@NonNull CaptureRequest captureRequest) {
            this.f13131a.setSessionParameters(captureRequest);
        }

        public int hashCode() {
            return this.f13131a.hashCode();
        }

        a(int i10, @NonNull List<b> list, @NonNull Executor executor, @NonNull CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, k.h(list), executor, stateCallback));
        }
    }
}
