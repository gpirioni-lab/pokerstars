package androidx.camera.video.internal.encoder;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.Range;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.k;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import d1.l;
import d1.m;
import f1.r;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi
public class f0 implements k {
    private static final Range<Long> C = Range.create(Long.MAX_VALUE, Long.MAX_VALUE);
    private boolean A = false;
    final i1.b B;

    /* renamed from: a  reason: collision with root package name */
    final String f2943a;

    /* renamed from: b  reason: collision with root package name */
    final Object f2944b = new Object();

    /* renamed from: c  reason: collision with root package name */
    final boolean f2945c;

    /* renamed from: d  reason: collision with root package name */
    private final MediaFormat f2946d;

    /* renamed from: e  reason: collision with root package name */
    final MediaCodec f2947e;

    /* renamed from: f  reason: collision with root package name */
    final k.b f2948f;

    /* renamed from: g  reason: collision with root package name */
    private final e1 f2949g;

    /* renamed from: h  reason: collision with root package name */
    final Executor f2950h;

    /* renamed from: i  reason: collision with root package name */
    private final ListenableFuture<Void> f2951i;

    /* renamed from: j  reason: collision with root package name */
    private final c.a<Void> f2952j;

    /* renamed from: k  reason: collision with root package name */
    final Queue<Integer> f2953k = new ArrayDeque();

    /* renamed from: l  reason: collision with root package name */
    private final Queue<c.a<g1>> f2954l = new ArrayDeque();

    /* renamed from: m  reason: collision with root package name */
    private final Set<g1> f2955m = new HashSet();

    /* renamed from: n  reason: collision with root package name */
    final Set<j> f2956n = new HashSet();

    /* renamed from: o  reason: collision with root package name */
    final Deque<Range<Long>> f2957o = new ArrayDeque();

    /* renamed from: p  reason: collision with root package name */
    final w2 f2958p;

    /* renamed from: q  reason: collision with root package name */
    final m1 f2959q = new l1();

    /* renamed from: r  reason: collision with root package name */
    m f2960r = m.f3021a;

    /* renamed from: s  reason: collision with root package name */
    Executor f2961s = t0.a.a();

    /* renamed from: t  reason: collision with root package name */
    e f2962t;

    /* renamed from: u  reason: collision with root package name */
    Range<Long> f2963u = C;

    /* renamed from: v  reason: collision with root package name */
    long f2964v = 0;

    /* renamed from: w  reason: collision with root package name */
    boolean f2965w = false;

    /* renamed from: x  reason: collision with root package name */
    Long f2966x = null;

    /* renamed from: y  reason: collision with root package name */
    Future<?> f2967y = null;

    /* renamed from: z  reason: collision with root package name */
    private boolean f2968z = false;

    class a implements u0.c<g1> {

        /* renamed from: androidx.camera.video.internal.encoder.f0$a$a  reason: collision with other inner class name */
        class C0027a implements u0.c<Void> {
            C0027a() {
            }

            /* renamed from: a */
            public void onSuccess(@Nullable Void voidR) {
            }

            public void onFailure(@NonNull Throwable th2) {
                if (th2 instanceof MediaCodec.CodecException) {
                    f0.this.z((MediaCodec.CodecException) th2);
                } else {
                    f0.this.y(0, th2.getMessage(), th2);
                }
            }
        }

        a() {
        }

        /* renamed from: a */
        public void onSuccess(g1 g1Var) {
            g1Var.c(f0.this.w());
            g1Var.a(true);
            g1Var.b();
            u0.f.b(g1Var.d(), new C0027a(), f0.this.f2950h);
        }

        public void onFailure(@NonNull Throwable th2) {
            f0.this.y(0, "Unable to acquire InputBuffer.", th2);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2971a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.video.internal.encoder.f0$e[] r0 = androidx.camera.video.internal.encoder.f0.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f2971a = r0
                androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.CONFIGURED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f2971a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.STARTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f2971a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.PAUSED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f2971a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.STOPPING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f2971a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.PENDING_START_PAUSED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f2971a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.PENDING_START     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f2971a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.PENDING_RELEASE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f2971a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.ERROR     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f2971a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.RELEASED     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.video.internal.encoder.f0.b.<clinit>():void");
        }
    }

    @RequiresApi
    private static class c {
        @NonNull
        static Surface a() {
            return MediaCodec.createPersistentInputSurface();
        }

        static void b(@NonNull MediaCodec mediaCodec, @NonNull Surface surface) {
            mediaCodec.setInputSurface(surface);
        }
    }

    class d implements k.a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<d2.a<? super l.a>, Executor> f2972a = new LinkedHashMap();

        /* renamed from: b  reason: collision with root package name */
        private l.a f2973b = l.a.INACTIVE;

        /* renamed from: c  reason: collision with root package name */
        private final List<ListenableFuture<g1>> f2974c = new ArrayList();

        d() {
        }

        /* access modifiers changed from: private */
        /* renamed from: p */
        public void q(@NonNull ListenableFuture<g1> listenableFuture) {
            if (!listenableFuture.cancel(true)) {
                i.i(listenableFuture.isDone());
                try {
                    listenableFuture.get().cancel();
                } catch (InterruptedException | CancellationException | ExecutionException e10) {
                    String str = f0.this.f2943a;
                    e2.l(str, "Unable to cancel the input buffer: " + e10);
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void r(ListenableFuture listenableFuture) {
            this.f2974c.remove(listenableFuture);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void s(c.a aVar) {
            l.a aVar2 = this.f2973b;
            if (aVar2 == l.a.ACTIVE) {
                ListenableFuture<g1> u10 = f0.this.u();
                u0.f.k(u10, aVar);
                aVar.a(new q0(this, u10), t0.a.a());
                this.f2974c.add(u10);
                u10.addListener(new r0(this, u10), f0.this.f2950h);
            } else if (aVar2 == l.a.INACTIVE) {
                aVar.f(new IllegalStateException("BufferProvider is not active."));
            } else {
                aVar.f(new IllegalStateException("Unknown state: " + this.f2973b));
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object t(c.a aVar) throws Exception {
            f0.this.f2950h.execute(new p0(this, aVar));
            return "acquireBuffer";
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void v(d2.a aVar, Executor executor) {
            this.f2972a.put((d2.a) i.g(aVar), (Executor) i.g(executor));
            executor.execute(new l0(aVar, this.f2973b));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void w(c.a aVar) {
            aVar.c(this.f2973b);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object x(c.a aVar) throws Exception {
            f0.this.f2950h.execute(new n0(this, aVar));
            return "fetchData";
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void y(d2.a aVar) {
            this.f2972a.remove(i.g(aVar));
        }

        /* access modifiers changed from: package-private */
        public void A(boolean z10) {
            l.a aVar;
            if (z10) {
                aVar = l.a.ACTIVE;
            } else {
                aVar = l.a.INACTIVE;
            }
            if (this.f2973b != aVar) {
                this.f2973b = aVar;
                if (aVar == l.a.INACTIVE) {
                    for (ListenableFuture<g1> cancel : this.f2974c) {
                        cancel.cancel(true);
                    }
                    this.f2974c.clear();
                }
                for (Map.Entry next : this.f2972a.entrySet()) {
                    try {
                        ((Executor) next.getValue()).execute(new i0(next, aVar));
                    } catch (RejectedExecutionException e10) {
                        e2.d(f0.this.f2943a, "Unable to post to the supplied executor.", e10);
                    }
                }
            }
        }

        @NonNull
        public ListenableFuture<l.a> b() {
            return androidx.concurrent.futures.c.a(new j0(this));
        }

        public void c(@NonNull Executor executor, @NonNull d2.a<? super l.a> aVar) {
            f0.this.f2950h.execute(new k0(this, aVar, executor));
        }

        public void d(@NonNull d2.a<? super l.a> aVar) {
            f0.this.f2950h.execute(new o0(this, aVar));
        }

        @NonNull
        public ListenableFuture<g1> e() {
            return androidx.concurrent.futures.c.a(new m0(this));
        }
    }

    enum e {
        CONFIGURED,
        STARTED,
        PAUSED,
        STOPPING,
        PENDING_START,
        PENDING_START_PAUSED,
        PENDING_RELEASE,
        ERROR,
        RELEASED
    }

    @RequiresApi
    class f extends MediaCodec.Callback {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final i1.d f2976a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f2977b = false;

        /* renamed from: c  reason: collision with root package name */
        private boolean f2978c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2979d = false;

        /* renamed from: e  reason: collision with root package name */
        private long f2980e = 0;

        /* renamed from: f  reason: collision with root package name */
        private long f2981f = 0;

        /* renamed from: g  reason: collision with root package name */
        private boolean f2982g = false;

        /* renamed from: h  reason: collision with root package name */
        private boolean f2983h = false;

        class a implements u0.c<Void> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ j f2985a;

            a(j jVar) {
                this.f2985a = jVar;
            }

            /* renamed from: a */
            public void onSuccess(@Nullable Void voidR) {
                f0.this.f2956n.remove(this.f2985a);
            }

            public void onFailure(@NonNull Throwable th2) {
                f0.this.f2956n.remove(this.f2985a);
                if (th2 instanceof MediaCodec.CodecException) {
                    f0.this.z((MediaCodec.CodecException) th2);
                } else {
                    f0.this.y(0, th2.getMessage(), th2);
                }
            }
        }

        f() {
            w2 w2Var = null;
            if (f0.this.f2945c) {
                this.f2976a = new i1.d(f0.this.f2959q, f1.e.a(f1.c.class) == null ? f0.this.f2958p : w2Var);
            } else {
                this.f2976a = null;
            }
        }

        private boolean i(@NonNull MediaCodec.BufferInfo bufferInfo) {
            if (this.f2979d) {
                e2.a(f0.this.f2943a, "Drop buffer by already reach end of stream.");
                return false;
            } else if (bufferInfo.size <= 0) {
                e2.a(f0.this.f2943a, "Drop buffer by invalid buffer size.");
                return false;
            } else if ((bufferInfo.flags & 2) != 0) {
                e2.a(f0.this.f2943a, "Drop buffer by codec config.");
                return false;
            } else {
                i1.d dVar = this.f2976a;
                if (dVar != null) {
                    bufferInfo.presentationTimeUs = dVar.b(bufferInfo.presentationTimeUs);
                }
                long j10 = bufferInfo.presentationTimeUs;
                if (j10 <= this.f2980e) {
                    e2.a(f0.this.f2943a, "Drop buffer by out of order buffer from MediaCodec.");
                    return false;
                }
                this.f2980e = j10;
                if (!f0.this.f2963u.contains(Long.valueOf(j10))) {
                    e2.a(f0.this.f2943a, "Drop buffer by not in start-stop range.");
                    f0 f0Var = f0.this;
                    if (f0Var.f2965w && bufferInfo.presentationTimeUs >= f0Var.f2963u.getUpper().longValue()) {
                        Future<?> future = f0.this.f2967y;
                        if (future != null) {
                            future.cancel(true);
                        }
                        f0.this.f2966x = Long.valueOf(bufferInfo.presentationTimeUs);
                        f0.this.a0();
                        f0.this.f2965w = false;
                    }
                    return false;
                } else if (s(bufferInfo)) {
                    e2.a(f0.this.f2943a, "Drop buffer by pause.");
                    return false;
                } else if (f0.this.x(bufferInfo) <= this.f2981f) {
                    e2.a(f0.this.f2943a, "Drop buffer by adjusted time is less than the last sent time.");
                    if (f0.this.f2945c && f0.D(bufferInfo)) {
                        this.f2983h = true;
                    }
                    return false;
                } else {
                    if (!this.f2978c && !this.f2983h && f0.this.f2945c) {
                        this.f2983h = true;
                    }
                    if (this.f2983h) {
                        if (!f0.D(bufferInfo)) {
                            e2.a(f0.this.f2943a, "Drop buffer by not a key frame.");
                            f0.this.W();
                            return false;
                        }
                        this.f2983h = false;
                    }
                    return true;
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void j(MediaCodec.CodecException codecException) {
            switch (b.f2971a[f0.this.f2962t.ordinal()]) {
                case 1:
                case 8:
                case 9:
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    f0.this.z(codecException);
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + f0.this.f2962t);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void k(int i10) {
            switch (b.f2971a[f0.this.f2962t.ordinal()]) {
                case 1:
                case 8:
                case 9:
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    f0.this.f2953k.offer(Integer.valueOf(i10));
                    f0.this.T();
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + f0.this.f2962t);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void l(Executor executor, m mVar) {
            if (f0.this.f2962t != e.ERROR) {
                try {
                    Objects.requireNonNull(mVar);
                    executor.execute(new c1(mVar));
                } catch (RejectedExecutionException e10) {
                    e2.d(f0.this.f2943a, "Unable to post to the supplied executor.", e10);
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void m(MediaCodec.BufferInfo bufferInfo, MediaCodec mediaCodec, int i10) {
            m mVar;
            Executor executor;
            switch (b.f2971a[f0.this.f2962t.ordinal()]) {
                case 1:
                case 8:
                case 9:
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    synchronized (f0.this.f2944b) {
                        f0 f0Var = f0.this;
                        mVar = f0Var.f2960r;
                        executor = f0Var.f2961s;
                    }
                    if (!this.f2977b) {
                        this.f2977b = true;
                        try {
                            Objects.requireNonNull(mVar);
                            executor.execute(new y0(mVar));
                        } catch (RejectedExecutionException e10) {
                            e2.d(f0.this.f2943a, "Unable to post to the supplied executor.", e10);
                        }
                    }
                    boolean z10 = false;
                    if (i(bufferInfo)) {
                        if (!this.f2978c) {
                            this.f2978c = true;
                        }
                        long x10 = f0.this.x(bufferInfo);
                        if (bufferInfo.presentationTimeUs != x10) {
                            if (x10 > this.f2981f) {
                                z10 = true;
                            }
                            i.i(z10);
                            bufferInfo.presentationTimeUs = x10;
                        }
                        this.f2981f = bufferInfo.presentationTimeUs;
                        try {
                            r(new j(mediaCodec, i10, bufferInfo), mVar, executor);
                        } catch (MediaCodec.CodecException e11) {
                            f0.this.z(e11);
                            return;
                        }
                    } else {
                        try {
                            f0.this.f2947e.releaseOutputBuffer(i10, false);
                        } catch (MediaCodec.CodecException e12) {
                            f0.this.z(e12);
                            return;
                        }
                    }
                    if (!this.f2979d && f0.B(bufferInfo)) {
                        this.f2979d = true;
                        f0.this.d0(new z0(this, executor, mVar));
                        return;
                    }
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + f0.this.f2962t);
            }
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ MediaFormat n(MediaFormat mediaFormat) {
            return mediaFormat;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void p(MediaFormat mediaFormat) {
            m mVar;
            Executor executor;
            switch (b.f2971a[f0.this.f2962t.ordinal()]) {
                case 1:
                case 8:
                case 9:
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    synchronized (f0.this.f2944b) {
                        f0 f0Var = f0.this;
                        mVar = f0Var.f2960r;
                        executor = f0Var.f2961s;
                    }
                    try {
                        executor.execute(new x0(mVar, mediaFormat));
                        return;
                    } catch (RejectedExecutionException e10) {
                        e2.d(f0.this.f2943a, "Unable to post to the supplied executor.", e10);
                        return;
                    }
                default:
                    throw new IllegalStateException("Unknown state: " + f0.this.f2962t);
            }
        }

        private void r(@NonNull j jVar, @NonNull m mVar, @NonNull Executor executor) {
            f0.this.f2956n.add(jVar);
            u0.f.b(jVar.b(), new a(jVar), f0.this.f2950h);
            try {
                executor.execute(new t0(mVar, jVar));
            } catch (RejectedExecutionException e10) {
                e2.d(f0.this.f2943a, "Unable to post to the supplied executor.", e10);
                jVar.close();
            }
        }

        private boolean s(@NonNull MediaCodec.BufferInfo bufferInfo) {
            Executor executor;
            m mVar;
            f0.this.e0(bufferInfo.presentationTimeUs);
            boolean C = f0.this.C(bufferInfo.presentationTimeUs);
            boolean z10 = this.f2982g;
            if (!z10 && C) {
                e2.a(f0.this.f2943a, "Switch to pause state");
                this.f2982g = true;
                synchronized (f0.this.f2944b) {
                    f0 f0Var = f0.this;
                    executor = f0Var.f2961s;
                    mVar = f0Var.f2960r;
                }
                Objects.requireNonNull(mVar);
                executor.execute(new a1(mVar));
                f0 f0Var2 = f0.this;
                if (f0Var2.f2962t == e.PAUSED && ((f0Var2.f2945c || f1.e.a(f1.a.class) == null) && (!f0.this.f2945c || f1.e.a(r.class) == null))) {
                    k.b bVar = f0.this.f2948f;
                    if (bVar instanceof d) {
                        ((d) bVar).A(false);
                    }
                    f0.this.Y(true);
                }
                f0.this.f2966x = Long.valueOf(bufferInfo.presentationTimeUs);
                f0 f0Var3 = f0.this;
                if (f0Var3.f2965w) {
                    Future<?> future = f0Var3.f2967y;
                    if (future != null) {
                        future.cancel(true);
                    }
                    f0.this.a0();
                    f0.this.f2965w = false;
                }
            } else if (z10 && !C) {
                e2.a(f0.this.f2943a, "Switch to resume state");
                this.f2982g = false;
                if (f0.this.f2945c && !f0.D(bufferInfo)) {
                    this.f2983h = true;
                }
            }
            return this.f2982g;
        }

        public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
            f0.this.f2950h.execute(new s0(this, codecException));
        }

        public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
            f0.this.f2950h.execute(new v0(this, i10));
        }

        public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) {
            f0.this.f2950h.execute(new u0(this, bufferInfo, mediaCodec, i10));
        }

        public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
            f0.this.f2950h.execute(new w0(this, mediaFormat));
        }
    }

    @RequiresApi
    class g implements k.c {

        /* renamed from: a  reason: collision with root package name */
        private final Object f2987a = new Object();

        /* renamed from: b  reason: collision with root package name */
        private Surface f2988b;

        /* renamed from: c  reason: collision with root package name */
        private final Set<Surface> f2989c = new HashSet();

        /* renamed from: d  reason: collision with root package name */
        private k.c.a f2990d;

        /* renamed from: e  reason: collision with root package name */
        private Executor f2991e;

        g() {
        }

        private void d(@NonNull Executor executor, @NonNull k.c.a aVar, @NonNull Surface surface) {
            try {
                executor.execute(new d1(aVar, surface));
            } catch (RejectedExecutionException e10) {
                e2.d(f0.this.f2943a, "Unable to post to the supplied executor.", e10);
            }
        }

        public void a(@NonNull Executor executor, @NonNull k.c.a aVar) {
            Surface surface;
            synchronized (this.f2987a) {
                this.f2990d = (k.c.a) i.g(aVar);
                this.f2991e = (Executor) i.g(executor);
                surface = this.f2988b;
            }
            if (surface != null) {
                d(executor, aVar, surface);
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            Surface surface;
            HashSet<Surface> hashSet;
            synchronized (this.f2987a) {
                surface = this.f2988b;
                this.f2988b = null;
                hashSet = new HashSet<>(this.f2989c);
                this.f2989c.clear();
            }
            if (surface != null) {
                surface.release();
            }
            for (Surface release : hashSet) {
                release.release();
            }
        }

        /* access modifiers changed from: package-private */
        @SuppressLint({"NewApi"})
        public void f() {
            Surface surface;
            k.c.a aVar;
            Executor executor;
            f1.g gVar = (f1.g) f1.e.a(f1.g.class);
            synchronized (this.f2987a) {
                if (gVar == null) {
                    if (this.f2988b == null) {
                        surface = c.a();
                        this.f2988b = surface;
                    } else {
                        surface = null;
                    }
                    c.b(f0.this.f2947e, this.f2988b);
                } else {
                    Surface surface2 = this.f2988b;
                    if (surface2 != null) {
                        this.f2989c.add(surface2);
                    }
                    surface = f0.this.f2947e.createInputSurface();
                    this.f2988b = surface;
                }
                aVar = this.f2990d;
                executor = this.f2991e;
            }
            if (surface != null && aVar != null && executor != null) {
                d(executor, aVar, surface);
            }
        }
    }

    public f0(@NonNull Executor executor, @NonNull n nVar) throws j1 {
        i1.b bVar = new i1.b();
        this.B = bVar;
        i.g(executor);
        i.g(nVar);
        this.f2950h = t0.a.f(executor);
        if (nVar instanceof a) {
            this.f2943a = "AudioEncoder";
            this.f2945c = false;
            this.f2948f = new d();
        } else if (nVar instanceof n1) {
            this.f2943a = "VideoEncoder";
            this.f2945c = true;
            this.f2948f = new g();
        } else {
            throw new j1("Unknown encoder config type");
        }
        w2 b10 = nVar.b();
        this.f2958p = b10;
        String str = this.f2943a;
        e2.a(str, "mInputTimebase = " + b10);
        MediaFormat a10 = nVar.a();
        this.f2946d = a10;
        String str2 = this.f2943a;
        e2.a(str2, "mMediaFormat = " + a10);
        MediaCodec a11 = bVar.a(a10);
        this.f2947e = a11;
        String str3 = this.f2943a;
        e2.e(str3, "Selected encoder: " + a11.getName());
        this.f2949g = v(this.f2945c, a11.getCodecInfo(), nVar.getMimeType());
        try {
            X();
            AtomicReference atomicReference = new AtomicReference();
            this.f2951i = u0.f.j(androidx.concurrent.futures.c.a(new x(atomicReference)));
            this.f2952j = (c.a) i.g((c.a) atomicReference.get());
            Z(e.CONFIGURED);
        } catch (MediaCodec.CodecException e10) {
            throw new j1((Throwable) e10);
        }
    }

    static boolean B(@NonNull MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 4) != 0;
    }

    static boolean D(@NonNull MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 1) != 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(c.a aVar) {
        this.f2954l.remove(aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(i1 i1Var) {
        this.f2955m.remove(i1Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(long j10) {
        switch (b.f2971a[this.f2962t.ordinal()]) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 8:
                return;
            case 2:
                String str = this.f2943a;
                e2.a(str, "Pause on " + m.j(j10));
                this.f2957o.addLast(Range.create(Long.valueOf(j10), Long.MAX_VALUE));
                Z(e.PAUSED);
                return;
            case 6:
                Z(e.PENDING_START_PAUSED);
                return;
            case 7:
            case 9:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + this.f2962t);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L() {
        switch (b.f2971a[this.f2962t.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 8:
                V();
                return;
            case 4:
            case 5:
            case 6:
                Z(e.PENDING_RELEASE);
                return;
            case 7:
            case 9:
                return;
            default:
                throw new IllegalStateException("Unknown state: " + this.f2962t);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M() {
        int i10 = b.f2971a[this.f2962t.ordinal()];
        if (i10 == 2) {
            W();
        } else if (i10 == 7 || i10 == 9) {
            throw new IllegalStateException("Encoder is released");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N() {
        this.A = true;
        if (this.f2968z) {
            this.f2947e.stop();
            X();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(long j10) {
        boolean z10;
        switch (b.f2971a[this.f2962t.ordinal()]) {
            case 1:
                this.f2966x = null;
                String str = this.f2943a;
                e2.a(str, "Start on " + m.j(j10));
                try {
                    if (this.f2968z) {
                        X();
                    }
                    this.f2963u = Range.create(Long.valueOf(j10), Long.MAX_VALUE);
                    this.f2947e.start();
                    k.b bVar = this.f2948f;
                    if (bVar instanceof d) {
                        ((d) bVar).A(true);
                    }
                    Z(e.STARTED);
                    return;
                } catch (MediaCodec.CodecException e10) {
                    z(e10);
                    return;
                }
            case 2:
            case 6:
            case 8:
                return;
            case 3:
                this.f2966x = null;
                Range removeLast = this.f2957o.removeLast();
                if (removeLast == null || ((Long) removeLast.getUpper()).longValue() != Long.MAX_VALUE) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                i.j(z10, "There should be a \"pause\" before \"resume\"");
                long longValue = ((Long) removeLast.getLower()).longValue();
                this.f2957o.addLast(Range.create(Long.valueOf(longValue), Long.valueOf(j10)));
                String str2 = this.f2943a;
                e2.a(str2, "Resume on " + m.j(j10) + "\nPaused duration = " + m.j(j10 - longValue));
                if ((this.f2945c || f1.e.a(f1.a.class) == null) && (!this.f2945c || f1.e.a(r.class) == null)) {
                    Y(false);
                    k.b bVar2 = this.f2948f;
                    if (bVar2 instanceof d) {
                        ((d) bVar2).A(true);
                    }
                }
                if (this.f2945c) {
                    W();
                }
                Z(e.STARTED);
                return;
            case 4:
            case 5:
                Z(e.PENDING_START);
                return;
            case 7:
            case 9:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + this.f2962t);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P() {
        if (this.f2965w) {
            e2.l(this.f2943a, "The data didn't reach the expected timestamp before timeout, stop the codec.");
            this.f2966x = null;
            a0();
            this.f2965w = false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q() {
        this.f2950h.execute(new u(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void R(long r7, long r9) {
        /*
            r6 = this;
            int[] r0 = androidx.camera.video.internal.encoder.f0.b.f2971a
            androidx.camera.video.internal.encoder.f0$e r1 = r6.f2962t
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L_0x00c3;
                case 2: goto L_0x0035;
                case 3: goto L_0x0035;
                case 4: goto L_0x00c3;
                case 5: goto L_0x002e;
                case 6: goto L_0x002e;
                case 7: goto L_0x0026;
                case 8: goto L_0x00c3;
                case 9: goto L_0x0026;
                default: goto L_0x000d;
            }
        L_0x000d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Unknown state: "
            r8.append(r9)
            androidx.camera.video.internal.encoder.f0$e r9 = r6.f2962t
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L_0x0026:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Encoder is released"
            r7.<init>(r8)
            throw r7
        L_0x002e:
            androidx.camera.video.internal.encoder.f0$e r7 = androidx.camera.video.internal.encoder.f0.e.CONFIGURED
            r6.Z(r7)
            goto L_0x00c3
        L_0x0035:
            androidx.camera.video.internal.encoder.f0$e r0 = r6.f2962t
            androidx.camera.video.internal.encoder.f0$e r1 = androidx.camera.video.internal.encoder.f0.e.STOPPING
            r6.Z(r1)
            android.util.Range<java.lang.Long> r1 = r6.f2963u
            java.lang.Comparable r1 = r1.getLower()
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00bb
            r3 = -1
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x0058
            goto L_0x0063
        L_0x0058:
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 >= 0) goto L_0x0064
            java.lang.String r7 = r6.f2943a
            java.lang.String r8 = "The expected stop time is less than the start time. Use current time as stop time."
            androidx.camera.core.e2.l(r7, r8)
        L_0x0063:
            r7 = r9
        L_0x0064:
            int r9 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r9 < 0) goto L_0x00b3
            java.lang.Long r9 = java.lang.Long.valueOf(r1)
            java.lang.Long r10 = java.lang.Long.valueOf(r7)
            android.util.Range r9 = android.util.Range.create(r9, r10)
            r6.f2963u = r9
            java.lang.String r9 = r6.f2943a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r1 = "Stop on "
            r10.append(r1)
            java.lang.String r7 = d1.m.j(r7)
            r10.append(r7)
            java.lang.String r7 = r10.toString()
            androidx.camera.core.e2.a(r9, r7)
            androidx.camera.video.internal.encoder.f0$e r7 = androidx.camera.video.internal.encoder.f0.e.PAUSED
            if (r0 != r7) goto L_0x009c
            java.lang.Long r7 = r6.f2966x
            if (r7 == 0) goto L_0x009c
            r6.a0()
            goto L_0x00c3
        L_0x009c:
            r7 = 1
            r6.f2965w = r7
            java.util.concurrent.ScheduledExecutorService r7 = t0.a.d()
            androidx.camera.video.internal.encoder.r r8 = new androidx.camera.video.internal.encoder.r
            r8.<init>(r6)
            r9 = 1000(0x3e8, double:4.94E-321)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.ScheduledFuture r7 = r7.schedule(r8, r9, r0)
            r6.f2967y = r7
            goto L_0x00c3
        L_0x00b3:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            java.lang.String r8 = "The start time should be before the stop time."
            r7.<init>(r8)
            throw r7
        L_0x00bb:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            java.lang.String r8 = "There should be a \"start\" before \"stop\""
            r7.<init>(r8)
            throw r7
        L_0x00c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.video.internal.encoder.f0.R(long, long):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(List list, Runnable runnable) {
        if (!list.isEmpty()) {
            e2.a(this.f2943a, "encoded data and input buffers are returned");
        }
        if (!(this.f2948f instanceof g) || this.A) {
            this.f2947e.stop();
        } else {
            this.f2947e.flush();
            this.f2968z = true;
        }
        if (runnable != null) {
            runnable.run();
        }
        A();
    }

    private void V() {
        if (this.f2968z) {
            this.f2947e.stop();
            this.f2968z = false;
        }
        this.f2947e.release();
        k.b bVar = this.f2948f;
        if (bVar instanceof g) {
            ((g) bVar).e();
        }
        Z(e.RELEASED);
        this.f2952j.c(null);
    }

    private void X() {
        this.f2963u = C;
        this.f2964v = 0;
        this.f2957o.clear();
        this.f2953k.clear();
        for (c.a<g1> d10 : this.f2954l) {
            d10.d();
        }
        this.f2954l.clear();
        this.f2947e.reset();
        this.f2968z = false;
        this.A = false;
        this.f2965w = false;
        Future<?> future = this.f2967y;
        if (future != null) {
            future.cancel(true);
            this.f2967y = null;
        }
        this.f2947e.setCallback(new f());
        this.f2947e.configure(this.f2946d, (Surface) null, (MediaCrypto) null, 1);
        k.b bVar = this.f2948f;
        if (bVar instanceof g) {
            ((g) bVar).f();
        }
    }

    private void Z(e eVar) {
        if (this.f2962t != eVar) {
            String str = this.f2943a;
            e2.a(str, "Transitioning encoder internal state: " + this.f2962t + " --> " + eVar);
            this.f2962t = eVar;
        }
    }

    /* access modifiers changed from: private */
    public void b0() {
        u0.f.b(u(), new a(), this.f2950h);
    }

    @NonNull
    private static e1 v(boolean z10, @NonNull MediaCodecInfo mediaCodecInfo, @NonNull String str) throws j1 {
        if (z10) {
            return new p1(mediaCodecInfo, str);
        }
        return new b(mediaCodecInfo, str);
    }

    /* access modifiers changed from: package-private */
    public void A() {
        e eVar = this.f2962t;
        if (eVar == e.PENDING_RELEASE) {
            V();
            return;
        }
        if (!this.f2968z) {
            X();
        }
        Z(e.CONFIGURED);
        if (eVar == e.PENDING_START || eVar == e.PENDING_START_PAUSED) {
            start();
            if (eVar == e.PENDING_START_PAUSED) {
                pause();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean C(long j10) {
        for (Range next : this.f2957o) {
            if (!next.contains(Long.valueOf(j10))) {
                if (j10 < ((Long) next.getLower()).longValue()) {
                    break;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void T() {
        while (!this.f2954l.isEmpty() && !this.f2953k.isEmpty()) {
            c.a poll = this.f2954l.poll();
            try {
                i1 i1Var = new i1(this.f2947e, this.f2953k.poll().intValue());
                if (poll.c(i1Var)) {
                    this.f2955m.add(i1Var);
                    i1Var.d().addListener(new c0(this, i1Var), this.f2950h);
                } else {
                    i1Var.cancel();
                }
            } catch (MediaCodec.CodecException e10) {
                z(e10);
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: U */
    public void G(int i10, @Nullable String str, @Nullable Throwable th2) {
        m mVar;
        Executor executor;
        synchronized (this.f2944b) {
            mVar = this.f2960r;
            executor = this.f2961s;
        }
        try {
            executor.execute(new e0(mVar, i10, str, th2));
        } catch (RejectedExecutionException e10) {
            e2.d(this.f2943a, "Unable to post to the supplied executor.", e10);
        }
    }

    /* access modifiers changed from: package-private */
    public void W() {
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.f2947e.setParameters(bundle);
    }

    /* access modifiers changed from: package-private */
    public void Y(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("drop-input-frames", z10 ? 1 : 0);
        this.f2947e.setParameters(bundle);
    }

    @NonNull
    public k.b a() {
        return this.f2948f;
    }

    /* access modifiers changed from: package-private */
    public void a0() {
        k.b bVar = this.f2948f;
        if (bVar instanceof d) {
            ((d) bVar).A(false);
            ArrayList arrayList = new ArrayList();
            for (g1 d10 : this.f2955m) {
                arrayList.add(d10.d());
            }
            u0.f.n(arrayList).addListener(new q(this), this.f2950h);
        } else if (bVar instanceof g) {
            try {
                this.f2947e.signalEndOfInputStream();
            } catch (MediaCodec.CodecException e10) {
                z(e10);
            }
        }
    }

    public void b(@NonNull m mVar, @NonNull Executor executor) {
        synchronized (this.f2944b) {
            this.f2960r = mVar;
            this.f2961s = executor;
        }
    }

    public void c(long j10) {
        this.f2950h.execute(new b0(this, j10, w()));
    }

    public void c0() {
        this.f2950h.execute(new y(this));
    }

    public void d() {
        this.f2950h.execute(new v(this));
    }

    /* access modifiers changed from: package-private */
    public void d0(@Nullable Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        for (j b10 : this.f2956n) {
            arrayList.add(b10.b());
        }
        for (g1 d10 : this.f2955m) {
            arrayList.add(d10.d());
        }
        if (!arrayList.isEmpty()) {
            String str = this.f2943a;
            e2.a(str, "Waiting for resources to return. encoded data = " + this.f2956n.size() + ", input buffers = " + this.f2955m.size());
        }
        u0.f.n(arrayList).addListener(new d0(this, arrayList, runnable), this.f2950h);
    }

    /* access modifiers changed from: package-private */
    public void e0(long j10) {
        while (!this.f2957o.isEmpty()) {
            Range first = this.f2957o.getFirst();
            if (j10 > ((Long) first.getUpper()).longValue()) {
                this.f2957o.removeFirst();
                this.f2964v += ((Long) first.getUpper()).longValue() - ((Long) first.getLower()).longValue();
                e2.a(this.f2943a, "Total paused duration = " + m.j(this.f2964v));
            } else {
                return;
            }
        }
    }

    public void pause() {
        this.f2950h.execute(new p(this, w()));
    }

    public void release() {
        this.f2950h.execute(new a0(this));
    }

    public void start() {
        this.f2950h.execute(new w(this, w()));
    }

    public void stop() {
        c(-1);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ListenableFuture<g1> u() {
        switch (b.f2971a[this.f2962t.ordinal()]) {
            case 1:
                return u0.f.f(new IllegalStateException("Encoder is not started yet."));
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                AtomicReference atomicReference = new AtomicReference();
                ListenableFuture<g1> a10 = androidx.concurrent.futures.c.a(new s(atomicReference));
                c.a aVar = (c.a) i.g((c.a) atomicReference.get());
                this.f2954l.offer(aVar);
                aVar.a(new t(this, aVar), this.f2950h);
                T();
                return a10;
            case 8:
                return u0.f.f(new IllegalStateException("Encoder is in error state."));
            case 9:
                return u0.f.f(new IllegalStateException("Encoder is released."));
            default:
                throw new IllegalStateException("Unknown state: " + this.f2962t);
        }
    }

    /* access modifiers changed from: package-private */
    public long w() {
        return this.f2959q.b();
    }

    /* access modifiers changed from: package-private */
    public long x(@NonNull MediaCodec.BufferInfo bufferInfo) {
        long j10 = this.f2964v;
        if (j10 > 0) {
            return bufferInfo.presentationTimeUs - j10;
        }
        return bufferInfo.presentationTimeUs;
    }

    /* access modifiers changed from: package-private */
    public void y(int i10, @Nullable String str, @Nullable Throwable th2) {
        switch (b.f2971a[this.f2962t.ordinal()]) {
            case 1:
                G(i10, str, th2);
                X();
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                Z(e.ERROR);
                d0(new z(this, i10, str, th2));
                return;
            case 8:
                String str2 = this.f2943a;
                e2.m(str2, "Get more than one error: " + str + "(" + i10 + ")", th2);
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: package-private */
    public void z(@NonNull MediaCodec.CodecException codecException) {
        y(1, codecException.getMessage(), codecException);
    }
}
