package com.sumsub.ml.badphotos;

import android.content.Context;
import android.graphics.Bitmap;
import com.sumsub.ml.core.a;
import com.sumsub.ml.core.c;
import com.sumsub.sns.core.data.model.DocumentType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 32\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00014B/\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\u0006\u0010\u0019\u001a\u00020\u0014\u0012\u0006\u0010\u001f\u001a\u00020\u001a\u0012\u0006\u0010$\u001a\u00020\f\u0012\u0006\u0010&\u001a\u00020\u001a¢\u0006\u0004\b1\u00102J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0014J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\u00020\f8\u0014X\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010&\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b%\u0010\u001eR&\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00050\u00050\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010(R\u001a\u0010.\u001a\u00020*8\u0014X\u0004¢\u0006\f\n\u0004\b\u001d\u0010+\u001a\u0004\b,\u0010-R\u001a\u00100\u001a\u00020\u001a8\u0014XD¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b/\u0010\u001e¨\u00065"}, d2 = {"Lcom/sumsub/ml/badphotos/a;", "Lcom/sumsub/ml/core/b;", "Landroid/graphics/Bitmap;", "Lcom/sumsub/ml/badphotos/models/a;", "input", "", "", "a", "(Landroid/graphics/Bitmap;)[Ljava/lang/Object;", "", "", "f", "", "executionTimeMs", "Landroid/content/Context;", "h", "Landroid/content/Context;", "l", "()Landroid/content/Context;", "context", "Lokhttp3/OkHttpClient;", "i", "Lokhttp3/OkHttpClient;", "o", "()Lokhttp3/OkHttpClient;", "okHttpClient", "", "j", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "modelUrl", "k", "J", "c", "()J", "executionTimeoutMs", "m", "modelName", "", "[[[[F", "output", "Lcom/sumsub/ml/core/a;", "Lcom/sumsub/ml/core/a;", "e", "()Lcom/sumsub/ml/core/a;", "mlModel", "g", "solutionName", "<init>", "(Landroid/content/Context;Lokhttp3/OkHttpClient;Ljava/lang/String;JLjava/lang/String;)V", "p", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a extends com.sumsub.ml.core.b<Bitmap, com.sumsub.ml.badphotos.models.a> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final b f32500p = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final C0502a f32501r = new C0502a();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Context f32502h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final OkHttpClient f32503i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f32504j;

    /* renamed from: k  reason: collision with root package name */
    private final long f32505k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final String f32506l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final float[][][][] f32507m = {new float[][][]{new float[][]{new float[]{0.0f}}, new float[][]{new float[]{0.0f}}}};
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final com.sumsub.ml.core.a f32508n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final String f32509o;

    @Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0004\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"com/sumsub/ml/badphotos/a$a", "Lcom/sumsub/ml/core/c;", "Landroid/graphics/Bitmap;", "Lcom/sumsub/ml/badphotos/models/a;", "input", "Lcom/sumsub/ml/core/c$a;", "a", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/d;)Ljava/lang/Object;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.ml.badphotos.a$a  reason: collision with other inner class name */
    public static final class C0502a implements c<Bitmap, com.sumsub.ml.badphotos.models.a> {
        C0502a() {
        }

        public Object a(@NotNull Bitmap bitmap, @NotNull d<? super c.a<com.sumsub.ml.badphotos.models.a>> dVar) {
            return new c.a.b();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000=\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u000e\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J2\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/sumsub/ml/badphotos/a$b;", "", "Landroid/content/Context;", "context", "Lokhttp3/OkHttpClient;", "okHttpClient", "", "baseUrl", "Lcom/sumsub/sns/core/data/model/DocumentType;", "documentType", "Lcom/sumsub/ml/core/c;", "Landroid/graphics/Bitmap;", "Lcom/sumsub/ml/badphotos/models/a;", "a", "com/sumsub/ml/badphotos/a$a", "NOOP_DETECTOR", "Lcom/sumsub/ml/badphotos/a$a;", "", "TARGET_SIZE", "I", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<Bitmap, com.sumsub.ml.badphotos.models.a> a(@NotNull Context context, @NotNull OkHttpClient okHttpClient, @NotNull String str, @NotNull DocumentType documentType) {
            b a10 = b.f32510i.a();
            if (!a10.k() || !a10.j().contains(documentType.c())) {
                return a.f32501r;
            }
            return new a(context, okHttpClient, str + "resources/embeddedModels/" + a10.p(), a10.l(), a10.p());
        }
    }

    public a(@NotNull Context context, @NotNull OkHttpClient okHttpClient, @NotNull String str, long j10, @NotNull String str2) {
        this.f32502h = context;
        this.f32503i = okHttpClient;
        this.f32504j = str;
        this.f32505k = j10;
        this.f32506l = str2;
        this.f32508n = new a.c(context, okHttpClient, str);
        this.f32509o = "Unsatisfactory photos detector";
    }

    /* access modifiers changed from: protected */
    public long c() {
        return this.f32505k;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public com.sumsub.ml.core.a e() {
        return this.f32508n;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Map<Integer, Object> f() {
        HashMap hashMap = new HashMap();
        hashMap.put(0, this.f32507m);
        return hashMap;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String g() {
        return this.f32509o;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Object[] a(@NotNull Bitmap bitmap) {
        return new Object[]{((com.sumsub.ml.core.buffer.a) new com.sumsub.ml.core.pipeline.core.a(new com.sumsub.ml.core.pipeline.c(512, 512, true, false)).a(new com.sumsub.ml.core.pipeline.a()).a(new com.sumsub.ml.badphotos.pipeline.a(this.f32502h)).a(bitmap)).a()};
    }

    /* access modifiers changed from: protected */
    @NotNull
    public com.sumsub.ml.badphotos.models.a a(@NotNull Bitmap bitmap, long j10) {
        return new com.sumsub.ml.badphotos.models.a(this.f32506l, this.f32507m[0][0][0][0], j10);
    }
}
