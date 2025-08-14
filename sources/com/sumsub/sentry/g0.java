package com.sumsub.sentry;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import sk.m;
import wn.j;
import wn.r;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0006%B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001eB%\b\u0017\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001d\u0010#J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J!\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nHÇ\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u000eJ#\u0010\u0006\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0011J\u001b\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0006\u0010\u001b\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/sumsub/sentry/g0;", "Lcom/sumsub/log/cacher/a;", "Lcom/sumsub/sentry/v;", "", "bytes", "", "a", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "value", "(Lcom/sumsub/sentry/v;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/io/OutputStream;", "outputStream", "(Lcom/sumsub/sentry/v;Ljava/io/OutputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/io/InputStream;", "inputStream", "(Ljava/io/InputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "Ljava/lang/String;", "url", "Lokhttp3/OkHttpClient;", "b", "Lsk/m;", "()Lokhttp3/OkHttpClient;", "sentryOkHttpClient", "<init>", "(Ljava/lang/String;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "c", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class g0 implements com.sumsub.log.cacher.a<v> {
    @NotNull
    public static final c Companion = new c((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f32834c = "SentrySink";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f32835a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f32836b;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentrySink.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/g0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<g0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32837a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32838b;

        static {
            a aVar = new a();
            f32837a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentrySink", aVar, 1);
            pluginGeneratedSerialDescriptor.k(ImagesContract.URL, false);
            f32838b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public g0 deserialize(@NotNull e eVar) {
            String str;
            f descriptor = getDescriptor();
            yn.c b10 = eVar.b(descriptor);
            int i10 = 1;
            if (b10.o()) {
                str = b10.m(descriptor, 0);
            } else {
                str = null;
                int i11 = 0;
                while (i10 != 0) {
                    int n10 = b10.n(descriptor);
                    if (n10 == -1) {
                        i10 = 0;
                    } else if (n10 == 0) {
                        str = b10.m(descriptor, 0);
                        i11 |= 1;
                    } else {
                        throw new r(n10);
                    }
                }
                i10 = i11;
            }
            b10.c(descriptor);
            return new g0(i10, str, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            return new wn.c[]{e2.f43502a};
        }

        @NotNull
        public f getDescriptor() {
            return f32838b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull g0 g0Var) {
            f descriptor = getDescriptor();
            yn.d b10 = fVar.b(descriptor);
            g0.a(g0Var, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends t implements Function0<OkHttpClient> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f32839a = new b();

        b() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final OkHttpClient invoke() {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            return builder.callTimeout(30, timeUnit).connectTimeout(30, timeUnit).readTimeout(30, timeUnit).writeTimeout(30, timeUnit).pingInterval(20, timeUnit).build();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/g0$c;", "", "Lwn/c;", "Lcom/sumsub/sentry/g0;", "serializer", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<g0> serializer() {
            return a.f32837a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lokhttp3/OkHttpClient;", "a", "()Lokhttp3/OkHttpClient;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<OkHttpClient> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f32840a = new d();

        d() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final OkHttpClient invoke() {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            return builder.callTimeout(30, timeUnit).connectTimeout(30, timeUnit).readTimeout(30, timeUnit).writeTimeout(30, timeUnit).pingInterval(20, timeUnit).build();
        }
    }

    public /* synthetic */ g0(int i10, String str, z1 z1Var) {
        if (1 != (i10 & 1)) {
            p1.a(i10, 1, a.f32837a.getDescriptor());
        }
        this.f32835a = str;
        this.f32836b = o.a(b.f32839a);
    }

    public static final void a(@NotNull g0 g0Var, @NotNull yn.d dVar, @NotNull f fVar) {
        dVar.y(fVar, 0, g0Var.f32835a);
    }

    public g0(@NotNull String str) {
        this.f32835a = str;
        this.f32836b = o.a(d.f32840a);
    }

    private final OkHttpClient a() {
        return (OkHttpClient) this.f32836b.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0028, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0024, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0025, code lost:
        al.c.a(r0, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.sumsub.sentry.v r3, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r4) {
        /*
            r2 = this;
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            java.util.zip.GZIPOutputStream r0 = new java.util.zip.GZIPOutputStream
            r0.<init>(r4)
            com.sumsub.sentry.m r1 = com.sumsub.sentry.m.f32910a     // Catch:{ all -> 0x0022 }
            r1.a(r3, r0)     // Catch:{ all -> 0x0022 }
            kotlin.Unit r3 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0022 }
            r3 = 0
            al.c.a(r0, r3)
            byte[] r3 = r4.toByteArray()
            boolean r3 = r2.a(r3)
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r3
        L_0x0022:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0024 }
        L_0x0024:
            r4 = move-exception
            al.c.a(r0, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.g0.a(com.sumsub.sentry.v, kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull v vVar, @NotNull OutputStream outputStream, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        m.f32910a.a(vVar, outputStream);
        return Unit.f39065a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        al.c.a(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0032, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.io.InputStream r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
            java.lang.String r1 = "SentrySink"
            java.lang.String r2 = "Resend envelope from cache"
            r3 = 0
            r4 = 4
            r5 = 0
            wg.a.a(r0, r1, r2, r3, r4, r5)
            java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0033 }
            r8.<init>()     // Catch:{ Exception -> 0x0033 }
            java.util.zip.GZIPOutputStream r0 = new java.util.zip.GZIPOutputStream     // Catch:{ Exception -> 0x0033 }
            r0.<init>(r8)     // Catch:{ Exception -> 0x0033 }
            r1 = 0
            byte[] r7 = al.b.c(r7)     // Catch:{ all -> 0x002c }
            r0.write(r7)     // Catch:{ all -> 0x002c }
            kotlin.Unit r7 = kotlin.Unit.f39065a     // Catch:{ all -> 0x002c }
            al.c.a(r0, r1)     // Catch:{ Exception -> 0x0033 }
            byte[] r7 = r8.toByteArray()     // Catch:{ Exception -> 0x0033 }
            boolean r7 = r6.a(r7)     // Catch:{ Exception -> 0x0033 }
            goto L_0x0050
        L_0x002c:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x002e }
        L_0x002e:
            r8 = move-exception
            al.c.a(r0, r7)     // Catch:{ Exception -> 0x0033 }
            throw r8     // Catch:{ Exception -> 0x0033 }
        L_0x0033:
            r7 = move-exception
            com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r1 = "Can't resend envelope from cache: "
            r8.append(r1)
            r8.append(r7)
            java.lang.String r2 = r8.toString()
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r1 = "SentrySink"
            wg.a.a(r0, r1, r2, r3, r4, r5)
            r7 = 0
        L_0x0050:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.g0.a(java.io.InputStream, kotlin.coroutines.d):java.lang.Object");
    }

    private final boolean a(byte[] bArr) {
        try {
            Request.Builder builder = new Request.Builder();
            return FirebasePerfOkHttpClient.execute(a().newCall(builder.url(this.f32835a + "api/2/envelope/").header("Content-Encoding", "gzip").header("Accept", "application/json").header("Connection", "close").header("User-Agent", "1.27.1").header("X-Sentry-Auth", "Sentry sentry_version=7,sentry_client=1.27.1,sentry_key=5ed67192b2104fb682468a5be4dee5da").post(RequestBody.Companion.create$default(RequestBody.Companion, bArr, MediaType.Companion.get("application/x-sentry-envelope"), 0, 0, 6, (Object) null)).build())).isSuccessful();
        } catch (Exception unused) {
            return false;
        }
    }
}
