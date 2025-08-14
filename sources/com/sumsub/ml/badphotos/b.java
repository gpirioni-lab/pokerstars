package com.sumsub.ml.badphotos;

import androidx.privacysandbox.ads.adservices.topics.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\r\b\b\u0018\u0000 #2\u00020\u0001:\u0001\tB]\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0013\u0012\b\b\u0002\u0010!\u001a\u00020\u001c\u0012\b\b\u0002\u0010$\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020%\u0012\b\b\u0002\u0010/\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b#\u0010\fR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/sumsub/ml/badphotos/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Z", "k", "()Z", "enabled", "b", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "model", "", "c", "F", "m", "()F", "highQualityThreshold", "d", "n", "lowQualityThreshold", "", "e", "J", "l", "()J", "executionTimeoutMs", "f", "i", "allowCache", "", "g", "Ljava/util/List;", "j", "()Ljava/util/List;", "allowedSteps", "h", "I", "o", "()I", "maxBlockedAttemptsCount", "<init>", "(ZLjava/lang/String;FFJZLjava/util/List;I)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f32510i = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f32511a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f32512b;

    /* renamed from: c  reason: collision with root package name */
    private final float f32513c;

    /* renamed from: d  reason: collision with root package name */
    private final float f32514d;

    /* renamed from: e  reason: collision with root package name */
    private final long f32515e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f32516f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<String> f32517g;

    /* renamed from: h  reason: collision with root package name */
    private final int f32518h;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/sumsub/ml/badphotos/b$a;", "", "Lcom/sumsub/ml/badphotos/b;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a() {
            String f10 = com.sumsub.ff.a.f32415a.n().f();
            if (f10 == null) {
                return new b(false, (String) null, 0.0f, 0.0f, 0, false, (List) null, 0, 255, (DefaultConstructorMarker) null);
            }
            try {
                JSONObject jSONObject = new JSONObject(f10).getJSONObject("android_v127");
                JSONArray jSONArray = jSONObject.getJSONArray("allowed_steps");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    arrayList.add(jSONArray.getString(i10));
                }
                b bVar = new b(jSONObject.getBoolean("enabled"), jSONObject.getString("model"), Float.parseFloat(jSONObject.getString("high_quality_threshold")), Float.parseFloat(jSONObject.getString("low_quality_threshold")), jSONObject.getLong("execution_timeout_ms"), jSONObject.getBoolean("allow_cache"), arrayList, jSONObject.getInt("max_blocked_attempts"));
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                wg.a.a(aVar, "BadPhotosDetectorFeature", "Parsed FF: " + bVar, (Throwable) null, 4, (Object) null);
                return bVar;
            } catch (Throwable th2) {
                com.sumsub.log.b.b(com.sumsub.log.a.f32454a, "BadPhotosDetectorFeature", "Failed to parse badPhotoDetectorConfig FF", th2);
                return new b(false, (String) null, 0.0f, 0.0f, 0, false, (List) null, 0, 255, (DefaultConstructorMarker) null);
            }
        }
    }

    public b() {
        this(false, (String) null, 0.0f, 0.0f, 0, false, (List) null, 0, 255, (DefaultConstructorMarker) null);
    }

    public b(boolean z10, @NotNull String str, float f10, float f11, long j10, boolean z11, @NotNull List<String> list, int i10) {
        this.f32511a = z10;
        this.f32512b = str;
        this.f32513c = f10;
        this.f32514d = f11;
        this.f32515e = j10;
        this.f32516f = z11;
        this.f32517g = list;
        this.f32518h = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f32511a == bVar.f32511a && Intrinsics.a(this.f32512b, bVar.f32512b) && Intrinsics.a(Float.valueOf(this.f32513c), Float.valueOf(bVar.f32513c)) && Intrinsics.a(Float.valueOf(this.f32514d), Float.valueOf(bVar.f32514d)) && this.f32515e == bVar.f32515e && this.f32516f == bVar.f32516f && Intrinsics.a(this.f32517g, bVar.f32517g) && this.f32518h == bVar.f32518h;
    }

    public int hashCode() {
        boolean z10 = this.f32511a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int hashCode = (((((((((z10 ? 1 : 0) * true) + this.f32512b.hashCode()) * 31) + Float.floatToIntBits(this.f32513c)) * 31) + Float.floatToIntBits(this.f32514d)) * 31) + d.a(this.f32515e)) * 31;
        boolean z12 = this.f32516f;
        if (!z12) {
            z11 = z12;
        }
        return ((((hashCode + (z11 ? 1 : 0)) * 31) + this.f32517g.hashCode()) * 31) + this.f32518h;
    }

    public final boolean i() {
        return this.f32516f;
    }

    @NotNull
    public final List<String> j() {
        return this.f32517g;
    }

    public final boolean k() {
        return this.f32511a;
    }

    public final long l() {
        return this.f32515e;
    }

    public final float m() {
        return this.f32513c;
    }

    public final float n() {
        return this.f32514d;
    }

    public final int o() {
        return this.f32518h;
    }

    @NotNull
    public final String p() {
        return this.f32512b;
    }

    @NotNull
    public String toString() {
        return "BadPhotosDetectorFeature(enabled=" + this.f32511a + ", model=" + this.f32512b + ", highQualityThreshold=" + this.f32513c + ", lowQualityThreshold=" + this.f32514d + ", executionTimeoutMs=" + this.f32515e + ", allowCache=" + this.f32516f + ", allowedSteps=" + this.f32517g + ", maxBlockedAttemptsCount=" + this.f32518h + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ b(boolean r14, java.lang.String r15, float r16, float r17, long r18, boolean r20, java.util.List r21, int r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
        /*
            r13 = this;
            r0 = r23
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x0009
        L_0x0008:
            r1 = r14
        L_0x0009:
            r2 = r0 & 2
            if (r2 == 0) goto L_0x0010
            java.lang.String r2 = "unsatisfactory_photos_v1.tflite"
            goto L_0x0011
        L_0x0010:
            r2 = r15
        L_0x0011:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0018
            r3 = 1061158912(0x3f400000, float:0.75)
            goto L_0x001a
        L_0x0018:
            r3 = r16
        L_0x001a:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0022
            r4 = 1045220557(0x3e4ccccd, float:0.2)
            goto L_0x0024
        L_0x0022:
            r4 = r17
        L_0x0024:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x002b
            r5 = 3000(0xbb8, double:1.482E-320)
            goto L_0x002d
        L_0x002b:
            r5 = r18
        L_0x002d:
            r7 = r0 & 32
            r8 = 1
            if (r7 == 0) goto L_0x0034
            r7 = 1
            goto L_0x0036
        L_0x0034:
            r7 = r20
        L_0x0036:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x004b
            java.lang.String r9 = "IDENTITY"
            java.lang.String r10 = "IDENTITY2"
            java.lang.String r11 = "IDENTITY3"
            java.lang.String r12 = "IDENTITY4"
            java.lang.String[] r9 = new java.lang.String[]{r9, r10, r11, r12}
            java.util.List r9 = kotlin.collections.r.m(r9)
            goto L_0x004d
        L_0x004b:
            r9 = r21
        L_0x004d:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0052
            goto L_0x0054
        L_0x0052:
            r8 = r22
        L_0x0054:
            r14 = r13
            r15 = r1
            r16 = r2
            r17 = r3
            r18 = r4
            r19 = r5
            r21 = r7
            r22 = r9
            r23 = r8
            r14.<init>(r15, r16, r17, r18, r19, r21, r22, r23)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.ml.badphotos.b.<init>(boolean, java.lang.String, float, float, long, boolean, java.util.List, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
