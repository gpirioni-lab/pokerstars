package a1;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.core.util.i;
import com.google.android.gms.gcm.Task;
import com.google.auto.value.AutoValue;
import io.agora.rtc.gl.EglBase;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi
public final class m {

    /* renamed from: n  reason: collision with root package name */
    private static final String f82n;

    /* renamed from: o  reason: collision with root package name */
    private static final String f83o;

    /* renamed from: p  reason: collision with root package name */
    private static final float[] f84p;

    /* renamed from: q  reason: collision with root package name */
    private static final FloatBuffer f85q;

    /* renamed from: r  reason: collision with root package name */
    private static final float[] f86r;

    /* renamed from: s  reason: collision with root package name */
    private static final FloatBuffer f87s;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f88a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final Map<Surface, a> f89b = new HashMap();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Thread f90c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private EGLDisplay f91d = EGL14.EGL_NO_DISPLAY;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private EGLContext f92e = EGL14.EGL_NO_CONTEXT;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private EGLConfig f93f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private EGLSurface f94g = EGL14.EGL_NO_SURFACE;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private a f95h;

    /* renamed from: i  reason: collision with root package name */
    private int f96i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f97j = -1;

    /* renamed from: k  reason: collision with root package name */
    private int f98k = -1;

    /* renamed from: l  reason: collision with root package name */
    private int f99l = -1;

    /* renamed from: m  reason: collision with root package name */
    private int f100m = -1;

    @AutoValue
    static abstract class a {
        a() {
        }

        @NonNull
        static a d(@NonNull EGLSurface eGLSurface, int i10, int i11) {
            return new a(eGLSurface, i10, i11);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract EGLSurface a();

        /* access modifiers changed from: package-private */
        public abstract int b();

        /* access modifiers changed from: package-private */
        public abstract int c();
    }

    static {
        Locale locale = Locale.US;
        f82n = String.format(locale, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 %s;\nvoid main() {\n    gl_Position = aPosition;\n    %s = (uTexMatrix * aTextureCoord).xy;\n}\n", new Object[]{"vTextureCoord", "vTextureCoord"});
        f83o = String.format(locale, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 %s;\nuniform samplerExternalOES %s;\nvoid main() {\n    gl_FragColor = texture2D(%s, %s);\n}\n", new Object[]{"vTextureCoord", "sTexture", "sTexture", "vTextureCoord"});
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        f84p = fArr;
        f85q = g(fArr);
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        f86r = fArr2;
        f87s = g(fArr2);
    }

    private static void a(@NonNull String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError != 12288) {
            throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(eglGetError));
        }
    }

    private static void b(@NonNull String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(glGetError));
        }
    }

    private void c() {
        i.j(this.f90c == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    private void d(boolean z10) {
        boolean z11;
        String str;
        if (z10 == this.f88a.get()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10) {
            str = "OpenGlRenderer is not initialized";
        } else {
            str = "OpenGlRenderer is already initialized";
        }
        i.j(z11, str);
    }

    private static void e(int i10, @NonNull String str) {
        if (i10 < 0) {
            throw new IllegalStateException("Unable to locate '" + str + "' in program");
        }
    }

    private void f() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.f91d = eglGetDisplay;
        if (!Objects.equals(eglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            int[] iArr = new int[2];
            if (EGL14.eglInitialize(this.f91d, iArr, 0, iArr, 1)) {
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (EGL14.eglChooseConfig(this.f91d, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    EGLContext eglCreateContext = EGL14.eglCreateContext(this.f91d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                    a("eglCreateContext");
                    this.f93f = eGLConfig;
                    this.f92e = eglCreateContext;
                    int[] iArr2 = new int[1];
                    EGL14.eglQueryContext(this.f91d, eglCreateContext, 12440, iArr2, 0);
                    Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
                    return;
                }
                throw new IllegalStateException("Unable to find a suitable EGLConfig");
            }
            this.f91d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        throw new IllegalStateException("Unable to get EGL14 display");
    }

    @NonNull
    public static FloatBuffer g(@NonNull float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    @NonNull
    private static EGLSurface h(@NonNull EGLDisplay eGLDisplay, @NonNull EGLConfig eGLConfig, int i10, int i11) {
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i10, 12374, i11, 12344}, 0);
        a("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface != null) {
            return eglCreatePbufferSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i(@androidx.annotation.NonNull a1.w r8) {
        /*
            r7 = this;
            java.lang.String r0 = "glAttachShader"
            r1 = 35633(0x8b31, float:4.9932E-41)
            r2 = -1
            java.lang.String r3 = f82n     // Catch:{ IllegalStateException -> 0x0063, IllegalArgumentException -> 0x0061 }
            int r1 = r(r1, r3)     // Catch:{ IllegalStateException -> 0x0063, IllegalArgumentException -> 0x0061 }
            int r8 = r7.p(r8)     // Catch:{ IllegalStateException -> 0x005e, IllegalArgumentException -> 0x005c }
            int r3 = android.opengl.GLES20.glCreateProgram()     // Catch:{ IllegalStateException -> 0x005a, IllegalArgumentException -> 0x0058 }
            java.lang.String r4 = "glCreateProgram"
            b(r4)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            android.opengl.GLES20.glAttachShader(r3, r1)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            b(r0)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            android.opengl.GLES20.glAttachShader(r3, r8)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            b(r0)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            android.opengl.GLES20.glLinkProgram(r3)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r0 = 1
            int[] r4 = new int[r0]     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r5 = 35714(0x8b82, float:5.0046E-41)
            r6 = 0
            android.opengl.GLES20.glGetProgramiv(r3, r5, r4, r6)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r4 = r4[r6]     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            if (r4 != r0) goto L_0x0039
            r7.f97j = r3     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            return
        L_0x0039:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r4.<init>()     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            java.lang.String r5 = "Could not link program: "
            r4.append(r5)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            java.lang.String r5 = android.opengl.GLES20.glGetProgramInfoLog(r3)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r4.append(r5)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            java.lang.String r4 = r4.toString()     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r0.<init>(r4)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            throw r0     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
        L_0x0054:
            r0 = move-exception
            goto L_0x0067
        L_0x0056:
            r0 = move-exception
            goto L_0x0067
        L_0x0058:
            r0 = move-exception
            goto L_0x0066
        L_0x005a:
            r0 = move-exception
            goto L_0x0066
        L_0x005c:
            r0 = move-exception
            goto L_0x005f
        L_0x005e:
            r0 = move-exception
        L_0x005f:
            r8 = -1
            goto L_0x0066
        L_0x0061:
            r0 = move-exception
            goto L_0x0064
        L_0x0063:
            r0 = move-exception
        L_0x0064:
            r8 = -1
            r1 = -1
        L_0x0066:
            r3 = -1
        L_0x0067:
            if (r1 == r2) goto L_0x006c
            android.opengl.GLES20.glDeleteShader(r1)
        L_0x006c:
            if (r8 == r2) goto L_0x0071
            android.opengl.GLES20.glDeleteShader(r8)
        L_0x0071:
            if (r3 == r2) goto L_0x0076
            android.opengl.GLES20.glDeleteProgram(r3)
        L_0x0076:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.m.i(a1.w):void");
    }

    private void j() {
        EGLDisplay eGLDisplay = this.f91d;
        EGLConfig eGLConfig = this.f93f;
        Objects.requireNonNull(eGLConfig);
        EGLConfig eGLConfig2 = eGLConfig;
        this.f94g = h(eGLDisplay, eGLConfig, 1, 1);
    }

    private void k() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(36197, i10);
        b("glBindTexture " + i10);
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        b("glTexParameter");
        this.f96i = i10;
    }

    @NonNull
    private static EGLSurface l(@NonNull EGLDisplay eGLDisplay, @NonNull EGLConfig eGLConfig, @NonNull Surface surface) {
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, new int[]{12344}, 0);
        a("eglCreateWindowSurface");
        if (eglCreateWindowSurface != null) {
            return eglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    @NonNull
    private Size m(@NonNull EGLSurface eGLSurface) {
        return new Size(t(this.f91d, eGLSurface, 12375), t(this.f91d, eGLSurface, 12374));
    }

    private int p(@NonNull w wVar) {
        if (wVar == w.f124a) {
            return r(35632, f83o);
        }
        try {
            String a10 = wVar.a("sTexture", "vTextureCoord");
            if (a10 != null && a10.contains("vTextureCoord") && a10.contains("sTexture")) {
                return r(35632, a10);
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th2) {
            if (th2 instanceof IllegalArgumentException) {
                throw th2;
            }
            throw new IllegalArgumentException("Unable to compile fragment shader", th2);
        }
    }

    private void q() {
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.f97j, "aPosition");
        this.f99l = glGetAttribLocation;
        e(glGetAttribLocation, "aPosition");
        int glGetAttribLocation2 = GLES20.glGetAttribLocation(this.f97j, "aTextureCoord");
        this.f100m = glGetAttribLocation2;
        e(glGetAttribLocation2, "aTextureCoord");
        int glGetUniformLocation = GLES20.glGetUniformLocation(this.f97j, "uTexMatrix");
        this.f98k = glGetUniformLocation;
        e(glGetUniformLocation, "uTexMatrix");
    }

    private static int r(int i10, @NonNull String str) {
        int glCreateShader = GLES20.glCreateShader(i10);
        b("glCreateShader type=" + i10);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        e2.l("OpenGlRenderer", "Could not compile shader: " + str);
        GLES20.glDeleteShader(glCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i10 + ":" + GLES20.glGetShaderInfoLog(glCreateShader));
    }

    private void s(@NonNull EGLSurface eGLSurface) {
        i.g(this.f91d);
        i.g(this.f92e);
        if (!EGL14.eglMakeCurrent(this.f91d, eGLSurface, eGLSurface, this.f92e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    private static int t(@NonNull EGLDisplay eGLDisplay, @NonNull EGLSurface eGLSurface, int i10) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i10, iArr, 0);
        return iArr[0];
    }

    private void v() {
        int i10 = this.f97j;
        if (i10 != -1) {
            GLES20.glDeleteProgram(i10);
            this.f97j = -1;
        }
        for (a a10 : this.f89b.values()) {
            EGL14.eglDestroySurface(this.f91d, a10.a());
        }
        this.f89b.clear();
        if (!Objects.equals(this.f94g, EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(this.f91d, this.f94g);
            this.f94g = EGL14.EGL_NO_SURFACE;
        }
        if (!Objects.equals(this.f91d, EGL14.EGL_NO_DISPLAY)) {
            if (!Objects.equals(this.f92e, EGL14.EGL_NO_CONTEXT)) {
                EGLDisplay eGLDisplay = this.f91d;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f92e);
                EGL14.eglDestroyContext(this.f91d, this.f92e);
                this.f92e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglTerminate(this.f91d);
            this.f91d = EGL14.EGL_NO_DISPLAY;
        }
        this.f93f = null;
        this.f97j = -1;
        this.f98k = -1;
        this.f99l = -1;
        this.f100m = -1;
        this.f96i = -1;
        this.f95h = null;
        this.f90c = null;
    }

    public int n() {
        d(true);
        c();
        return this.f96i;
    }

    public void o(@NonNull w wVar) {
        d(false);
        try {
            f();
            j();
            s(this.f94g);
            i(wVar);
            q();
            k();
            this.f90c = Thread.currentThread();
            this.f88a.set(true);
        } catch (IllegalArgumentException | IllegalStateException e10) {
            v();
            throw e10;
        }
    }

    public void u() {
        if (this.f88a.getAndSet(false)) {
            c();
            v();
        }
    }

    public void w(long j10, @NonNull float[] fArr) {
        d(true);
        c();
        if (this.f95h != null) {
            GLES20.glUseProgram(this.f97j);
            b("glUseProgram");
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, this.f96i);
            GLES20.glUniformMatrix4fv(this.f98k, 1, false, fArr, 0);
            b("glUniformMatrix4fv");
            GLES20.glEnableVertexAttribArray(this.f99l);
            b("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f99l, 2, 5126, false, 0, f85q);
            b("glVertexAttribPointer");
            GLES20.glEnableVertexAttribArray(this.f100m);
            b("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f100m, 2, 5126, false, 0, f87s);
            b("glVertexAttribPointer");
            GLES20.glDrawArrays(5, 0, 4);
            b("glDrawArrays");
            GLES20.glDisableVertexAttribArray(this.f99l);
            GLES20.glDisableVertexAttribArray(this.f100m);
            GLES20.glUseProgram(0);
            GLES20.glBindTexture(36197, 0);
            EGLExt.eglPresentationTimeANDROID(this.f91d, this.f95h.a(), j10);
            if (!EGL14.eglSwapBuffers(this.f91d, this.f95h.a())) {
                e2.l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
            }
        }
    }

    public void x(@NonNull Surface surface) {
        d(true);
        c();
        if (!this.f89b.containsKey(surface)) {
            EGLDisplay eGLDisplay = this.f91d;
            EGLConfig eGLConfig = this.f93f;
            Objects.requireNonNull(eGLConfig);
            EGLConfig eGLConfig2 = eGLConfig;
            EGLSurface l10 = l(eGLDisplay, eGLConfig, surface);
            Size m10 = m(l10);
            this.f89b.put(surface, a.d(l10, m10.getWidth(), m10.getHeight()));
        }
        a aVar = this.f89b.get(surface);
        Objects.requireNonNull(aVar);
        this.f95h = aVar;
        s(aVar.a());
        GLES20.glViewport(0, 0, this.f95h.c(), this.f95h.b());
        GLES20.glScissor(0, 0, this.f95h.c(), this.f95h.b());
    }
}
