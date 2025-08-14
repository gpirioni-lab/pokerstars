package com.sumsub.sns.core.domain;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00052\u00020\u0001:\u0002\u0005\tB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0005\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/domain/c;", "", "Landroid/content/Context;", "context", "", "a", "enabledInConfig", "Lcom/sumsub/sns/core/domain/c$b;", "Lcom/sumsub/sns/core/domain/g;", "b", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final a f34496a = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/domain/c$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final boolean a(Context context) {
        if (context == null) {
            d.a(d.f34519a, "FaceDetectorFactory", "@isGooglePlayServicesAvailable, Context is null", (Throwable) null, 4, (Object) null);
            return false;
        }
        try {
            boolean z10 = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0;
            d dVar = d.f34519a;
            d.a(dVar, "FaceDetectorFactory", "@isGooglePlayServicesAvailable, Has connection to GP Services: " + z10, (Throwable) null, 4, (Object) null);
            return z10;
        } catch (Throwable th2) {
            d.f34519a.a("FaceDetectorFactory", "@isGooglePlayServicesAvailable, Failed to check GP Services", th2);
            return false;
        }
    }

    @NotNull
    public final g b(Context context) {
        b a10 = a();
        if (a10.d() && context != null) {
            d.a(d.f34519a, "FaceDetectorFactory", "Using TensorFlow Face detector", (Throwable) null, 4, (Object) null);
            return new h(context.getApplicationContext());
        } else if (a(context, a10.c())) {
            d.a(d.f34519a, "FaceDetectorFactory", "MLKit is disabled. Using native Face detector", (Throwable) null, 4, (Object) null);
            return new f();
        } else {
            try {
                Class.forName("com.google.mlkit.vision.face.FaceDetection");
                d.a(d.f34519a, "FaceDetectorFactory", "Using MLKit Face detector", (Throwable) null, 4, (Object) null);
                return new e();
            } catch (Throwable th2) {
                d.f34519a.a("FaceDetectorFactory", "Using native Face detector", th2);
                return new f();
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/core/domain/c$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Z", "c", "()Z", "mlKit", "b", "d", "tflow", "<init>", "(ZZ)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f34497a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f34498b;

        public b() {
            this(false, false, 3, (DefaultConstructorMarker) null);
        }

        public b(boolean z10, boolean z11) {
            this.f34497a = z10;
            this.f34498b = z11;
        }

        public final boolean c() {
            return this.f34497a;
        }

        public final boolean d() {
            return this.f34498b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f34497a == bVar.f34497a && this.f34498b == bVar.f34498b;
        }

        public int hashCode() {
            boolean z10 = this.f34497a;
            boolean z11 = true;
            if (z10) {
                z10 = true;
            }
            int i10 = (z10 ? 1 : 0) * true;
            boolean z12 = this.f34498b;
            if (!z12) {
                z11 = z12;
            }
            return i10 + (z11 ? 1 : 0);
        }

        @NotNull
        public String toString() {
            return "FaceDetectorConfig(mlKit=" + this.f34497a + ", tflow=" + this.f34498b + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r10 = r10.toLowerCase(java.util.Locale.ROOT);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean a(android.content.Context r9, boolean r10) {
        /*
            r8 = this;
            com.sumsub.sns.core.domain.d r6 = com.sumsub.sns.core.domain.d.f34519a
            java.lang.String r1 = "FaceDetectorFactory"
            java.lang.String r2 = "@isMlKitDisabled, Checking is MLKit disabled"
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r6
            com.sumsub.sns.core.domain.d.a(r0, r1, r2, r3, r4, r5)
            r7 = 1
            if (r10 != 0) goto L_0x001c
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r1 = "FaceDetectorFactory"
            java.lang.String r2 = "@isMlKitDisabled, MLKit disabled with FF"
            r0 = r6
            com.sumsub.sns.core.domain.d.a(r0, r1, r2, r3, r4, r5)
            return r7
        L_0x001c:
            java.lang.String r10 = android.os.Build.MANUFACTURER
            r0 = 0
            if (r10 == 0) goto L_0x0035
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r10 = r10.toLowerCase(r1)
            if (r10 == 0) goto L_0x0035
            r1 = 2
            r2 = 0
            java.lang.String r3 = "huawei"
            boolean r10 = kotlin.text.s.W(r10, r3, r0, r1, r2)
            if (r10 != r7) goto L_0x0035
            r10 = 1
            goto L_0x0036
        L_0x0035:
            r10 = 0
        L_0x0036:
            if (r10 == 0) goto L_0x0044
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r1 = "FaceDetectorFactory"
            java.lang.String r2 = "@isMlKitDisabled, manufacturer is Huawei"
            r0 = r6
            com.sumsub.sns.core.domain.d.a(r0, r1, r2, r3, r4, r5)
            return r7
        L_0x0044:
            boolean r9 = r8.a(r9)
            if (r9 != 0) goto L_0x0056
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r1 = "FaceDetectorFactory"
            java.lang.String r2 = "@isMlKitDisabled, no connection to GP Services"
            r0 = r6
            com.sumsub.sns.core.domain.d.a(r0, r1, r2, r3, r4, r5)
            return r7
        L_0x0056:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.c.a(android.content.Context, boolean):boolean");
    }

    private final b a() {
        try {
            JSONObject jSONObject = new JSONObject(com.sumsub.ff.a.f32415a.e().f());
            return new b(jSONObject.optBoolean("mlkit", false), jSONObject.optBoolean("tflow", false));
        } catch (Exception e10) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            com.sumsub.log.b.b(aVar, "FaceDetectorFactory", "Failed to parse config: " + com.sumsub.ff.a.f32415a.e().f(), e10);
            return new b(false, false, 3, (DefaultConstructorMarker) null);
        }
    }
}
