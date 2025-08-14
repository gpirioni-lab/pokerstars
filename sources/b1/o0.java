package b1;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.location.Location;
import android.media.MediaMuxer;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.e2;
import androidx.camera.core.impl.b2;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.r2;
import androidx.camera.core.impl.w2;
import androidx.camera.core.o3;
import androidx.camera.video.internal.encoder.f0;
import androidx.camera.video.internal.encoder.j1;
import androidx.camera.video.internal.encoder.k;
import androidx.camera.video.internal.encoder.k1;
import androidx.camera.video.internal.encoder.l;
import androidx.camera.video.internal.encoder.o;
import androidx.concurrent.futures.c;
import b1.l1;
import b1.m1;
import b1.q;
import b1.z0;
import com.google.auto.value.AutoValue;
import com.google.common.util.concurrent.ListenableFuture;
import d1.h;
import d1.n;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi
public final class o0 implements l1 {
    private static final Set<j> V = Collections.unmodifiableSet(EnumSet.of(j.PENDING_RECORDING, j.PENDING_PAUSED));
    private static final Set<j> W = Collections.unmodifiableSet(EnumSet.of(j.INITIALIZING, j.IDLING, j.RESETTING, j.STOPPING, j.ERROR));
    public static final w X;
    private static final n1 Y;
    private static final q Z;

    /* renamed from: a0  reason: collision with root package name */
    private static final Exception f7882a0 = new RuntimeException("The video frame producer became inactive before any data was received.");
    @VisibleForTesting

    /* renamed from: b0  reason: collision with root package name */
    static final o f7883b0 = new g0();

    /* renamed from: c0  reason: collision with root package name */
    private static final Executor f7884c0 = t0.a.f(t0.a.c());
    final b2<q> A;
    d1.h B = null;
    k C = null;
    k1 D = null;
    k E = null;
    k1 F = null;
    g G = g.INITIALIZING;
    @NonNull
    Uri H = Uri.EMPTY;
    long I = 0;
    long J = 0;
    @VisibleForTesting
    long K = 0;
    @VisibleForTesting
    long L = 0;
    long M = 0;
    int N = 1;
    Throwable O = null;
    androidx.camera.video.internal.encoder.h P = null;
    @NonNull
    final z0.c<androidx.camera.video.internal.encoder.h> Q = new z0.a(60);
    Throwable R = null;
    boolean S = false;
    l1.a T = l1.a.INACTIVE;
    private ScheduledFuture<?> U = null;

    /* renamed from: a  reason: collision with root package name */
    private final b2<z0> f7885a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f7886b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f7887c;

    /* renamed from: d  reason: collision with root package name */
    final Executor f7888d;

    /* renamed from: e  reason: collision with root package name */
    private final o f7889e;

    /* renamed from: f  reason: collision with root package name */
    private final o f7890f;

    /* renamed from: g  reason: collision with root package name */
    private final Object f7891g = new Object();

    /* renamed from: h  reason: collision with root package name */
    private j f7892h = j.INITIALIZING;

    /* renamed from: i  reason: collision with root package name */
    private j f7893i = null;

    /* renamed from: j  reason: collision with root package name */
    int f7894j = 0;

    /* renamed from: k  reason: collision with root package name */
    i f7895k = null;

    /* renamed from: l  reason: collision with root package name */
    i f7896l = null;

    /* renamed from: m  reason: collision with root package name */
    private long f7897m = 0;

    /* renamed from: n  reason: collision with root package name */
    private i f7898n = null;

    /* renamed from: o  reason: collision with root package name */
    private boolean f7899o;

    /* renamed from: p  reason: collision with root package name */
    boolean f7900p = false;

    /* renamed from: q  reason: collision with root package name */
    private o3.g f7901q = null;

    /* renamed from: r  reason: collision with root package name */
    private m f7902r = null;

    /* renamed from: s  reason: collision with root package name */
    final List<ListenableFuture<Void>> f7903s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    Integer f7904t = null;

    /* renamed from: u  reason: collision with root package name */
    Integer f7905u = null;

    /* renamed from: v  reason: collision with root package name */
    o3 f7906v;

    /* renamed from: w  reason: collision with root package name */
    w2 f7907w;

    /* renamed from: x  reason: collision with root package name */
    Surface f7908x = null;

    /* renamed from: y  reason: collision with root package name */
    Surface f7909y = null;

    /* renamed from: z  reason: collision with root package name */
    MediaMuxer f7910z = null;

    class a implements u0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d1.h f7911a;

        a(d1.h hVar) {
            this.f7911a = hVar;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
            e2.a("Recorder", String.format("Released audio source successfully: 0x%x", new Object[]{Integer.valueOf(this.f7911a.hashCode())}));
        }

        public void onFailure(@NonNull Throwable th2) {
            e2.a("Recorder", String.format("An error occurred while attempting to release audio source: 0x%x", new Object[]{Integer.valueOf(this.f7911a.hashCode())}));
        }
    }

    class b implements androidx.camera.video.internal.encoder.m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.a f7913b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ i f7914c;

        b(c.a aVar, i iVar) {
            this.f7913b = aVar;
            this.f7914c = iVar;
        }

        public void a(@NonNull k1 k1Var) {
            o0.this.D = k1Var;
        }

        public void b() {
            this.f7913b.c(null);
        }

        public void c(@NonNull androidx.camera.video.internal.encoder.h hVar) {
            o0 o0Var = o0.this;
            if (o0Var.f7910z != null) {
                try {
                    o0Var.E0(hVar, this.f7914c);
                    if (hVar != null) {
                        hVar.close();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            } else if (!o0Var.f7900p) {
                boolean z10 = false;
                androidx.camera.video.internal.encoder.h hVar2 = o0Var.P;
                if (hVar2 != null) {
                    z10 = true;
                    hVar2.close();
                    o0.this.P = null;
                }
                if (hVar.K()) {
                    o0 o0Var2 = o0.this;
                    o0Var2.P = hVar;
                    if (!o0Var2.F() || !o0.this.Q.isEmpty()) {
                        e2.a("Recorder", "Received video keyframe. Starting muxer...");
                        o0.this.q0(this.f7914c);
                        return;
                    } else if (z10) {
                        e2.a("Recorder", "Replaced cached video keyframe with newer keyframe.");
                        return;
                    } else {
                        e2.a("Recorder", "Cached video keyframe while we wait for first audio sample before starting muxer.");
                        return;
                    }
                } else {
                    if (z10) {
                        e2.a("Recorder", "Dropped cached keyframe since we have new video data and have not yet received audio data.");
                    }
                    e2.a("Recorder", "Dropped video data since muxer has not yet started and data is not a keyframe.");
                    o0.this.C.d();
                    hVar.close();
                    return;
                }
            } else {
                e2.a("Recorder", "Drop video data since recording is stopping.");
                hVar.close();
                return;
            }
            throw th;
        }

        public /* synthetic */ void d() {
            l.a(this);
        }

        public void e() {
        }

        public void f(@NonNull androidx.camera.video.internal.encoder.g gVar) {
            this.f7913b.f(gVar);
        }
    }

    class c implements h.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.core.util.a f7916a;

        c(androidx.core.util.a aVar) {
            this.f7916a = aVar;
        }

        public void a(boolean z10) {
            IllegalStateException illegalStateException;
            o0 o0Var = o0.this;
            if (o0Var.S != z10) {
                o0Var.S = z10;
                if (z10) {
                    illegalStateException = new IllegalStateException("The audio source has been silenced.");
                } else {
                    illegalStateException = null;
                }
                o0Var.R = illegalStateException;
                o0.this.B0();
                return;
            }
            e2.l("Recorder", "Audio source silenced transitions to the same state " + z10);
        }

        public void onError(@NonNull Throwable th2) {
            e2.d("Recorder", "Error occurred after audio source started.", th2);
            if (th2 instanceof d1.j) {
                this.f7916a.accept(th2);
            }
        }
    }

    class d implements androidx.camera.video.internal.encoder.m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.a f7918b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ androidx.core.util.a f7919c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ i f7920d;

        d(c.a aVar, androidx.core.util.a aVar2, i iVar) {
            this.f7918b = aVar;
            this.f7919c = aVar2;
            this.f7920d = iVar;
        }

        public void a(@NonNull k1 k1Var) {
            o0.this.F = k1Var;
        }

        public void b() {
            this.f7918b.c(null);
        }

        public void c(@NonNull androidx.camera.video.internal.encoder.h hVar) {
            o0 o0Var = o0.this;
            if (o0Var.G == g.DISABLED) {
                throw new AssertionError("Audio is not enabled but audio encoded data is produced.");
            } else if (o0Var.f7910z == null) {
                if (!o0Var.f7900p) {
                    o0Var.Q.b(new androidx.camera.video.internal.encoder.f(hVar));
                    if (o0.this.P != null) {
                        e2.a("Recorder", "Received audio data. Starting muxer...");
                        o0.this.q0(this.f7920d);
                    } else {
                        e2.a("Recorder", "Cached audio data while we wait for video keyframe before starting muxer.");
                    }
                } else {
                    e2.a("Recorder", "Drop audio data since recording is stopping.");
                }
                hVar.close();
                return;
            } else {
                try {
                    o0Var.D0(hVar, this.f7920d);
                    if (hVar != null) {
                        hVar.close();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }

        public /* synthetic */ void d() {
            l.a(this);
        }

        public void e() {
        }

        public void f(@NonNull androidx.camera.video.internal.encoder.g gVar) {
            if (o0.this.R == null) {
                this.f7919c.accept(gVar);
            }
        }
    }

    class e implements u0.c<List<Void>> {
        e() {
        }

        /* renamed from: a */
        public void onSuccess(@Nullable List<Void> list) {
            e2.a("Recorder", "Encodings end successfully.");
            o0 o0Var = o0.this;
            o0Var.w(o0Var.N, o0Var.O);
        }

        public void onFailure(@NonNull Throwable th2) {
            e2.a("Recorder", "Encodings end with error: " + th2);
            o0.this.w(6, th2);
        }
    }

    static /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7923a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f7924b;

        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(35:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x004f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0059 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0063 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0077 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0082 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x008d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0099 */
        static {
            /*
                b1.o0$g[] r0 = b1.o0.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f7924b = r0
                r1 = 1
                b1.o0$g r2 = b1.o0.g.ERROR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f7924b     // Catch:{ NoSuchFieldError -> 0x001d }
                b1.o0$g r3 = b1.o0.g.ACTIVE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f7924b     // Catch:{ NoSuchFieldError -> 0x0028 }
                b1.o0$g r4 = b1.o0.g.DISABLED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f7924b     // Catch:{ NoSuchFieldError -> 0x0033 }
                b1.o0$g r5 = b1.o0.g.IDLING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f7924b     // Catch:{ NoSuchFieldError -> 0x003e }
                b1.o0$g r6 = b1.o0.g.INITIALIZING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                b1.o0$j[] r5 = b1.o0.j.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f7923a = r5
                b1.o0$j r6 = b1.o0.j.STOPPING     // Catch:{ NoSuchFieldError -> 0x004f }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x004f }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004f }
            L_0x004f:
                int[] r1 = f7923a     // Catch:{ NoSuchFieldError -> 0x0059 }
                b1.o0$j r5 = b1.o0.j.RESETTING     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r1[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f7923a     // Catch:{ NoSuchFieldError -> 0x0063 }
                b1.o0$j r1 = b1.o0.j.PENDING_RECORDING     // Catch:{ NoSuchFieldError -> 0x0063 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0063 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0063 }
            L_0x0063:
                int[] r0 = f7923a     // Catch:{ NoSuchFieldError -> 0x006d }
                b1.o0$j r1 = b1.o0.j.PENDING_PAUSED     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f7923a     // Catch:{ NoSuchFieldError -> 0x0077 }
                b1.o0$j r1 = b1.o0.j.INITIALIZING     // Catch:{ NoSuchFieldError -> 0x0077 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0077 }
            L_0x0077:
                int[] r0 = f7923a     // Catch:{ NoSuchFieldError -> 0x0082 }
                b1.o0$j r1 = b1.o0.j.IDLING     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                int[] r0 = f7923a     // Catch:{ NoSuchFieldError -> 0x008d }
                b1.o0$j r1 = b1.o0.j.RECORDING     // Catch:{ NoSuchFieldError -> 0x008d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008d }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008d }
            L_0x008d:
                int[] r0 = f7923a     // Catch:{ NoSuchFieldError -> 0x0099 }
                b1.o0$j r1 = b1.o0.j.PAUSED     // Catch:{ NoSuchFieldError -> 0x0099 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0099 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0099 }
            L_0x0099:
                int[] r0 = f7923a     // Catch:{ NoSuchFieldError -> 0x00a5 }
                b1.o0$j r1 = b1.o0.j.ERROR     // Catch:{ NoSuchFieldError -> 0x00a5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a5 }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a5 }
            L_0x00a5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b1.o0.f.<clinit>():void");
        }
    }

    enum g {
        INITIALIZING,
        IDLING,
        DISABLED,
        ACTIVE,
        ERROR
    }

    @RequiresApi
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        private final q.a f7925a;

        /* renamed from: b  reason: collision with root package name */
        private Executor f7926b = null;

        /* renamed from: c  reason: collision with root package name */
        private o f7927c;

        /* renamed from: d  reason: collision with root package name */
        private o f7928d;

        public h() {
            o oVar = o0.f7883b0;
            this.f7927c = oVar;
            this.f7928d = oVar;
            this.f7925a = q.a();
        }

        @NonNull
        public o0 b() {
            return new o0(this.f7926b, this.f7925a.a(), this.f7927c, this.f7928d);
        }

        @NonNull
        public h d(@NonNull w wVar) {
            androidx.core.util.i.h(wVar, "The specified quality selector can't be null.");
            this.f7925a.b(new p0(wVar));
            return this;
        }
    }

    @RequiresApi
    @AutoValue
    static abstract class i implements AutoCloseable {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.camera.core.impl.utils.d f7929a = androidx.camera.core.impl.utils.d.b();

        /* renamed from: b  reason: collision with root package name */
        private final AtomicBoolean f7930b = new AtomicBoolean(false);

        /* renamed from: c  reason: collision with root package name */
        private final AtomicReference<d> f7931c = new AtomicReference<>((Object) null);

        /* renamed from: d  reason: collision with root package name */
        private final AtomicReference<c> f7932d = new AtomicReference<>((Object) null);

        /* renamed from: e  reason: collision with root package name */
        private final AtomicReference<androidx.core.util.a<Uri>> f7933e = new AtomicReference<>(new v0());

        class a implements c {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Context f7934a;

            a(Context context) {
                this.f7934a = context;
            }

            @NonNull
            public d1.h a(@NonNull h.g gVar, @NonNull Executor executor) throws d1.j {
                return new d1.h(gVar, executor, this.f7934a);
            }
        }

        class b implements c {
            b() {
            }

            @NonNull
            public d1.h a(@NonNull h.g gVar, @NonNull Executor executor) throws d1.j {
                return new d1.h(gVar, executor, (Context) null);
            }
        }

        private interface c {
            @NonNull
            d1.h a(@NonNull h.g gVar, @NonNull Executor executor) throws d1.j;
        }

        private interface d {
            @NonNull
            MediaMuxer a(int i10, @NonNull androidx.core.util.a<Uri> aVar) throws IOException;
        }

        i() {
        }

        private void D(@Nullable androidx.core.util.a<Uri> aVar, @NonNull Uri uri) {
            if (aVar != null) {
                this.f7929a.a();
                aVar.accept(uri);
                return;
            }
            throw new AssertionError("Recording " + this + " has already been finalized");
        }

        @NonNull
        static i E(@NonNull u uVar, long j10) {
            return new j(uVar.d(), uVar.c(), uVar.b(), uVar.f(), j10);
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ MediaMuxer b0(s sVar, ParcelFileDescriptor parcelFileDescriptor, int i10, androidx.core.util.a aVar) throws IOException {
            MediaMuxer mediaMuxer;
            MediaMuxer mediaMuxer2;
            Uri uri = Uri.EMPTY;
            if (sVar instanceof p) {
                File c10 = ((p) sVar).c();
                if (!h1.a.a(c10)) {
                    e2.l("Recorder", "Failed to create folder for " + c10.getAbsolutePath());
                }
                mediaMuxer = new MediaMuxer(c10.getAbsolutePath(), i10);
                uri = Uri.fromFile(c10);
            } else if (sVar instanceof o) {
                if (Build.VERSION.SDK_INT >= 26) {
                    mediaMuxer = e1.d.a(parcelFileDescriptor.getFileDescriptor(), i10);
                } else {
                    throw new IOException("MediaMuxer doesn't accept FileDescriptor as output destination.");
                }
            } else if (sVar instanceof r) {
                r rVar = (r) sVar;
                ContentValues contentValues = new ContentValues(rVar.e());
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 29) {
                    contentValues.put("is_pending", 1);
                }
                Uri insert = rVar.d().insert(rVar.c(), contentValues);
                if (insert != null) {
                    if (i11 < 26) {
                        String b10 = h1.a.b(rVar.d(), insert, "_data");
                        if (b10 != null) {
                            if (!h1.a.a(new File(b10))) {
                                e2.l("Recorder", "Failed to create folder for " + b10);
                            }
                            mediaMuxer2 = new MediaMuxer(b10, i10);
                        } else {
                            throw new IOException("Unable to get path from uri " + insert);
                        }
                    } else {
                        ParcelFileDescriptor openFileDescriptor = rVar.d().openFileDescriptor(insert, "rw");
                        mediaMuxer2 = e1.d.a(openFileDescriptor.getFileDescriptor(), i10);
                        openFileDescriptor.close();
                    }
                    uri = insert;
                    mediaMuxer = mediaMuxer2;
                } else {
                    throw new IOException("Unable to create MediaStore entry.");
                }
            } else {
                throw new AssertionError("Invalid output options type: " + sVar.getClass().getSimpleName());
            }
            aVar.accept(uri);
            return mediaMuxer;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void c0(r rVar, Uri uri) {
            if (!uri.equals(Uri.EMPTY)) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_pending", 0);
                rVar.d().update(uri, contentValues, (String) null, (String[]) null);
            }
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void f0(String str, Uri uri) {
            if (uri == null) {
                e2.c("Recorder", String.format("File scanning operation failed [path: %s]", new Object[]{str}));
                return;
            }
            e2.a("Recorder", String.format("File scan completed successfully [path: %s, URI: %s]", new Object[]{str, uri}));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void g0(r rVar, Context context, Uri uri) {
            if (!uri.equals(Uri.EMPTY)) {
                String b10 = h1.a.b(rVar.d(), uri, "_data");
                if (b10 != null) {
                    MediaScannerConnection.scanFile(context, new String[]{b10}, (String[]) null, new w0());
                    return;
                }
                e2.a("Recorder", "Skipping media scanner scan. Unable to retrieve file path from URI: " + uri);
            }
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void h0(ParcelFileDescriptor parcelFileDescriptor, Uri uri) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException e10) {
                e2.d("Recorder", "Failed to close dup'd ParcelFileDescriptor", e10);
            }
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void q0(Uri uri) {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void z0(m1 m1Var) {
            V().accept(m1Var);
        }

        /* access modifiers changed from: package-private */
        public void A(@NonNull Uri uri) {
            if (this.f7930b.get()) {
                D(this.f7933e.getAndSet((Object) null), uri);
            }
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public d1.h J0(@NonNull h.g gVar, @NonNull Executor executor) throws d1.j {
            if (Y()) {
                c andSet = this.f7932d.getAndSet((Object) null);
                if (andSet != null) {
                    return andSet.a(gVar, executor);
                }
                throw new AssertionError("One-time audio source creation has already occurred for recording " + this);
            }
            throw new AssertionError("Recording does not have audio enabled. Unable to create audio source for recording " + this);
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public abstract Executor L();

        /* access modifiers changed from: package-private */
        @NonNull
        public MediaMuxer T0(int i10, @NonNull androidx.core.util.a<Uri> aVar) throws IOException {
            if (this.f7930b.get()) {
                d andSet = this.f7931c.getAndSet((Object) null);
                if (andSet != null) {
                    return andSet.a(i10, aVar);
                }
                throw new AssertionError("One-time media muxer creation has already occurred for recording " + this);
            }
            throw new AssertionError("Recording " + this + " has not been initialized");
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public abstract androidx.core.util.a<m1> V();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract s W();

        /* access modifiers changed from: package-private */
        public abstract long X();

        /* access modifiers changed from: package-private */
        public void X0(@NonNull m1 m1Var) {
            if (Objects.equals(m1Var.c(), W())) {
                String str = "Sending VideoRecordEvent " + m1Var.getClass().getSimpleName();
                if (m1Var instanceof m1.a) {
                    m1.a aVar = (m1.a) m1Var;
                    if (aVar.i()) {
                        str = str + String.format(" [error: %s]", new Object[]{m1.a.g(aVar.h())});
                    }
                }
                e2.a("Recorder", str);
                if (L() != null && V() != null) {
                    try {
                        L().execute(new u0(this, m1Var));
                    } catch (RejectedExecutionException e10) {
                        e2.d("Recorder", "The callback executor is invalid.", e10);
                    }
                }
            } else {
                throw new AssertionError("Attempted to update event listener with event from incorrect recording [Recording: " + m1Var.c() + ", Expected: " + W() + "]");
            }
        }

        /* access modifiers changed from: package-private */
        public abstract boolean Y();

        /* access modifiers changed from: package-private */
        public void a0(@NonNull Context context) throws IOException {
            ParcelFileDescriptor parcelFileDescriptor;
            if (!this.f7930b.getAndSet(true)) {
                s W = W();
                boolean z10 = W instanceof o;
                Object obj = null;
                if (z10) {
                    parcelFileDescriptor = ((o) W).c().dup();
                } else {
                    parcelFileDescriptor = null;
                }
                this.f7929a.c("finalizeRecording");
                this.f7931c.set(new q0(W, parcelFileDescriptor));
                if (Y()) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        this.f7932d.set(new a(context));
                    } else {
                        this.f7932d.set(new b());
                    }
                }
                if (W instanceof r) {
                    r rVar = (r) W;
                    if (Build.VERSION.SDK_INT >= 29) {
                        obj = new r0(rVar);
                    } else {
                        obj = new s0(rVar, context);
                    }
                } else if (z10) {
                    obj = new t0(parcelFileDescriptor);
                }
                if (obj != null) {
                    this.f7933e.set(obj);
                    return;
                }
                return;
            }
            throw new AssertionError("Recording " + this + " has already been initialized");
        }

        public void close() {
            A(Uri.EMPTY);
        }

        /* access modifiers changed from: protected */
        public void finalize() throws Throwable {
            try {
                this.f7929a.d();
                androidx.core.util.a andSet = this.f7933e.getAndSet((Object) null);
                if (andSet != null) {
                    D(andSet, Uri.EMPTY);
                }
            } finally {
                super.finalize();
            }
        }
    }

    enum j {
        INITIALIZING,
        PENDING_RECORDING,
        PENDING_PAUSED,
        IDLING,
        RECORDING,
        PAUSED,
        STOPPING,
        RESETTING,
        ERROR
    }

    static {
        v vVar = v.f7959c;
        w e10 = w.e(Arrays.asList(new v[]{vVar, v.f7958b, v.f7957a}), n.a(vVar));
        X = e10;
        n1 a10 = n1.a().e(e10).b(1).a();
        Y = a10;
        Z = q.a().e(-1).f(a10).a();
    }

    o0(@Nullable Executor executor, @NonNull q qVar, @NonNull o oVar, @NonNull o oVar2) {
        this.f7886b = executor;
        executor = executor == null ? t0.a.c() : executor;
        this.f7887c = executor;
        this.f7888d = t0.a.f(executor);
        this.A = b2.i(v(qVar));
        this.f7885a = b2.i(z0.c(this.f7894j, E(this.f7892h)));
        this.f7889e = oVar;
        this.f7890f = oVar2;
    }

    private void B(@NonNull i iVar) {
        this.f7903s.add(androidx.concurrent.futures.c.a(new j0(this, iVar)));
        if (F()) {
            this.f7903s.add(androidx.concurrent.futures.c.a(new k0(this, iVar)));
        }
        u0.f.b(u0.f.c(this.f7903s), new e(), t0.a.a());
    }

    private void C(@NonNull o3 o3Var, @NonNull w2 w2Var) {
        Surface surface = this.f7908x;
        if (surface != null) {
            this.f7909y = surface;
            o3Var.w(surface, this.f7888d, new l0(this));
            b0();
            return;
        }
        o3Var.x(this.f7888d, new m0(this));
        this.f7902r = a1.d(o3Var.j().a()).b(o3Var.m());
        t0(o3Var, w2Var);
    }

    private void C0(@NonNull j jVar) {
        if (!V.contains(this.f7892h)) {
            throw new AssertionError("Can only updated non-pending state from a pending state, but state is " + this.f7892h);
        } else if (!W.contains(jVar)) {
            throw new AssertionError("Invalid state transition. State is not a valid non-pending state while in a pending state: " + jVar);
        } else if (this.f7893i != jVar) {
            this.f7893i = jVar;
            this.f7885a.h(z0.c(this.f7894j, E(jVar)));
        }
    }

    private int D(@NonNull g gVar) {
        int i10 = f.f7924b[gVar.ordinal()];
        if (i10 == 1) {
            return 3;
        }
        if (i10 != 2) {
            if (i10 == 3 || i10 == 5) {
                return 1;
            }
            throw new AssertionError("Invalid internal audio state: " + gVar);
        } else if (this.S) {
            return 2;
        } else {
            return 0;
        }
    }

    @NonNull
    private z0.a E(@NonNull j jVar) {
        f1.d dVar = (f1.d) f1.e.a(f1.d.class);
        if (jVar == j.RECORDING || (jVar == j.STOPPING && dVar == null)) {
            return z0.a.ACTIVE;
        }
        return z0.a.INACTIVE;
    }

    private static boolean H(@NonNull x0 x0Var, @Nullable i iVar) {
        return iVar != null && x0Var.g() == iVar.X();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object J(i iVar, c.a aVar) throws Exception {
        this.C.b(new b(aVar, iVar), this.f7888d);
        return "videoEncodingFuture";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(c.a aVar, Throwable th2) {
        if (this.R == null) {
            m0(g.ERROR);
            this.R = th2;
            B0();
            aVar.c(null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object L(i iVar, c.a aVar) throws Exception {
        b0 b0Var = new b0(this, aVar);
        this.B.A(this.f7888d, new c(b0Var));
        this.E.b(new d(aVar, b0Var, iVar), this.f7888d);
        return "audioEncodingFuture";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(o3.g gVar) {
        this.f7901q = gVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(o3 o3Var, w2 w2Var) {
        this.f7906v = o3Var;
        this.f7907w = w2Var;
        C(o3Var, w2Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(o3 o3Var, w2 w2Var) {
        o3 o3Var2 = this.f7906v;
        if (o3Var2 != null) {
            o3Var2.z();
        }
        this.f7906v = o3Var;
        this.f7907w = w2Var;
        C(o3Var, w2Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Uri uri) {
        this.H = uri;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(o3 o3Var, Surface surface) {
        synchronized (this.f7891g) {
            e2.a("Recorder", "Encoder surface updated: " + surface.hashCode() + ", Current surface: " + this.f7894j);
            switch (f.f7923a[this.f7892h.ordinal()]) {
                case 1:
                case 3:
                case 4:
                case 5:
                case 6:
                    Z(surface, o3Var);
                    break;
                case 7:
                case 8:
                    throw new AssertionError("Unexpected state on update of encoder surface " + this.f7892h);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S() {
        o3 o3Var = this.f7906v;
        if (o3Var != null) {
            C(o3Var, this.f7907w);
            return;
        }
        throw new AssertionError("surface request is required to retry initialization.");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(i iVar, long j10) {
        y0(iVar, Long.valueOf(j10), 0, (Throwable) null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void U(k kVar) {
        e2.a("Recorder", "The source didn't become non-streaming before timeout. Waited 1000ms");
        if (f1.e.a(f1.d.class) != null) {
            X(kVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(k kVar) {
        this.f7888d.execute(new d0(kVar));
    }

    @NonNull
    private i W(@NonNull j jVar) {
        boolean z10;
        if (jVar == j.PENDING_PAUSED) {
            z10 = true;
        } else if (jVar == j.PENDING_RECORDING) {
            z10 = false;
        } else {
            throw new AssertionError("makePendingRecordingActiveLocked() can only be called from a pending state.");
        }
        if (this.f7895k == null) {
            i iVar = this.f7896l;
            if (iVar != null) {
                this.f7895k = iVar;
                this.f7896l = null;
                if (z10) {
                    o0(j.PAUSED);
                } else {
                    o0(j.RECORDING);
                }
                return iVar;
            }
            throw new AssertionError("Pending recording should exist when in a PENDING state.");
        }
        throw new AssertionError("Cannot make pending recording active because another recording is already active.");
    }

    private static void X(@NonNull k kVar) {
        if (kVar instanceof f0) {
            ((f0) kVar).c0();
        }
    }

    private void Y(@Nullable Throwable th2) {
        i iVar;
        synchronized (this.f7891g) {
            iVar = null;
            switch (f.f7923a[this.f7892h.ordinal()]) {
                case 1:
                case 2:
                case 6:
                case 7:
                case 8:
                    throw new AssertionError("Encountered encoder setup error while in unexpected state " + this.f7892h + ": " + th2);
                case 3:
                case 4:
                    i iVar2 = this.f7896l;
                    this.f7896l = null;
                    iVar = iVar2;
                    break;
                case 5:
                    break;
            }
            p0(-1);
            o0(j.ERROR);
        }
        if (iVar != null) {
            x(iVar, 7, th2);
        }
    }

    private void Z(@NonNull Surface surface, @NonNull o3 o3Var) {
        Surface surface2 = this.f7908x;
        if (surface2 != surface) {
            n0(surface);
            if (surface2 == null) {
                this.f7909y = surface;
                o3Var.w(surface, this.f7888d, new l0(this));
                b0();
                return;
            }
            return;
        }
        e2.a("Recorder", "Video encoder provides the same surface.");
    }

    private void b0() {
        boolean z10;
        i iVar;
        Exception exc;
        int i10;
        i iVar2;
        boolean z11;
        synchronized (this.f7891g) {
            z10 = false;
            iVar = null;
            switch (f.f7923a[this.f7892h.ordinal()]) {
                case 1:
                    if (this.f7899o) {
                        this.f7899o = false;
                        break;
                    } else {
                        throw new AssertionError("Unexpectedly invoke onInitialized() in a STOPPING state when it's not waiting for a new surface.");
                    }
                case 2:
                case 6:
                case 7:
                case 8:
                    throw new AssertionError("Incorrectly invoke onInitialized() in state " + this.f7892h);
                case 3:
                    z11 = false;
                    break;
                case 4:
                    z11 = true;
                    break;
                case 5:
                    o0(j.IDLING);
                    break;
                case 9:
                    e2.c("Recorder", "onInitialized() was invoked when the Recorder had encountered error");
                    break;
            }
            if (this.f7895k != null) {
                z10 = z11;
                iVar2 = null;
                exc = null;
                i10 = 0;
            } else if (this.T == l1.a.INACTIVE) {
                i iVar3 = this.f7896l;
                this.f7896l = null;
                l0();
                i10 = 4;
                exc = f7882a0;
                i iVar4 = iVar3;
                z10 = z11;
                iVar2 = iVar4;
            } else {
                z10 = z11;
                iVar2 = null;
                exc = null;
                iVar = W(this.f7892h);
                i10 = 0;
            }
        }
        if (iVar != null) {
            w0(iVar, z10);
        } else if (iVar2 != null) {
            x(iVar2, i10, exc);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0039, code lost:
        if (r6.T != b1.l1.a.INACTIVE) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003b, code lost:
        r1 = r6.f7896l;
        r6.f7896l = null;
        o0(b1.o0.j.INITIALIZING);
        r5 = f7882a0;
        r4 = r2;
        r2 = false;
        r3 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004d, code lost:
        if (r6.f7899o == false) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004f, code lost:
        C0(b1.o0.j.INITIALIZING);
        r1 = null;
        r5 = null;
        r4 = r2;
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0059, code lost:
        r5 = null;
        r4 = r2;
        r2 = false;
        r7 = W(r6.f7892h);
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007c, code lost:
        r1 = null;
        r5 = null;
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007f, code lost:
        r4 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c0(@androidx.annotation.NonNull b1.o0.i r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f7891g
            monitor-enter(r0)
            b1.o0$i r1 = r6.f7895k     // Catch:{ all -> 0x00a7 }
            if (r1 != r7) goto L_0x009f
            r7 = 0
            r6.f7895k = r7     // Catch:{ all -> 0x00a7 }
            int[] r1 = b1.o0.f.f7923a     // Catch:{ all -> 0x00a7 }
            b1.o0$j r2 = r6.f7892h     // Catch:{ all -> 0x00a7 }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x00a7 }
            r1 = r1[r2]     // Catch:{ all -> 0x00a7 }
            r2 = 1
            r3 = 0
            switch(r1) {
                case 1: goto L_0x006d;
                case 2: goto L_0x0065;
                case 3: goto L_0x0034;
                case 4: goto L_0x0035;
                case 5: goto L_0x001b;
                case 6: goto L_0x001b;
                case 7: goto L_0x006d;
                case 8: goto L_0x006d;
                default: goto L_0x0019;
            }     // Catch:{ all -> 0x00a7 }
        L_0x0019:
            goto L_0x007c
        L_0x001b:
            java.lang.AssertionError r7 = new java.lang.AssertionError     // Catch:{ all -> 0x00a7 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a7 }
            r1.<init>()     // Catch:{ all -> 0x00a7 }
            java.lang.String r2 = "Unexpected state on finalize of recording: "
            r1.append(r2)     // Catch:{ all -> 0x00a7 }
            b1.o0$j r2 = r6.f7892h     // Catch:{ all -> 0x00a7 }
            r1.append(r2)     // Catch:{ all -> 0x00a7 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00a7 }
            r7.<init>(r1)     // Catch:{ all -> 0x00a7 }
            throw r7     // Catch:{ all -> 0x00a7 }
        L_0x0034:
            r2 = 0
        L_0x0035:
            b1.l1$a r1 = r6.T     // Catch:{ all -> 0x00a7 }
            b1.l1$a r4 = b1.l1.a.INACTIVE     // Catch:{ all -> 0x00a7 }
            if (r1 != r4) goto L_0x004b
            b1.o0$i r1 = r6.f7896l     // Catch:{ all -> 0x00a7 }
            r6.f7896l = r7     // Catch:{ all -> 0x00a7 }
            b1.o0$j r4 = b1.o0.j.INITIALIZING     // Catch:{ all -> 0x00a7 }
            r6.o0(r4)     // Catch:{ all -> 0x00a7 }
            r4 = 4
            java.lang.Exception r5 = f7882a0     // Catch:{ all -> 0x00a7 }
            r4 = r2
            r2 = 0
            r3 = 4
            goto L_0x0080
        L_0x004b:
            boolean r1 = r6.f7899o     // Catch:{ all -> 0x00a7 }
            if (r1 == 0) goto L_0x0059
            b1.o0$j r1 = b1.o0.j.INITIALIZING     // Catch:{ all -> 0x00a7 }
            r6.C0(r1)     // Catch:{ all -> 0x00a7 }
            r1 = r7
            r5 = r1
            r4 = r2
            r2 = 0
            goto L_0x0080
        L_0x0059:
            b1.o0$j r1 = r6.f7892h     // Catch:{ all -> 0x00a7 }
            b1.o0$i r1 = r6.W(r1)     // Catch:{ all -> 0x00a7 }
            r5 = r7
            r4 = r2
            r2 = 0
            r7 = r1
            r1 = r5
            goto L_0x0080
        L_0x0065:
            b1.o0$j r1 = b1.o0.j.INITIALIZING     // Catch:{ all -> 0x00a7 }
            r6.o0(r1)     // Catch:{ all -> 0x00a7 }
            r1 = r7
            r5 = r1
            goto L_0x007f
        L_0x006d:
            boolean r1 = r6.f7899o     // Catch:{ all -> 0x00a7 }
            if (r1 == 0) goto L_0x0077
            b1.o0$j r1 = b1.o0.j.INITIALIZING     // Catch:{ all -> 0x00a7 }
            r6.o0(r1)     // Catch:{ all -> 0x00a7 }
            goto L_0x007c
        L_0x0077:
            b1.o0$j r1 = b1.o0.j.IDLING     // Catch:{ all -> 0x00a7 }
            r6.o0(r1)     // Catch:{ all -> 0x00a7 }
        L_0x007c:
            r1 = r7
            r5 = r1
            r2 = 0
        L_0x007f:
            r4 = 0
        L_0x0080:
            monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
            if (r2 == 0) goto L_0x0087
            r6.k0()
            goto L_0x009e
        L_0x0087:
            if (r7 == 0) goto L_0x0099
            boolean r0 = r6.f7899o
            if (r0 != 0) goto L_0x0091
            r6.w0(r7, r4)
            goto L_0x009e
        L_0x0091:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            java.lang.String r0 = "Attempt to start a pending recording while the Recorder is waiting for a new surface request."
            r7.<init>(r0)
            throw r7
        L_0x0099:
            if (r1 == 0) goto L_0x009e
            r6.x(r1, r3, r5)
        L_0x009e:
            return
        L_0x009f:
            java.lang.AssertionError r7 = new java.lang.AssertionError     // Catch:{ all -> 0x00a7 }
            java.lang.String r1 = "Active recording did not match finalized recording on finalize."
            r7.<init>(r1)     // Catch:{ all -> 0x00a7 }
            throw r7     // Catch:{ all -> 0x00a7 }
        L_0x00a7:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.o0.c0(b1.o0$i):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e0(@androidx.annotation.NonNull androidx.camera.core.o3.f r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Surface closed: "
            r0.append(r1)
            android.view.Surface r1 = r5.b()
            int r1 = r1.hashCode()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Recorder"
            androidx.camera.core.e2.a(r1, r0)
            android.view.Surface r5 = r5.b()
            android.view.Surface r0 = r4.f7909y
            if (r5 != r0) goto L_0x005f
            java.util.concurrent.ScheduledFuture<?> r5 = r4.U
            r0 = 0
            if (r5 == 0) goto L_0x0038
            boolean r5 = r5.cancel(r0)
            if (r5 == 0) goto L_0x0038
            androidx.camera.video.internal.encoder.k r5 = r4.C
            if (r5 == 0) goto L_0x0038
            X(r5)
        L_0x0038:
            b1.l1$a r5 = r4.T
            b1.l1$a r2 = b1.l1.a.INACTIVE
            r3 = 1
            if (r5 != r2) goto L_0x0046
            java.lang.String r5 = "Latest active surface no longer in use and source state is INACTIVE. Resetting recorder..."
            androidx.camera.core.e2.a(r1, r5)
        L_0x0044:
            r0 = 1
            goto L_0x0052
        L_0x0046:
            android.view.Surface r5 = r4.f7909y
            android.view.Surface r2 = r4.f7908x
            if (r5 != r2) goto L_0x0052
            java.lang.String r5 = "Source has stopped producing frames into active surface, yet source state is still active. Stopping any in-progress recordings and resetting encoders in case a new surface is required."
            androidx.camera.core.e2.l(r1, r5)
            goto L_0x0044
        L_0x0052:
            r5 = 0
            r4.f7909y = r5
            if (r0 == 0) goto L_0x0062
            r0 = 4
            r4.j0(r0, r5)
            r4.n0(r5)
            goto L_0x0062
        L_0x005f:
            r5.release()
        L_0x0062:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.o0.e0(androidx.camera.core.o3$f):void");
    }

    private void f0(@NonNull i iVar) {
        if (this.f7898n == iVar && !this.f7900p) {
            if (F()) {
                this.E.pause();
            }
            this.C.pause();
            i iVar2 = this.f7898n;
            iVar2.X0(m1.d(iVar2.W(), z()));
        }
    }

    @NonNull
    private u h0(@NonNull Context context, @NonNull s sVar) {
        androidx.core.util.i.h(sVar, "The OutputOptions cannot be null.");
        return new u(context, this, sVar);
    }

    private void i0() {
        d1.h hVar = this.B;
        if (hVar != null) {
            this.B = null;
            e2.a("Recorder", String.format("Releasing audio source: 0x%x", new Object[]{Integer.valueOf(hVar.hashCode())}));
            u0.f.b(hVar.x(), new a(hVar), t0.a.a());
            return;
        }
        throw new AssertionError("Cannot release null audio source.");
    }

    private void k0() {
        if (this.E != null) {
            e2.a("Recorder", "Releasing audio encoder.");
            this.E.release();
            this.E = null;
            this.F = null;
        }
        if (this.C != null) {
            e2.a("Recorder", "Releasing video encoder.");
            this.C.release();
            this.C = null;
            this.D = null;
        }
        if (this.B != null) {
            i0();
        }
        m0(g.INITIALIZING);
    }

    private void l0() {
        if (V.contains(this.f7892h)) {
            o0(this.f7893i);
            return;
        }
        throw new AssertionError("Cannot restore non-pending state when in state " + this.f7892h);
    }

    private void n0(@Nullable Surface surface) {
        int i10;
        if (this.f7908x != surface) {
            this.f7908x = surface;
            synchronized (this.f7891g) {
                if (surface != null) {
                    try {
                        i10 = surface.hashCode();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    i10 = 0;
                }
                p0(i10);
            }
        }
    }

    private void p0(int i10) {
        if (this.f7894j != i10) {
            e2.a("Recorder", "Transitioning streamId: " + this.f7894j + " --> " + i10);
            this.f7894j = i10;
            this.f7885a.h(z0.c(i10, E(this.f7892h)));
        }
    }

    private void r0(@NonNull i iVar) throws n {
        q qVar = (q) A(this.A);
        g1.h d10 = g1.b.d(qVar, this.f7902r);
        w2 w2Var = w2.UPTIME;
        h.g g10 = g1.b.g(d10, qVar.b());
        try {
            if (this.B != null) {
                i0();
            }
            d1.h s02 = s0(iVar, g10);
            this.B = s02;
            e2.a("Recorder", String.format("Set up new audio source: 0x%x", new Object[]{Integer.valueOf(s02.hashCode())}));
            try {
                k a10 = this.f7890f.a(this.f7887c, g1.b.c(d10, w2Var, g10, qVar.b()));
                this.E = a10;
                k.b a11 = a10.a();
                if (a11 instanceof k.a) {
                    this.B.B((k.a) a11);
                    return;
                }
                throw new AssertionError("The EncoderInput of audio isn't a ByteBufferInput.");
            } catch (j1 e10) {
                throw new n(e10);
            }
        } catch (d1.j e11) {
            throw new n(e11);
        }
    }

    @NonNull
    private d1.h s0(@NonNull i iVar, @NonNull h.g gVar) throws d1.j {
        return iVar.J0(gVar, f7884c0);
    }

    private void t0(@NonNull o3 o3Var, @NonNull w2 w2Var) {
        q qVar = (q) A(this.A);
        try {
            k a10 = this.f7889e.a(this.f7887c, g1.i.b(g1.i.c(qVar, this.f7902r), w2Var, qVar.d(), o3Var.m(), o3Var.l()));
            this.C = a10;
            k.b a11 = a10.a();
            if (a11 instanceof k.c) {
                ((k.c) a11).a(this.f7888d, new a0(this, o3Var));
                return;
            }
            throw new AssertionError("The EncoderInput of video isn't a SurfaceInput.");
        } catch (j1 e10) {
            e2.d("Recorder", "Unable to initialize video encoder.", e10);
            Y(new n(e10));
        }
    }

    private void u() {
        while (!this.Q.isEmpty()) {
            this.Q.a();
        }
    }

    @NonNull
    private q v(@NonNull q qVar) {
        q.a i10 = qVar.i();
        if (qVar.d().b() == -1) {
            i10.b(new h0());
        }
        return i10.a();
    }

    @SuppressLint({"MissingPermission"})
    private void v0(@NonNull i iVar) {
        g gVar;
        if (this.f7898n == null) {
            if (iVar.W().a() > 0) {
                this.M = Math.round(((double) iVar.W().a()) * 0.95d);
                e2.a("Recorder", "File size limit in bytes: " + this.M);
            } else {
                this.M = 0;
            }
            this.f7898n = iVar;
            int i10 = f.f7924b[this.G.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                throw new AssertionError("Incorrectly invoke startInternal in audio state " + this.G);
            }
            if (i10 == 4) {
                if (iVar.Y()) {
                    gVar = g.ACTIVE;
                } else {
                    gVar = g.DISABLED;
                }
                m0(gVar);
            } else if (i10 == 5 && iVar.Y()) {
                if (G()) {
                    try {
                        r0(iVar);
                        m0(g.ACTIVE);
                    } catch (n e10) {
                        e2.d("Recorder", "Unable to create audio resource with error: ", e10);
                        m0(g.ERROR);
                        this.R = e10;
                    }
                } else {
                    throw new AssertionError("The Recorder doesn't support recording with audio");
                }
            }
            B(iVar);
            if (F()) {
                this.B.D();
                this.E.start();
            }
            this.C.start();
            i iVar2 = this.f7898n;
            iVar2.X0(m1.e(iVar2.W(), z()));
            return;
        }
        throw new AssertionError("Attempted to start a new recording while another was in progress.");
    }

    private void w0(@NonNull i iVar, boolean z10) {
        v0(iVar);
        if (z10) {
            f0(iVar);
        }
    }

    private void x(@NonNull i iVar, int i10, @Nullable Throwable th2) {
        iVar.A(Uri.EMPTY);
        iVar.X0(m1.b(iVar.W(), y0.d(0, 0, b.c(1, this.R)), t.b(Uri.EMPTY), i10, th2));
    }

    @NonNull
    private List<androidx.camera.video.internal.encoder.h> y(long j10) {
        ArrayList arrayList = new ArrayList();
        while (!this.Q.isEmpty()) {
            androidx.camera.video.internal.encoder.h a10 = this.Q.a();
            if (a10.e0() >= j10) {
                arrayList.add(a10);
            }
        }
        return arrayList;
    }

    private static int z0(@Nullable m mVar, int i10) {
        if (mVar != null) {
            int h10 = mVar.h();
            if (h10 != 1) {
                if (h10 == 2) {
                    return 0;
                }
                if (h10 != 9) {
                    return i10;
                }
                return 1;
            } else if (Build.VERSION.SDK_INT < 26) {
                return 0;
            } else {
                return 2;
            }
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public <T> T A(@NonNull r2<T> r2Var) {
        try {
            return r2Var.b().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void A0() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f7891g
            monitor-enter(r0)
            int[] r1 = b1.o0.f.f7923a     // Catch:{ all -> 0x004d }
            b1.o0$j r2 = r8.f7892h     // Catch:{ all -> 0x004d }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x004d }
            r1 = r1[r2]     // Catch:{ all -> 0x004d }
            r2 = 3
            r3 = 4
            r4 = 0
            r5 = 0
            if (r1 == r2) goto L_0x001b
            if (r1 == r3) goto L_0x0019
        L_0x0015:
            r1 = r5
            r2 = r1
            r3 = 0
            goto L_0x0040
        L_0x0019:
            r1 = 1
            goto L_0x001c
        L_0x001b:
            r1 = 0
        L_0x001c:
            b1.o0$i r2 = r8.f7895k     // Catch:{ all -> 0x004d }
            if (r2 == 0) goto L_0x0022
            r4 = r1
            goto L_0x0015
        L_0x0022:
            b1.l1$a r2 = r8.T     // Catch:{ all -> 0x004d }
            b1.l1$a r6 = b1.l1.a.INACTIVE     // Catch:{ all -> 0x004d }
            if (r2 != r6) goto L_0x0035
            b1.o0$i r2 = r8.f7896l     // Catch:{ all -> 0x004d }
            r8.f7896l = r5     // Catch:{ all -> 0x004d }
            r8.l0()     // Catch:{ all -> 0x004d }
            java.lang.Exception r4 = f7882a0     // Catch:{ all -> 0x004d }
            r7 = r4
            r4 = r1
            r1 = r7
            goto L_0x0040
        L_0x0035:
            b1.o0$j r2 = r8.f7892h     // Catch:{ all -> 0x004d }
            b1.o0$i r2 = r8.W(r2)     // Catch:{ all -> 0x004d }
            r4 = r1
            r1 = r5
            r3 = 0
            r5 = r2
            r2 = r1
        L_0x0040:
            monitor-exit(r0)     // Catch:{ all -> 0x004d }
            if (r5 == 0) goto L_0x0047
            r8.w0(r5, r4)
            goto L_0x004c
        L_0x0047:
            if (r2 == 0) goto L_0x004c
            r8.x(r2, r3, r1)
        L_0x004c:
            return
        L_0x004d:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x004d }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.o0.A0():void");
    }

    /* access modifiers changed from: package-private */
    public void B0() {
        i iVar = this.f7898n;
        if (iVar != null) {
            iVar.X0(m1.f(iVar.W(), z()));
        }
    }

    /* access modifiers changed from: package-private */
    public void D0(@NonNull androidx.camera.video.internal.encoder.h hVar, @NonNull i iVar) {
        long size = this.I + hVar.size();
        long j10 = this.M;
        if (j10 == 0 || size <= j10) {
            this.f7910z.writeSampleData(this.f7904t.intValue(), hVar.e(), hVar.F());
            this.I = size;
            if (this.L == 0) {
                long e02 = hVar.e0();
                this.L = e02;
                e2.a("Recorder", String.format("First audio time: %d (%s)", new Object[]{Long.valueOf(e02), d1.m.j(this.L)}));
                return;
            }
            return;
        }
        e2.a("Recorder", String.format("Reach file size limit %d > %d", new Object[]{Long.valueOf(size), Long.valueOf(this.M)}));
        a0(iVar, 2, (Throwable) null);
    }

    /* access modifiers changed from: package-private */
    public void E0(@NonNull androidx.camera.video.internal.encoder.h hVar, @NonNull i iVar) {
        if (this.f7905u != null) {
            long size = this.I + hVar.size();
            long j10 = this.M;
            if (j10 == 0 || size <= j10) {
                this.f7910z.writeSampleData(this.f7905u.intValue(), hVar.e(), hVar.F());
                this.I = size;
                if (this.K == 0) {
                    long e02 = hVar.e0();
                    this.K = e02;
                    e2.a("Recorder", String.format("First video time: %d (%s)", new Object[]{Long.valueOf(e02), d1.m.j(this.K)}));
                }
                this.J = TimeUnit.MICROSECONDS.toNanos(hVar.e0() - this.K);
                B0();
                return;
            }
            e2.a("Recorder", String.format("Reach file size limit %d > %d", new Object[]{Long.valueOf(size), Long.valueOf(this.M)}));
            a0(iVar, 2, (Throwable) null);
            return;
        }
        throw new AssertionError("Video data comes before the track is added to MediaMuxer.");
    }

    /* access modifiers changed from: package-private */
    public boolean F() {
        return this.G == g.ACTIVE;
    }

    /* access modifiers changed from: package-private */
    public boolean G() {
        return ((q) A(this.A)).b().c() != 0;
    }

    public void a(@NonNull o3 o3Var) {
        b(o3Var, w2.UPTIME);
    }

    /* access modifiers changed from: package-private */
    public void a0(@NonNull i iVar, int i10, @Nullable Throwable th2) {
        if (iVar == this.f7898n) {
            boolean z10 = false;
            synchronized (this.f7891g) {
                switch (f.f7923a[this.f7892h.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        break;
                    case 5:
                    case 6:
                    case 9:
                        throw new AssertionError("In-progress recording error occurred while in unexpected state: " + this.f7892h);
                    case 7:
                    case 8:
                        o0(j.STOPPING);
                        z10 = true;
                        break;
                }
                if (iVar != this.f7895k) {
                    throw new AssertionError("Internal error occurred for recording but it is not the active recording.");
                }
            }
            if (z10) {
                y0(iVar, (Long) null, i10, th2);
                return;
            }
            return;
        }
        throw new AssertionError("Internal error occurred on recording that is not the current in-progress recording.");
    }

    public void b(@NonNull o3 o3Var, @NonNull w2 w2Var) {
        synchronized (this.f7891g) {
            e2.a("Recorder", "Surface is requested in state: " + this.f7892h + ", Current surface: " + this.f7894j);
            switch (f.f7923a[this.f7892h.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    this.f7888d.execute(new n0(this, o3Var, w2Var));
                    break;
                case 6:
                case 7:
                case 8:
                    throw new IllegalStateException("Surface was requested when the Recorder had been initialized with state " + this.f7892h);
                case 9:
                    e2.l("Recorder", "Surface was requested when the Recorder had encountered error.");
                    o0(j.INITIALIZING);
                    this.f7888d.execute(new y(this, o3Var, w2Var));
                    break;
            }
        }
    }

    @NonNull
    public d2<q> c() {
        return this.A;
    }

    @NonNull
    public d2<z0> d() {
        return this.f7885a;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: d0 */
    public void N(@NonNull l1.a aVar) {
        ScheduledFuture<?> scheduledFuture;
        k kVar;
        l1.a aVar2 = this.T;
        this.T = aVar;
        if (aVar2 != aVar) {
            e2.a("Recorder", "Video source has transitioned to state: " + aVar);
            if (aVar == l1.a.INACTIVE) {
                if (this.f7909y == null) {
                    j0(4, (Throwable) null);
                    n0((Surface) null);
                    return;
                }
                i iVar = this.f7898n;
                if (iVar != null) {
                    a0(iVar, 4, (Throwable) null);
                }
            } else if (aVar == l1.a.ACTIVE_NON_STREAMING && (scheduledFuture = this.U) != null && scheduledFuture.cancel(false) && (kVar = this.C) != null) {
                X(kVar);
            }
        } else {
            e2.a("Recorder", "Video source transitions to the same state: " + aVar);
        }
    }

    public void e(@NonNull l1.a aVar) {
        this.f7888d.execute(new i0(this, aVar));
    }

    @NonNull
    public u g0(@NonNull Context context, @NonNull p pVar) {
        return h0(context, pVar);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002c, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        r3 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j0(int r6, @androidx.annotation.Nullable java.lang.Throwable r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f7891g
            monitor-enter(r0)
            int[] r1 = b1.o0.f.f7923a     // Catch:{ all -> 0x004a }
            b1.o0$j r2 = r5.f7892h     // Catch:{ all -> 0x004a }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x004a }
            r1 = r1[r2]     // Catch:{ all -> 0x004a }
            r2 = 0
            r3 = 1
            switch(r1) {
                case 1: goto L_0x0034;
                case 2: goto L_0x0012;
                case 3: goto L_0x002e;
                case 4: goto L_0x002e;
                case 5: goto L_0x002c;
                case 6: goto L_0x0027;
                case 7: goto L_0x0013;
                case 8: goto L_0x0013;
                case 9: goto L_0x0027;
                default: goto L_0x0012;
            }     // Catch:{ all -> 0x004a }
        L_0x0012:
            goto L_0x0039
        L_0x0013:
            b1.o0$i r1 = r5.f7895k     // Catch:{ all -> 0x004a }
            b1.o0$i r4 = r5.f7898n     // Catch:{ all -> 0x004a }
            if (r1 != r4) goto L_0x001f
            b1.o0$j r1 = b1.o0.j.RESETTING     // Catch:{ all -> 0x004a }
            r5.o0(r1)     // Catch:{ all -> 0x004a }
            goto L_0x003a
        L_0x001f:
            java.lang.AssertionError r6 = new java.lang.AssertionError     // Catch:{ all -> 0x004a }
            java.lang.String r7 = "In-progress recording does not match the active recording. Unable to reset encoder."
            r6.<init>(r7)     // Catch:{ all -> 0x004a }
            throw r6     // Catch:{ all -> 0x004a }
        L_0x0027:
            b1.o0$j r1 = b1.o0.j.INITIALIZING     // Catch:{ all -> 0x004a }
            r5.o0(r1)     // Catch:{ all -> 0x004a }
        L_0x002c:
            r2 = 1
            goto L_0x0039
        L_0x002e:
            b1.o0$j r1 = b1.o0.j.RESETTING     // Catch:{ all -> 0x004a }
            r5.C0(r1)     // Catch:{ all -> 0x004a }
            goto L_0x002c
        L_0x0034:
            b1.o0$j r1 = b1.o0.j.RESETTING     // Catch:{ all -> 0x004a }
            r5.o0(r1)     // Catch:{ all -> 0x004a }
        L_0x0039:
            r3 = 0
        L_0x003a:
            monitor-exit(r0)     // Catch:{ all -> 0x004a }
            if (r2 == 0) goto L_0x0041
            r5.k0()
            goto L_0x0049
        L_0x0041:
            if (r3 == 0) goto L_0x0049
            b1.o0$i r0 = r5.f7898n
            r1 = 0
            r5.y0(r0, r1, r6, r7)
        L_0x0049:
            return
        L_0x004a:
            r6 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x004a }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.o0.j0(int, java.lang.Throwable):void");
    }

    /* access modifiers changed from: package-private */
    public void m0(g gVar) {
        e2.a("Recorder", "Transitioning audio state: " + this.G + " --> " + gVar);
        this.G = gVar;
    }

    /* access modifiers changed from: package-private */
    public void o0(@NonNull j jVar) {
        if (this.f7892h != jVar) {
            e2.a("Recorder", "Transitioning Recorder internal state: " + this.f7892h + " --> " + jVar);
            Set<j> set = V;
            z0.a aVar = null;
            if (set.contains(jVar)) {
                if (!set.contains(this.f7892h)) {
                    if (W.contains(this.f7892h)) {
                        j jVar2 = this.f7892h;
                        this.f7893i = jVar2;
                        aVar = E(jVar2);
                    } else {
                        throw new AssertionError("Invalid state transition. Should not be transitioning to a PENDING state from state " + this.f7892h);
                    }
                }
            } else if (this.f7893i != null) {
                this.f7893i = null;
            }
            this.f7892h = jVar;
            if (aVar == null) {
                aVar = E(jVar);
            }
            this.f7885a.h(z0.c(this.f7894j, aVar));
            return;
        }
        throw new AssertionError("Attempted to transition to state " + jVar + ", but Recorder is already in state " + jVar);
    }

    /* access modifiers changed from: package-private */
    public void q0(@NonNull i iVar) {
        int i10;
        MediaMuxer T0;
        if (this.f7910z != null) {
            throw new AssertionError("Unable to set up media muxer when one already exists.");
        } else if (!F() || !this.Q.isEmpty()) {
            androidx.camera.video.internal.encoder.h hVar = this.P;
            if (hVar != null) {
                try {
                    this.P = null;
                    List<androidx.camera.video.internal.encoder.h> y10 = y(hVar.e0());
                    long size = hVar.size();
                    for (androidx.camera.video.internal.encoder.h size2 : y10) {
                        size += size2.size();
                    }
                    long j10 = this.M;
                    if (j10 == 0 || size <= j10) {
                        try {
                            q qVar = (q) A(this.A);
                            if (qVar.c() == -1) {
                                i10 = z0(this.f7902r, q.g(Z.c()));
                            } else {
                                i10 = q.g(qVar.c());
                            }
                            T0 = iVar.T0(i10, new e0(this));
                            o3.g gVar = this.f7901q;
                            if (gVar != null) {
                                T0.setOrientationHint(gVar.b());
                            }
                            Location b10 = iVar.W().b();
                            if (b10 != null) {
                                Pair<Double, Double> a10 = i1.a.a(b10.getLatitude(), b10.getLongitude());
                                T0.setLocation((float) ((Double) a10.first).doubleValue(), (float) ((Double) a10.second).doubleValue());
                            }
                            this.f7905u = Integer.valueOf(T0.addTrack(this.D.a()));
                            if (F()) {
                                this.f7904t = Integer.valueOf(T0.addTrack(this.F.a()));
                            }
                            T0.start();
                            this.f7910z = T0;
                            E0(hVar, iVar);
                            for (androidx.camera.video.internal.encoder.h D0 : y10) {
                                D0(D0, iVar);
                            }
                            hVar.close();
                        } catch (IOException e10) {
                            a0(iVar, 5, e10);
                            hVar.close();
                        }
                    } else {
                        e2.a("Recorder", String.format("Initial data exceeds file size limit %d > %d", new Object[]{Long.valueOf(size), Long.valueOf(this.M)}));
                        a0(iVar, 2, (Throwable) null);
                        hVar.close();
                    }
                } catch (IllegalArgumentException e11) {
                    T0.release();
                    a0(iVar, 5, e11);
                    hVar.close();
                } catch (Throwable th2) {
                    if (hVar != null) {
                        try {
                            hVar.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } else {
                throw new AssertionError("Media muxer cannot be started without an encoded video frame.");
            }
        } else {
            throw new AssertionError("Audio is enabled but no audio sample is ready. Cannot start media muxer.");
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0082, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0021, code lost:
        r5 = r3;
        r3 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00af  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b1.x0 u0(@androidx.annotation.NonNull b1.u r10) {
        /*
            r9 = this;
            java.lang.String r0 = "The given PendingRecording cannot be null."
            androidx.core.util.i.h(r10, r0)
            java.lang.Object r0 = r9.f7891g
            monitor-enter(r0)
            long r1 = r9.f7897m     // Catch:{ all -> 0x00b7 }
            r3 = 1
            long r1 = r1 + r3
            r9.f7897m = r1     // Catch:{ all -> 0x00b7 }
            int[] r3 = b1.o0.f.f7923a     // Catch:{ all -> 0x00b7 }
            b1.o0$j r4 = r9.f7892h     // Catch:{ all -> 0x00b7 }
            int r4 = r4.ordinal()     // Catch:{ all -> 0x00b7 }
            r3 = r3[r4]     // Catch:{ all -> 0x00b7 }
            r4 = 0
            r5 = 0
            switch(r3) {
                case 1: goto L_0x002e;
                case 2: goto L_0x002e;
                case 3: goto L_0x0025;
                case 4: goto L_0x0025;
                case 5: goto L_0x002e;
                case 6: goto L_0x002e;
                case 7: goto L_0x001f;
                case 8: goto L_0x001f;
                case 9: goto L_0x002e;
                default: goto L_0x001e;
            }     // Catch:{ all -> 0x00b7 }
        L_0x001e:
            goto L_0x0082
        L_0x001f:
            b1.o0$i r3 = r9.f7895k     // Catch:{ all -> 0x00b7 }
        L_0x0021:
            r8 = r5
            r5 = r3
            r3 = r8
            goto L_0x0083
        L_0x0025:
            b1.o0$i r3 = r9.f7896l     // Catch:{ all -> 0x00b7 }
            java.lang.Object r3 = androidx.core.util.i.g(r3)     // Catch:{ all -> 0x00b7 }
            b1.o0$i r3 = (b1.o0.i) r3     // Catch:{ all -> 0x00b7 }
            goto L_0x0021
        L_0x002e:
            b1.o0$j r3 = r9.f7892h     // Catch:{ all -> 0x00b7 }
            b1.o0$j r6 = b1.o0.j.IDLING     // Catch:{ all -> 0x00b7 }
            if (r3 != r6) goto L_0x0044
            b1.o0$i r3 = r9.f7895k     // Catch:{ all -> 0x00b7 }
            if (r3 != 0) goto L_0x003e
            b1.o0$i r3 = r9.f7896l     // Catch:{ all -> 0x00b7 }
            if (r3 != 0) goto L_0x003e
            r3 = 1
            goto L_0x003f
        L_0x003e:
            r3 = 0
        L_0x003f:
            java.lang.String r7 = "Expected recorder to be idle but a recording is either pending or in progress."
            androidx.core.util.i.j(r3, r7)     // Catch:{ all -> 0x00b7 }
        L_0x0044:
            b1.o0$i r3 = b1.o0.i.E(r10, r1)     // Catch:{ IOException -> 0x007f }
            android.content.Context r7 = r10.a()     // Catch:{ IOException -> 0x007f }
            r3.a0(r7)     // Catch:{ IOException -> 0x007f }
            r9.f7896l = r3     // Catch:{ IOException -> 0x007f }
            b1.o0$j r3 = r9.f7892h     // Catch:{ IOException -> 0x007f }
            if (r3 != r6) goto L_0x0065
            b1.o0$j r3 = b1.o0.j.PENDING_RECORDING     // Catch:{ IOException -> 0x007f }
            r9.o0(r3)     // Catch:{ IOException -> 0x007f }
            java.util.concurrent.Executor r3 = r9.f7888d     // Catch:{ IOException -> 0x007f }
            b1.x r6 = new b1.x     // Catch:{ IOException -> 0x007f }
            r6.<init>(r9)     // Catch:{ IOException -> 0x007f }
            r3.execute(r6)     // Catch:{ IOException -> 0x007f }
            goto L_0x0082
        L_0x0065:
            b1.o0$j r6 = b1.o0.j.ERROR     // Catch:{ IOException -> 0x007f }
            if (r3 != r6) goto L_0x0079
            b1.o0$j r3 = b1.o0.j.PENDING_RECORDING     // Catch:{ IOException -> 0x007f }
            r9.o0(r3)     // Catch:{ IOException -> 0x007f }
            java.util.concurrent.Executor r3 = r9.f7888d     // Catch:{ IOException -> 0x007f }
            b1.f0 r6 = new b1.f0     // Catch:{ IOException -> 0x007f }
            r6.<init>(r9)     // Catch:{ IOException -> 0x007f }
            r3.execute(r6)     // Catch:{ IOException -> 0x007f }
            goto L_0x0082
        L_0x0079:
            b1.o0$j r3 = b1.o0.j.PENDING_RECORDING     // Catch:{ IOException -> 0x007f }
            r9.o0(r3)     // Catch:{ IOException -> 0x007f }
            goto L_0x0082
        L_0x007f:
            r3 = move-exception
            r4 = 5
            goto L_0x0083
        L_0x0082:
            r3 = r5
        L_0x0083:
            monitor-exit(r0)     // Catch:{ all -> 0x00b7 }
            if (r5 != 0) goto L_0x00af
            if (r4 == 0) goto L_0x00aa
            java.lang.String r0 = "Recorder"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Recording was started when the Recorder had encountered error "
            r5.append(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            androidx.camera.core.e2.c(r0, r5)
            b1.o0$i r0 = b1.o0.i.E(r10, r1)
            r9.x(r0, r4, r3)
            b1.x0 r10 = b1.x0.a(r10, r1)
            return r10
        L_0x00aa:
            b1.x0 r10 = b1.x0.b(r10, r1)
            return r10
        L_0x00af:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "A recording is already in progress. Previous recordings must be stopped before a new recording can be started."
            r10.<init>(r0)
            throw r10
        L_0x00b7:
            r10 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00b7 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.o0.u0(b1.u):b1.x0");
    }

    /* access modifiers changed from: package-private */
    public void w(int i10, @Nullable Throwable th2) {
        m1.a aVar;
        if (this.f7898n != null) {
            MediaMuxer mediaMuxer = this.f7910z;
            if (mediaMuxer != null) {
                try {
                    mediaMuxer.stop();
                    this.f7910z.release();
                } catch (IllegalStateException e10) {
                    e2.c("Recorder", "MediaMuxer failed to stop or release with error: " + e10.getMessage());
                    if (i10 == 0) {
                        i10 = 1;
                    }
                }
                this.f7910z = null;
            } else if (i10 == 0) {
                i10 = 8;
            }
            this.f7898n.A(this.H);
            s W2 = this.f7898n.W();
            y0 z10 = z();
            t b10 = t.b(this.H);
            i iVar = this.f7898n;
            if (i10 == 0) {
                aVar = m1.a(W2, z10, b10);
            } else {
                aVar = m1.b(W2, z10, b10, i10, th2);
            }
            iVar.X0(aVar);
            i iVar2 = this.f7898n;
            this.f7898n = null;
            this.f7900p = false;
            this.f7904t = null;
            this.f7905u = null;
            this.f7903s.clear();
            this.H = Uri.EMPTY;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.N = 1;
            this.O = null;
            this.R = null;
            u();
            int i11 = f.f7924b[this.G.ordinal()];
            if (i11 == 1) {
                m0(g.INITIALIZING);
            } else if (i11 == 2 || i11 == 3) {
                m0(g.IDLING);
                this.B.F();
            } else if (i11 == 4) {
                throw new AssertionError("Incorrectly finalize recording when audio state is IDLING");
            }
            c0(iVar2);
            return;
        }
        throw new AssertionError("Attempted to finalize in-progress recording, but no recording is in progress.");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007e, code lost:
        if (r2 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0080, code lost:
        x(r2, 8, new java.lang.RuntimeException("Recording was stopped before any data could be produced."));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void x0(@androidx.annotation.NonNull b1.x0 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f7891g
            monitor-enter(r0)
            b1.o0$i r1 = r6.f7896l     // Catch:{ all -> 0x008d }
            boolean r1 = H(r7, r1)     // Catch:{ all -> 0x008d }
            if (r1 != 0) goto L_0x002f
            b1.o0$i r1 = r6.f7895k     // Catch:{ all -> 0x008d }
            boolean r1 = H(r7, r1)     // Catch:{ all -> 0x008d }
            if (r1 != 0) goto L_0x002f
            java.lang.String r1 = "Recorder"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x008d }
            r2.<init>()     // Catch:{ all -> 0x008d }
            java.lang.String r3 = "stop() called on a recording that is no longer active: "
            r2.append(r3)     // Catch:{ all -> 0x008d }
            b1.s r7 = r7.d()     // Catch:{ all -> 0x008d }
            r2.append(r7)     // Catch:{ all -> 0x008d }
            java.lang.String r7 = r2.toString()     // Catch:{ all -> 0x008d }
            androidx.camera.core.e2.a(r1, r7)     // Catch:{ all -> 0x008d }
            monitor-exit(r0)     // Catch:{ all -> 0x008d }
            return
        L_0x002f:
            int[] r1 = b1.o0.f.f7923a     // Catch:{ all -> 0x008d }
            b1.o0$j r2 = r6.f7892h     // Catch:{ all -> 0x008d }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x008d }
            r1 = r1[r2]     // Catch:{ all -> 0x008d }
            r2 = 0
            switch(r1) {
                case 1: goto L_0x0074;
                case 2: goto L_0x0074;
                case 3: goto L_0x0062;
                case 4: goto L_0x0062;
                case 5: goto L_0x005a;
                case 6: goto L_0x005a;
                case 7: goto L_0x003e;
                case 8: goto L_0x003e;
                default: goto L_0x003d;
            }     // Catch:{ all -> 0x008d }
        L_0x003d:
            goto L_0x007d
        L_0x003e:
            b1.o0$j r7 = b1.o0.j.STOPPING     // Catch:{ all -> 0x008d }
            r6.o0(r7)     // Catch:{ all -> 0x008d }
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x008d }
            long r3 = java.lang.System.nanoTime()     // Catch:{ all -> 0x008d }
            long r3 = r7.toMicros(r3)     // Catch:{ all -> 0x008d }
            b1.o0$i r7 = r6.f7895k     // Catch:{ all -> 0x008d }
            java.util.concurrent.Executor r1 = r6.f7888d     // Catch:{ all -> 0x008d }
            b1.z r5 = new b1.z     // Catch:{ all -> 0x008d }
            r5.<init>(r6, r7, r3)     // Catch:{ all -> 0x008d }
            r1.execute(r5)     // Catch:{ all -> 0x008d }
            goto L_0x007d
        L_0x005a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ all -> 0x008d }
            java.lang.String r1 = "Calling stop() while idling or initializing is invalid."
            r7.<init>(r1)     // Catch:{ all -> 0x008d }
            throw r7     // Catch:{ all -> 0x008d }
        L_0x0062:
            b1.o0$i r1 = r6.f7896l     // Catch:{ all -> 0x008d }
            boolean r7 = H(r7, r1)     // Catch:{ all -> 0x008d }
            androidx.core.util.i.i(r7)     // Catch:{ all -> 0x008d }
            b1.o0$i r7 = r6.f7896l     // Catch:{ all -> 0x008d }
            r6.f7896l = r2     // Catch:{ all -> 0x008d }
            r6.l0()     // Catch:{ all -> 0x008d }
            r2 = r7
            goto L_0x007d
        L_0x0074:
            b1.o0$i r1 = r6.f7895k     // Catch:{ all -> 0x008d }
            boolean r7 = H(r7, r1)     // Catch:{ all -> 0x008d }
            androidx.core.util.i.i(r7)     // Catch:{ all -> 0x008d }
        L_0x007d:
            monitor-exit(r0)     // Catch:{ all -> 0x008d }
            if (r2 == 0) goto L_0x008c
            r7 = 8
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Recording was stopped before any data could be produced."
            r0.<init>(r1)
            r6.x(r2, r7, r0)
        L_0x008c:
            return
        L_0x008d:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x008d }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.o0.x0(b1.x0):void");
    }

    /* access modifiers changed from: package-private */
    public void y0(@NonNull i iVar, @Nullable Long l10, int i10, @Nullable Throwable th2) {
        boolean z10;
        if (this.f7898n == iVar && !this.f7900p) {
            if (f1.e.a(f1.g.class) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f7899o = z10;
            this.f7900p = true;
            this.N = i10;
            this.O = th2;
            if (F()) {
                u();
                if (l10 == null) {
                    this.E.stop();
                } else {
                    this.E.c(l10.longValue());
                }
            }
            androidx.camera.video.internal.encoder.h hVar = this.P;
            if (hVar != null) {
                hVar.close();
                this.P = null;
            }
            if (this.T != l1.a.ACTIVE_NON_STREAMING) {
                this.U = t0.a.d().schedule(new c0(this, this.C), 1000, TimeUnit.MILLISECONDS);
            } else {
                X(this.C);
            }
            if (l10 == null) {
                this.C.stop();
            } else {
                this.C.c(l10.longValue());
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public y0 z() {
        return y0.d(this.J, this.I, b.c(D(this.G), this.R));
    }
}
