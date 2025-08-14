package d1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager$AudioRecordingCallback;
import android.media.AudioRecord;
import android.media.AudioRecord$Builder;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.d2;
import androidx.camera.video.internal.encoder.g1;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.auto.value.AutoValue;
import com.google.common.util.concurrent.ListenableFuture;
import d1.k;
import d1.l;
import e1.j;
import e1.n;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi
public final class h {

    /* renamed from: q  reason: collision with root package name */
    public static final List<Integer> f10807q = Collections.unmodifiableList(Arrays.asList(new Integer[]{Integer.valueOf(OpusUtil.SAMPLE_RATE), 44100, 22050, 11025, 8000, 4800}));

    /* renamed from: a  reason: collision with root package name */
    final Executor f10808a;

    /* renamed from: b  reason: collision with root package name */
    private AudioManager$AudioRecordingCallback f10809b;

    /* renamed from: c  reason: collision with root package name */
    AtomicBoolean f10810c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    final AudioRecord f10811d;

    /* renamed from: e  reason: collision with root package name */
    final int f10812e;

    /* renamed from: f  reason: collision with root package name */
    final int f10813f;

    /* renamed from: g  reason: collision with root package name */
    final int f10814g;

    /* renamed from: h  reason: collision with root package name */
    long f10815h = 0;

    /* renamed from: i  reason: collision with root package name */
    f f10816i = f.CONFIGURED;

    /* renamed from: j  reason: collision with root package name */
    l.a f10817j = l.a.INACTIVE;

    /* renamed from: k  reason: collision with root package name */
    boolean f10818k;

    /* renamed from: l  reason: collision with root package name */
    Executor f10819l;

    /* renamed from: m  reason: collision with root package name */
    e f10820m;

    /* renamed from: n  reason: collision with root package name */
    l<g1> f10821n;

    /* renamed from: o  reason: collision with root package name */
    private u0.c<g1> f10822o;

    /* renamed from: p  reason: collision with root package name */
    private d2.a<l.a> f10823p;

    class a implements d2.a<l.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f10824a;

        a(l lVar) {
            this.f10824a = lVar;
        }

        /* renamed from: b */
        public void a(@Nullable l.a aVar) {
            if (h.this.f10821n == this.f10824a) {
                e2.a("AudioSource", "Receive BufferProvider state change: " + h.this.f10817j + " to " + aVar);
                h hVar = h.this;
                hVar.f10817j = aVar;
                hVar.H();
            }
        }

        public void onError(@NonNull Throwable th2) {
            h hVar = h.this;
            if (hVar.f10821n == this.f10824a) {
                hVar.w(th2);
            }
        }
    }

    class b implements u0.c<g1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f10826a;

        b(l lVar) {
            this.f10826a = lVar;
        }

        /* renamed from: a */
        public void onSuccess(g1 g1Var) {
            h hVar = h.this;
            if (!hVar.f10818k || hVar.f10821n != this.f10826a) {
                g1Var.cancel();
                return;
            }
            ByteBuffer e10 = g1Var.e();
            h hVar2 = h.this;
            int read = hVar2.f10811d.read(e10, hVar2.f10812e);
            if (read > 0) {
                e10.limit(read);
                g1Var.c(h.this.k());
                g1Var.b();
                h hVar3 = h.this;
                hVar3.f10815h += (long) (read / hVar3.f10814g);
            } else {
                e2.l("AudioSource", "Unable to read data from AudioRecord.");
                g1Var.cancel();
            }
            h.this.z();
        }

        public void onFailure(@NonNull Throwable th2) {
            if (h.this.f10821n != this.f10826a) {
                e2.a("AudioSource", "Unable to get input buffer, the BufferProvider could be transitioning to INACTIVE state.");
                h.this.w(th2);
            }
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10828a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                d1.h$f[] r0 = d1.h.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10828a = r0
                d1.h$f r1 = d1.h.f.CONFIGURED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10828a     // Catch:{ NoSuchFieldError -> 0x001d }
                d1.h$f r1 = d1.h.f.STARTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10828a     // Catch:{ NoSuchFieldError -> 0x0028 }
                d1.h$f r1 = d1.h.f.RELEASED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: d1.h.c.<clinit>():void");
        }
    }

    @RequiresApi
    class d extends AudioManager$AudioRecordingCallback {
        d() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(boolean z10) {
            h.this.f10820m.a(z10);
        }

        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            super.onRecordingConfigChanged(list);
            h hVar = h.this;
            if (hVar.f10819l != null && hVar.f10820m != null) {
                for (AudioRecordingConfiguration next : list) {
                    if (e1.c.a(next) == h.this.f10811d.getAudioSessionId()) {
                        boolean a10 = j.a(next);
                        if (h.this.f10810c.getAndSet(a10) != a10) {
                            h.this.f10819l.execute(new i(this, a10));
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public interface e {
        void a(boolean z10);

        void onError(@NonNull Throwable th2);
    }

    enum f {
        CONFIGURED,
        STARTED,
        RELEASED
    }

    @AutoValue
    public static abstract class g {

        @AutoValue.Builder
        public static abstract class a {
            a() {
            }

            /* access modifiers changed from: package-private */
            public abstract g a();

            @NonNull
            public final g b() {
                g a10 = a();
                String str = "";
                if (a10.c() == -1) {
                    str = str + " audioSource";
                }
                if (a10.e() <= 0) {
                    str = str + " sampleRate";
                }
                if (a10.d() <= 0) {
                    str = str + " channelCount";
                }
                if (a10.b() == -1) {
                    str = str + " audioFormat";
                }
                if (str.isEmpty()) {
                    return a10;
                }
                throw new IllegalArgumentException("Required settings missing or non-positive:" + str);
            }

            @NonNull
            public abstract a c(int i10);

            @NonNull
            public abstract a d(int i10);

            @NonNull
            public abstract a e(int i10);

            @NonNull
            public abstract a f(int i10);
        }

        g() {
        }

        @SuppressLint({"Range"})
        @NonNull
        public static a a() {
            return new k.b().d(-1).f(-1).e(-1).c(-1);
        }

        public abstract int b();

        public abstract int c();

        public abstract int d();

        public abstract int e();
    }

    public h(@NonNull g gVar, @NonNull Executor executor, @Nullable Context context) throws j {
        boolean z10 = false;
        if (o(gVar.e(), gVar.d(), gVar.b())) {
            int m10 = m(gVar.e(), gVar.d(), gVar.b());
            i.i(m10 > 0 ? true : z10);
            Executor f10 = t0.a.f(executor);
            this.f10808a = f10;
            int i10 = m10 * 2;
            this.f10812e = i10;
            this.f10813f = gVar.e();
            try {
                this.f10814g = l(gVar.b(), gVar.d());
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 23) {
                    AudioFormat build = new AudioFormat.Builder().setSampleRate(gVar.e()).setChannelMask(i(gVar.d())).setEncoding(gVar.b()).build();
                    AudioRecord$Builder b10 = e1.a.b();
                    if (i11 >= 31 && context != null) {
                        n.c(b10, context);
                    }
                    e1.a.d(b10, gVar.c());
                    e1.a.c(b10, build);
                    e1.a.e(b10, i10);
                    this.f10811d = e1.a.a(b10);
                } else {
                    this.f10811d = new AudioRecord(gVar.c(), gVar.e(), h(gVar.d()), gVar.b(), i10);
                }
                if (this.f10811d.getState() != 1) {
                    this.f10811d.release();
                    throw new j("Unable to initialize AudioRecord");
                } else if (i11 >= 29) {
                    d dVar = new d();
                    this.f10809b = dVar;
                    j.b(this.f10811d, f10, dVar);
                }
            } catch (IllegalArgumentException e10) {
                throw new j("Unable to create AudioRecord", e10);
            }
        } else {
            throw new UnsupportedOperationException(String.format("The combination of sample rate %d, channel count %d and audio format %d is not supported.", new Object[]{Integer.valueOf(gVar.e()), Integer.valueOf(gVar.d()), Integer.valueOf(gVar.b())}));
        }
    }

    private void E() {
        if (!this.f10818k) {
            try {
                e2.a("AudioSource", "startSendingAudio");
                this.f10811d.startRecording();
                if (this.f10811d.getRecordingState() == 3) {
                    this.f10815h = 0;
                    this.f10818k = true;
                    z();
                    return;
                }
                throw new IllegalStateException("Unable to start AudioRecord with state: " + this.f10811d.getRecordingState());
            } catch (IllegalStateException e10) {
                e2.m("AudioSource", "Failed to start AudioRecord", e10);
                C(f.CONFIGURED);
                w(new j("Unable to start the audio record.", e10));
            }
        }
    }

    private void G() {
        if (this.f10818k) {
            this.f10818k = false;
            try {
                e2.a("AudioSource", "stopSendingAudio");
                this.f10811d.stop();
                if (this.f10811d.getRecordingState() != 1) {
                    throw new IllegalStateException("Unable to stop AudioRecord with state: " + this.f10811d.getRecordingState());
                }
            } catch (IllegalStateException e10) {
                e2.m("AudioSource", "Failed to stop AudioRecord", e10);
                w(e10);
            }
        }
    }

    private static int h(int i10) {
        return i10 == 1 ? 16 : 12;
    }

    private static int i(int i10) {
        return i10 == 1 ? 16 : 12;
    }

    private static long j(int i10, long j10, @NonNull AudioTimestamp audioTimestamp) {
        long nanos = audioTimestamp.nanoTime + ((TimeUnit.SECONDS.toNanos(1) * (j10 - audioTimestamp.framePosition)) / ((long) i10));
        if (nanos < 0) {
            return 0;
        }
        return TimeUnit.NANOSECONDS.toMicros(nanos);
    }

    private static int l(int i10, int i11) {
        boolean z10;
        if (i11 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.i(z10);
        if (i10 == 2) {
            return i11 * 2;
        }
        if (i10 == 3) {
            return i11;
        }
        if (i10 != 4) {
            if (i10 == 21) {
                return i11 * 3;
            }
            if (i10 != 22) {
                throw new IllegalArgumentException("Invalid audio format: " + i10);
            }
        }
        return i11 * 4;
    }

    private static int m(int i10, int i11, int i12) {
        return AudioRecord.getMinBufferSize(i10, h(i11), i12);
    }

    private static boolean n() {
        return f1.e.a(f1.b.class) != null;
    }

    public static boolean o(int i10, int i11, int i12) {
        return i10 > 0 && i11 > 0 && m(i10, i11, i12) > 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) {
        this.f10820m.onError(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(c.a aVar) {
        try {
            int i10 = c.f10828a[this.f10816i.ordinal()];
            if (i10 == 1 || i10 == 2) {
                y((l<g1>) null);
                if (Build.VERSION.SDK_INT >= 29) {
                    j.c(this.f10811d, this.f10809b);
                }
                this.f10811d.release();
                G();
                C(f.RELEASED);
            }
            aVar.c(null);
        } catch (Throwable th2) {
            aVar.f(th2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object r(c.a aVar) throws Exception {
        this.f10808a.execute(new g(this, aVar));
        return "AudioSource-release";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Executor executor, e eVar) {
        int i10 = c.f10828a[this.f10816i.ordinal()];
        if (i10 == 1) {
            this.f10819l = executor;
            this.f10820m = eVar;
        } else if (i10 == 2 || i10 == 3) {
            throw new AssertionError("The audio recording callback must be registered before the audio source is started.");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(l lVar) {
        int i10 = c.f10828a[this.f10816i.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (this.f10821n != lVar) {
                y(lVar);
            }
        } else if (i10 == 3) {
            throw new AssertionError("AudioRecorder is released");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() {
        int i10 = c.f10828a[this.f10816i.ordinal()];
        if (i10 == 1) {
            C(f.STARTED);
            H();
        } else if (i10 == 3) {
            throw new AssertionError("AudioRecorder is released");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() {
        int i10 = c.f10828a[this.f10816i.ordinal()];
        if (i10 == 2) {
            C(f.CONFIGURED);
            H();
        } else if (i10 == 3) {
            e2.l("AudioSource", "AudioRecorder is released. Calling stop() is a no-op.");
        }
    }

    private void y(@Nullable l<g1> lVar) {
        l<g1> lVar2 = this.f10821n;
        if (lVar2 != null) {
            lVar2.d(this.f10823p);
            this.f10821n = null;
            this.f10823p = null;
            this.f10822o = null;
        }
        this.f10817j = l.a.INACTIVE;
        H();
        if (lVar != null) {
            this.f10821n = lVar;
            this.f10823p = new a(lVar);
            this.f10822o = new b(lVar);
            this.f10821n.c(this.f10808a, this.f10823p);
        }
    }

    public void A(@NonNull Executor executor, @NonNull e eVar) {
        this.f10808a.execute(new e(this, executor, eVar));
    }

    public void B(@NonNull l<g1> lVar) {
        this.f10808a.execute(new b(this, lVar));
    }

    /* access modifiers changed from: package-private */
    public void C(f fVar) {
        e2.a("AudioSource", "Transitioning internal state: " + this.f10816i + " --> " + fVar);
        this.f10816i = fVar;
    }

    public void D() {
        this.f10808a.execute(new a(this));
    }

    public void F() {
        this.f10808a.execute(new d(this));
    }

    /* access modifiers changed from: package-private */
    public void H() {
        if (this.f10816i == f.STARTED && this.f10817j == l.a.ACTIVE) {
            E();
        } else {
            G();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long k() {
        /*
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = -1
            r3 = 24
            if (r0 < r3) goto L_0x002c
            boolean r0 = n()
            if (r0 != 0) goto L_0x002c
            android.media.AudioTimestamp r0 = new android.media.AudioTimestamp
            r0.<init>()
            android.media.AudioRecord r3 = r6.f10811d
            r4 = 0
            int r3 = e1.c.b(r3, r0, r4)
            if (r3 != 0) goto L_0x0025
            int r3 = r6.f10813f
            long r4 = r6.f10815h
            long r3 = j(r3, r4, r0)
            goto L_0x002d
        L_0x0025:
            java.lang.String r0 = "AudioSource"
            java.lang.String r3 = "Unable to get audio timestamp"
            androidx.camera.core.e2.l(r0, r3)
        L_0x002c:
            r3 = r1
        L_0x002d:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x003b
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r1 = java.lang.System.nanoTime()
            long r3 = r0.toMicros(r1)
        L_0x003b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.h.k():long");
    }

    /* access modifiers changed from: package-private */
    public void w(Throwable th2) {
        Executor executor = this.f10819l;
        if (executor != null && this.f10820m != null) {
            executor.execute(new f(this, th2));
        }
    }

    @NonNull
    public ListenableFuture<Void> x() {
        return androidx.concurrent.futures.c.a(new c(this));
    }

    /* access modifiers changed from: package-private */
    public void z() {
        u0.f.b(this.f10821n.e(), this.f10822o, this.f10808a);
    }
}
