package androidx.camera.core;

import android.media.AudioRecord;
import android.media.CamcorderProfile;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.e3;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z0;
import androidx.camera.core.impl.z1;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import v0.j;

@RequiresApi
@Deprecated
public final class v3 extends p3 {
    public static final d K = new d();
    private static final int[] L = {8, 6, 5, 4};
    @Nullable
    private volatile AudioRecord A;
    private volatile int B;
    private volatile boolean C;
    private int D;
    private int E;
    private int F;
    private z0 G;
    private final AtomicBoolean H;
    private e I;
    @Nullable
    private Throwable J;

    /* renamed from: m  reason: collision with root package name */
    private final Object f2791m;

    /* renamed from: n  reason: collision with root package name */
    private final AtomicBoolean f2792n;

    /* renamed from: o  reason: collision with root package name */
    private final AtomicBoolean f2793o;

    /* renamed from: p  reason: collision with root package name */
    private HandlerThread f2794p;

    /* renamed from: q  reason: collision with root package name */
    private Handler f2795q;

    /* renamed from: r  reason: collision with root package name */
    private HandlerThread f2796r;

    /* renamed from: s  reason: collision with root package name */
    private Handler f2797s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    MediaCodec f2798t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    private MediaCodec f2799u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private ListenableFuture<Void> f2800v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    private n2.b f2801w;

    /* renamed from: x  reason: collision with root package name */
    private int f2802x;

    /* renamed from: y  reason: collision with root package name */
    private int f2803y;

    /* renamed from: z  reason: collision with root package name */
    Surface f2804z;

    class a implements n2.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f2805a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Size f2806b;

        a(String str, Size size) {
            this.f2805a = str;
            this.f2806b = size;
        }

        public void a(@NonNull n2 n2Var, @NonNull n2.f fVar) {
            if (v3.this.q(this.f2805a)) {
                v3.this.Y(this.f2805a, this.f2806b);
                v3.this.u();
            }
        }
    }

    @RequiresApi
    private static class b {
        static int a(MediaCodec.CodecException codecException) {
            return codecException.getErrorCode();
        }
    }

    public static final class c implements c3.a<v3, e3, c> {

        /* renamed from: a  reason: collision with root package name */
        private final a2 f2808a;

        public c() {
            this(a2.L());
        }

        @NonNull
        static c c(@NonNull u0 u0Var) {
            return new c(a2.M(u0Var));
        }

        @NonNull
        public z1 a() {
            return this.f2808a;
        }

        @NonNull
        /* renamed from: d */
        public e3 b() {
            return new e3(f2.J(this.f2808a));
        }

        @NonNull
        public c e(int i10) {
            a().o(e3.E, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c f(int i10) {
            a().o(e3.G, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c g(int i10) {
            a().o(e3.H, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c h(int i10) {
            a().o(e3.F, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c i(int i10) {
            a().o(e3.C, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c j(int i10) {
            a().o(e3.D, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c k(@NonNull Size size) {
            a().o(n1.f2333l, size);
            return this;
        }

        @NonNull
        public c l(int i10) {
            a().o(c3.f2276r, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c m(int i10) {
            a().o(n1.f2328g, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c n(@NonNull Class<v3> cls) {
            a().o(j.f15714x, cls);
            if (a().d(j.f15713w, null) == null) {
                o(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        public c o(@NonNull String str) {
            a().o(j.f15713w, str);
            return this;
        }

        @NonNull
        public c p(int i10) {
            a().o(e3.B, Integer.valueOf(i10));
            return this;
        }

        private c(@NonNull a2 a2Var) {
            Class<v3> cls = v3.class;
            this.f2808a = a2Var;
            Class cls2 = (Class) a2Var.d(j.f15714x, null);
            if (cls2 == null || cls2.equals(cls)) {
                n(cls);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
        }
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private static final Size f2809a;

        /* renamed from: b  reason: collision with root package name */
        private static final e3 f2810b;

        static {
            Size size = new Size(1920, 1080);
            f2809a = size;
            f2810b = new c().p(30).i(8388608).j(1).e(64000).h(8000).f(1).g(1024).k(size).l(3).m(1).b();
        }

        @NonNull
        public e3 a() {
            return f2810b;
        }
    }

    enum e {
        VIDEO_ENCODER_INIT_STATUS_UNINITIALIZED,
        VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED,
        VIDEO_ENCODER_INIT_STATUS_INSUFFICIENT_RESOURCE,
        VIDEO_ENCODER_INIT_STATUS_RESOURCE_RECLAIMED
    }

    private AudioRecord O(e3 e3Var) {
        int i10;
        if (this.D == 1) {
            i10 = 16;
        } else {
            i10 = 12;
        }
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(this.E, i10, 2);
            if (minBufferSize <= 0) {
                minBufferSize = e3Var.J();
            }
            int i11 = minBufferSize;
            AudioRecord audioRecord = new AudioRecord(5, this.E, i10, 2, i11 * 2);
            if (audioRecord.getState() != 1) {
                return null;
            }
            this.B = i11;
            e2.e("VideoCapture", "source: 5 audioSampleRate: " + this.E + " channelConfig: " + i10 + " audioFormat: " + 2 + " bufferSize: " + i11);
            return audioRecord;
        } catch (Exception e10) {
            e2.d("VideoCapture", "Exception, keep trying.", e10);
            return null;
        }
    }

    private MediaFormat P() {
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, this.E, this.D);
        createAudioFormat.setInteger("aac-profile", 2);
        createAudioFormat.setInteger("bitrate", this.F);
        return createAudioFormat;
    }

    private static MediaFormat Q(e3 e3Var, Size size) {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MimeTypes.VIDEO_H264, size.getWidth(), size.getHeight());
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", e3Var.L());
        createVideoFormat.setInteger("frame-rate", e3Var.N());
        createVideoFormat.setInteger("i-frame-interval", e3Var.M());
        return createVideoFormat;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void S(boolean z10, MediaCodec mediaCodec) {
        if (z10 && mediaCodec != null) {
            mediaCodec.release();
        }
    }

    private void U() {
        this.f2796r.quitSafely();
        MediaCodec mediaCodec = this.f2799u;
        if (mediaCodec != null) {
            mediaCodec.release();
            this.f2799u = null;
        }
        if (this.A != null) {
            this.A.release();
            this.A = null;
        }
    }

    private void V(boolean z10) {
        z0 z0Var = this.G;
        if (z0Var != null) {
            MediaCodec mediaCodec = this.f2798t;
            z0Var.c();
            this.G.i().addListener(new s3(z10, mediaCodec), t0.a.d());
            if (z10) {
                this.f2798t = null;
            }
            this.f2804z = null;
            this.G = null;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: W */
    public void R() {
        this.f2794p.quitSafely();
        U();
        if (this.f2804z != null) {
            V(true);
        }
    }

    private void X(Size size, String str) {
        boolean z10 = false;
        try {
            int[] iArr = L;
            int length = iArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                int i11 = iArr[i10];
                if (CamcorderProfile.hasProfile(Integer.parseInt(str), i11)) {
                    CamcorderProfile camcorderProfile = CamcorderProfile.get(Integer.parseInt(str), i11);
                    if (size.getWidth() == camcorderProfile.videoFrameWidth && size.getHeight() == camcorderProfile.videoFrameHeight) {
                        this.D = camcorderProfile.audioChannels;
                        this.E = camcorderProfile.audioSampleRate;
                        this.F = camcorderProfile.audioBitRate;
                        z10 = true;
                        break;
                    }
                }
                i10++;
            }
        } catch (NumberFormatException unused) {
            e2.e("VideoCapture", "The camera Id is not an integer because the camera may be a removable device. Use the default values for the audio related settings.");
        }
        if (!z10) {
            e3 e3Var = (e3) g();
            this.D = e3Var.I();
            this.E = e3Var.K();
            this.F = e3Var.H();
        }
    }

    public void B() {
        T();
        ListenableFuture<Void> listenableFuture = this.f2800v;
        if (listenableFuture != null) {
            listenableFuture.addListener(new t3(this), t0.a.d());
        } else {
            R();
        }
    }

    public void E() {
        T();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Size F(@NonNull Size size) {
        if (this.f2804z != null) {
            this.f2798t.stop();
            this.f2798t.release();
            this.f2799u.stop();
            this.f2799u.release();
            V(false);
        }
        try {
            this.f2798t = MediaCodec.createEncoderByType(MimeTypes.VIDEO_H264);
            this.f2799u = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AAC);
            Y(f(), size);
            s();
            return size;
        } catch (IOException e10) {
            throw new IllegalStateException("Unable to create MediaCodec due to: " + e10.getCause());
        }
    }

    /* access modifiers changed from: package-private */
    public void Y(@NonNull String str, @NonNull Size size) {
        e3 e3Var = (e3) g();
        this.f2798t.reset();
        this.I = e.VIDEO_ENCODER_INIT_STATUS_UNINITIALIZED;
        try {
            this.f2798t.configure(Q(e3Var, size), (Surface) null, (MediaCrypto) null, 1);
            if (this.f2804z != null) {
                V(false);
            }
            Surface createInputSurface = this.f2798t.createInputSurface();
            this.f2804z = createInputSurface;
            this.f2801w = n2.b.o(e3Var);
            z0 z0Var = this.G;
            if (z0Var != null) {
                z0Var.c();
            }
            q1 q1Var = new q1(this.f2804z, size, i());
            this.G = q1Var;
            ListenableFuture<Void> i10 = q1Var.i();
            Objects.requireNonNull(createInputSurface);
            i10.addListener(new u3(createInputSurface), t0.a.d());
            this.f2801w.h(this.G);
            this.f2801w.f(new a(str, size));
            J(this.f2801w.m());
            this.H.set(true);
            X(size, str);
            this.f2799u.reset();
            this.f2799u.configure(P(), (Surface) null, (MediaCrypto) null, 1);
            if (this.A != null) {
                this.A.release();
            }
            this.A = O(e3Var);
            if (this.A == null) {
                e2.c("VideoCapture", "AudioRecord object cannot initialized correctly!");
                this.H.set(false);
            }
            synchronized (this.f2791m) {
                this.f2802x = -1;
                this.f2803y = -1;
            }
            this.C = false;
        } catch (MediaCodec.CodecException e10) {
            if (Build.VERSION.SDK_INT >= 23) {
                int a10 = b.a(e10);
                String diagnosticInfo = e10.getDiagnosticInfo();
                if (a10 == 1100) {
                    e2.e("VideoCapture", "CodecException: code: " + a10 + " diagnostic: " + diagnosticInfo);
                    this.I = e.VIDEO_ENCODER_INIT_STATUS_INSUFFICIENT_RESOURCE;
                } else if (a10 == 1101) {
                    e2.e("VideoCapture", "CodecException: code: " + a10 + " diagnostic: " + diagnosticInfo);
                    this.I = e.VIDEO_ENCODER_INIT_STATUS_RESOURCE_RECLAIMED;
                }
            } else {
                this.I = e.VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED;
            }
            this.J = e10;
        } catch (IllegalArgumentException | IllegalStateException e11) {
            this.I = e.VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED;
            this.J = e11;
        }
    }

    /* renamed from: Z */
    public void T() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            t0.a.d().execute(new r3(this));
            return;
        }
        e2.e("VideoCapture", "stopRecording");
        this.f2801w.n();
        this.f2801w.h(this.G);
        J(this.f2801w.m());
        w();
        if (!this.C) {
            return;
        }
        if (this.H.get()) {
            this.f2793o.set(true);
        } else {
            this.f2792n.set(true);
        }
    }

    @Nullable
    public c3<?> h(boolean z10, @NonNull d3 d3Var) {
        u0 a10 = d3Var.a(d3.b.VIDEO_CAPTURE, 1);
        if (z10) {
            a10 = t0.b(a10, K.a());
        }
        if (a10 == null) {
            return null;
        }
        return o(a10).b();
    }

    @NonNull
    public c3.a<?, ?, ?> o(@NonNull u0 u0Var) {
        return c.c(u0Var);
    }

    public void y() {
        this.f2794p = new HandlerThread("CameraX-video encoding thread");
        this.f2796r = new HandlerThread("CameraX-audio encoding thread");
        this.f2794p.start();
        this.f2795q = new Handler(this.f2794p.getLooper());
        this.f2796r.start();
        this.f2797s = new Handler(this.f2796r.getLooper());
    }
}
