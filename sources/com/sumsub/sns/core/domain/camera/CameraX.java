package com.sumsub.sns.core.domain.camera;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Size;
import androidx.camera.core.l;
import androidx.camera.core.n;
import androidx.camera.core.n1;
import androidx.camera.core.n2;
import androidx.camera.core.q3;
import androidx.camera.core.r0;
import androidx.camera.core.r1;
import androidx.camera.core.v;
import androidx.camera.core.v1;
import androidx.camera.lifecycle.e;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.LiveData;
import b1.g1;
import b1.m1;
import b1.o0;
import b1.p;
import b1.w;
import b1.x0;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kh.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 G2\u00020\u0001:\u0002\u0004HB%\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bE\u0010FJ\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J\u001a\u0010\u0004\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u0004\u001a\u00020\nH\u0002J\u0018\u0010\u0004\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u0004\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0014\u0010\r\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u0004\u0018\u00010B8BX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010C¨\u0006I"}, d2 = {"Lcom/sumsub/sns/core/domain/camera/CameraX;", "", "", "", "a", "Landroidx/camera/view/PreviewView;", "previewView", "Landroidx/lifecycle/v;", "lifecycleOwner", "", "Landroidx/camera/core/q3;", "Ljava/io/File;", "file", "b", "e", "", "enable", "d", "exposure", "Lcom/sumsub/sns/core/domain/camera/b;", "c", "Lcom/sumsub/sns/core/domain/camera/CameraX$Mode;", "Lcom/sumsub/sns/core/domain/camera/CameraX$Mode;", "mode", "Landroidx/camera/core/v;", "Landroidx/camera/core/v;", "cameraSelector", "Lcom/sumsub/sns/core/domain/camera/a;", "Lcom/sumsub/sns/core/domain/camera/a;", "listener", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "cameraExecutor", "Landroidx/camera/core/n1;", "Landroidx/camera/core/n1;", "imageCaptureUseCase", "Lb1/g1;", "Lb1/o0;", "f", "Lb1/g1;", "videoCaptureUseCase", "Landroidx/camera/core/r0;", "g", "Landroidx/camera/core/r0;", "imageAnalysisUseCase", "Landroidx/camera/core/n2;", "h", "Landroidx/camera/core/n2;", "preview", "Landroidx/camera/core/l;", "i", "Landroidx/camera/core/l;", "camera", "Landroidx/camera/view/PreviewView$h;", "j", "Landroidx/camera/view/PreviewView$h;", "previewStreamState", "Lb1/x0;", "k", "Lb1/x0;", "videoRecording", "l", "Ljava/io/File;", "outputVideoFile", "m", "Landroidx/camera/view/PreviewView;", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "<init>", "(Lcom/sumsub/sns/core/domain/camera/CameraX$Mode;Landroidx/camera/core/v;Lcom/sumsub/sns/core/domain/camera/a;)V", "n", "Mode", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class CameraX {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private static final a f34499n = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Mode f34500a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final v f34501b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final a f34502c;

    /* renamed from: d  reason: collision with root package name */
    private ExecutorService f34503d;

    /* renamed from: e  reason: collision with root package name */
    private n1 f34504e;

    /* renamed from: f  reason: collision with root package name */
    private g1<o0> f34505f;

    /* renamed from: g  reason: collision with root package name */
    private r0 f34506g;

    /* renamed from: h  reason: collision with root package name */
    private n2 f34507h;

    /* renamed from: i  reason: collision with root package name */
    private l f34508i;

    /* renamed from: j  reason: collision with root package name */
    private PreviewView.h f34509j;

    /* renamed from: k  reason: collision with root package name */
    private x0 f34510k;

    /* renamed from: l  reason: collision with root package name */
    private File f34511l;

    /* renamed from: m  reason: collision with root package name */
    private PreviewView f34512m;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/domain/camera/CameraX$Mode;", "", "(Ljava/lang/String;I)V", "VIDEO", "PHOTO", "ANALYZER", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Mode {
        VIDEO,
        PHOTO,
        ANALYZER
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/core/domain/camera/CameraX$a;", "", "", "MAX_PHOTO_HEIGHT", "I", "MAX_PHOTO_WIDTH", "OPTIMAL_IMAGE_HEIGHT", "OPTIMAL_IMAGE_WIDTH", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f34513a;

        static {
            int[] iArr = new int[Mode.values().length];
            iArr[Mode.PHOTO.ordinal()] = 1;
            iArr[Mode.VIDEO.ordinal()] = 2;
            iArr[Mode.ANALYZER.ordinal()] = 3;
            f34513a = iArr;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/sumsub/sns/core/domain/camera/CameraX$c", "Landroidx/camera/core/n1$n;", "Landroidx/camera/core/r1;", "exc", "", "onError", "Landroidx/camera/core/n1$p;", "output", "onImageSaved", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements n1.n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CameraX f34514a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f34515b;

        c(CameraX cameraX, File file) {
            this.f34514a = cameraX;
            this.f34515b = file;
        }

        public void onError(@NotNull r1 r1Var) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = com.sumsub.log.c.a(this.f34514a);
            aVar.e(a10, "Photo capture failed: " + r1Var.getMessage(), r1Var);
        }

        public void onImageSaved(@NotNull n1.p pVar) {
            a a10 = this.f34514a.f34502c;
            if (a10 != null) {
                a10.b(this.f34515b);
            }
        }
    }

    public CameraX(@NotNull Mode mode, @NotNull v vVar, a aVar) {
        this.f34500a = mode;
        this.f34501b = vVar;
        this.f34502c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void a(m1 m1Var) {
    }

    private final Context b() {
        PreviewView previewView = this.f34512m;
        if (previewView != null) {
            return previewView.getContext();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0027, code lost:
        r0 = (r0 = r0.a()).g();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.sumsub.sns.core.domain.camera.b c() {
        /*
            r10 = this;
            androidx.camera.core.l r0 = r10.f34508i
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0019
            androidx.camera.core.t r0 = r0.a()
            if (r0 == 0) goto L_0x0019
            androidx.camera.core.k0 r0 = r0.g()
            if (r0 == 0) goto L_0x0019
            boolean r0 = r0.c()
            if (r0 != r1) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r1 = 0
        L_0x001a:
            if (r1 == 0) goto L_0x007c
            androidx.camera.core.l r0 = r10.f34508i
            r1 = 0
            if (r0 == 0) goto L_0x0032
            androidx.camera.core.t r0 = r0.a()
            if (r0 == 0) goto L_0x0032
            androidx.camera.core.k0 r0 = r0.g()
            if (r0 == 0) goto L_0x0032
            android.util.Range r0 = r0.d()
            goto L_0x0033
        L_0x0032:
            r0 = r1
        L_0x0033:
            if (r0 == 0) goto L_0x003c
            java.lang.Comparable r3 = r0.getLower()
            java.lang.Integer r3 = (java.lang.Integer) r3
            goto L_0x003d
        L_0x003c:
            r3 = r1
        L_0x003d:
            if (r3 != 0) goto L_0x0041
            r3 = 0
            goto L_0x0045
        L_0x0041:
            int r3 = r3.intValue()
        L_0x0045:
            if (r0 == 0) goto L_0x004e
            java.lang.Comparable r0 = r0.getUpper()
            r1 = r0
            java.lang.Integer r1 = (java.lang.Integer) r1
        L_0x004e:
            if (r1 != 0) goto L_0x0052
            r0 = 0
            goto L_0x0056
        L_0x0052:
            int r0 = r1.intValue()
        L_0x0056:
            androidx.camera.core.l r1 = r10.f34508i
            if (r1 == 0) goto L_0x006a
            androidx.camera.core.t r1 = r1.a()
            if (r1 == 0) goto L_0x006a
            androidx.camera.core.k0 r1 = r1.g()
            if (r1 == 0) goto L_0x006a
            int r2 = r1.a()
        L_0x006a:
            com.sumsub.sns.core.domain.camera.b r1 = new com.sumsub.sns.core.domain.camera.b
            float r2 = r10.a((int) r2)
            float r3 = r10.a((int) r3)
            float r0 = r10.a((int) r0)
            r1.<init>(r2, r3, r0)
            return r1
        L_0x007c:
            com.sumsub.sns.core.domain.camera.b r0 = new com.sumsub.sns.core.domain.camera.b
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 7
            r9 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.camera.CameraX.c():com.sumsub.sns.core.domain.camera.b");
    }

    public final void d() {
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "On destroy", (Throwable) null, 4, (Object) null);
        this.f34509j = null;
        r0 r0Var = this.f34506g;
        if (r0Var != null) {
            r0Var.O();
        }
        ExecutorService executorService = this.f34503d;
        if (executorService != null) {
            executorService.shutdown();
        }
        e();
        n2 n2Var = this.f34507h;
        if (n2Var != null) {
            n2Var.X((n2.d) null);
        }
        this.f34507h = null;
        this.f34512m = null;
        this.f34508i = null;
    }

    public final void e() {
        a aVar;
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Stop video recording", (Throwable) null, 4, (Object) null);
        x0 x0Var = this.f34510k;
        if (x0Var != null) {
            x0Var.m();
        }
        this.f34510k = null;
        File file = this.f34511l;
        if (!(file == null || (aVar = this.f34502c) == null)) {
            aVar.a(file);
        }
        this.f34511l = null;
    }

    public final void a(@NotNull androidx.lifecycle.v vVar, PreviewView previewView) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.c(aVar, com.sumsub.log.c.a(this), TtmlNode.START, (Throwable) null, 4, (Object) null);
        if (previewView != null) {
            if (previewView == this.f34512m) {
                wg.a.c(aVar, com.sumsub.log.c.a(this), "start: skipping", (Throwable) null, 4, (Object) null);
                return;
            }
            this.f34512m = previewView;
            this.f34503d = Executors.newSingleThreadExecutor();
            a(previewView, vVar);
            ListenableFuture<e> f10 = e.f(previewView.getContext());
            f10.addListener(new kh.a(f10, this, vVar), androidx.core.content.a.getMainExecutor(b()));
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void b(File file) {
        Context b10;
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Take video snapshot", (Throwable) null, 4, (Object) null);
        g1<o0> g1Var = this.f34505f;
        if (g1Var != null && (b10 = b()) != null) {
            if (file == null) {
                File cacheDir = b10.getCacheDir();
                file = new File(cacheDir, UUID.randomUUID().toString() + ".mp4");
            }
            this.f34510k = g1Var.l0().g0(b10, new p.a(file).a()).h().g(androidx.core.content.a.getMainExecutor(b10), new d());
            this.f34511l = file;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CameraX(Mode mode, v vVar, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mode, (i10 & 2) != 0 ? v.f2785c : vVar, (i10 & 4) != 0 ? null : aVar);
    }

    /* access modifiers changed from: private */
    public static final void a(ListenableFuture listenableFuture, CameraX cameraX, androidx.lifecycle.v vVar) {
        try {
            e eVar = (e) listenableFuture.get();
            eVar.m();
            cameraX.f34508i = eVar.d(vVar, cameraX.f34501b, cameraX.a());
        } catch (Exception e10) {
            a aVar = cameraX.f34502c;
            if (aVar != null) {
                aVar.a(e10);
            }
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(cameraX), "Init camera failed", e10);
        }
    }

    public static /* synthetic */ void a(CameraX cameraX, File file, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = null;
        }
        cameraX.a(file);
    }

    public final void a(File file) {
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Take picture", (Throwable) null, 4, (Object) null);
        n1 n1Var = this.f34504e;
        if (n1Var != null) {
            if (file == null) {
                Context b10 = b();
                File cacheDir = b10 != null ? b10.getCacheDir() : null;
                file = new File(cacheDir, UUID.randomUUID().toString() + ".jpg");
            }
            n1Var.z0(new n1.o.a(file).a(), androidx.core.content.a.getMainExecutor(b()), new c(this, file));
        }
    }

    public final void a(boolean z10) {
        n b10;
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Enable flash", (Throwable) null, 4, (Object) null);
        l lVar = this.f34508i;
        if (!(lVar == null || (b10 = lVar.b()) == null)) {
            b10.e(z10);
        }
        n1 n1Var = this.f34504e;
        if (n1Var != null) {
            n1Var.H0(z10 ? 1 : 2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0046, code lost:
        r1 = (r1 = (r1 = r1.a()).g()).b();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(float r8) {
        /*
            r7 = this;
            com.sumsub.log.a r6 = com.sumsub.log.a.f32454a
            java.lang.String r1 = com.sumsub.log.c.a(r7)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Set exposure "
            r0.append(r2)
            r0.append(r8)
            java.lang.String r2 = r0.toString()
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r6
            wg.a.c(r0, r1, r2, r3, r4, r5)
            androidx.camera.core.l r0 = r7.f34508i
            if (r0 == 0) goto L_0x00b6
            androidx.camera.core.t r0 = r0.a()
            if (r0 == 0) goto L_0x00b6
            androidx.camera.core.k0 r0 = r0.g()
            if (r0 == 0) goto L_0x00b6
            android.util.Range r0 = r0.d()
            if (r0 != 0) goto L_0x0036
            goto L_0x00b6
        L_0x0036:
            androidx.camera.core.l r1 = r7.f34508i
            if (r1 == 0) goto L_0x0051
            androidx.camera.core.t r1 = r1.a()
            if (r1 == 0) goto L_0x0051
            androidx.camera.core.k0 r1 = r1.g()
            if (r1 == 0) goto L_0x0051
            android.util.Rational r1 = r1.b()
            if (r1 == 0) goto L_0x0051
            float r1 = r1.floatValue()
            goto L_0x0053
        L_0x0051:
            r1 = 1065353216(0x3f800000, float:1.0)
        L_0x0053:
            java.lang.Comparable r2 = r0.getLower()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r3 = 0
            if (r2 != 0) goto L_0x005e
            r2 = 0
            goto L_0x0062
        L_0x005e:
            int r2 = r2.intValue()
        L_0x0062:
            java.lang.Comparable r4 = r0.getUpper()
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 != 0) goto L_0x006b
            goto L_0x006f
        L_0x006b:
            int r3 = r4.intValue()
        L_0x006f:
            float r1 = r8 / r1
            int r1 = (int) r1
            int r1 = java.lang.Math.min(r1, r3)
            int r1 = java.lang.Math.max(r1, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            boolean r2 = r0.contains(r2)
            if (r2 == 0) goto L_0x0092
            androidx.camera.core.l r8 = r7.f34508i
            if (r8 == 0) goto L_0x00b6
            androidx.camera.core.n r8 = r8.b()
            if (r8 == 0) goto L_0x00b6
            r8.h(r1)
            goto L_0x00b6
        L_0x0092:
            java.lang.String r1 = com.sumsub.log.c.a(r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Set exposure failed, "
            r2.append(r3)
            r2.append(r8)
            java.lang.String r8 = " is out of range "
            r2.append(r8)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r6
            wg.a.b(r0, r1, r2, r3, r4, r5)
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.camera.CameraX.a(float):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
        r0 = (r0 = (r0 = r0.a()).g()).b();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final float a(int r2) {
        /*
            r1 = this;
            androidx.camera.core.l r0 = r1.f34508i
            if (r0 == 0) goto L_0x001b
            androidx.camera.core.t r0 = r0.a()
            if (r0 == 0) goto L_0x001b
            androidx.camera.core.k0 r0 = r0.g()
            if (r0 == 0) goto L_0x001b
            android.util.Rational r0 = r0.b()
            if (r0 == 0) goto L_0x001b
            float r0 = r0.floatValue()
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            float r2 = (float) r2
            float r0 = r0 * r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.domain.camera.CameraX.a(int):float");
    }

    private final void a(PreviewView previewView, androidx.lifecycle.v vVar) {
        LiveData<PreviewView.h> previewStreamState;
        if (previewView != null && (previewStreamState = previewView.getPreviewStreamState()) != null) {
            previewStreamState.observe(vVar, new kh.b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(CameraX cameraX, PreviewView.h hVar) {
        a aVar;
        if (cameraX.f34509j != hVar) {
            if (hVar == PreviewView.h.IDLE && (aVar = cameraX.f34502c) != null) {
                aVar.a();
            }
            cameraX.f34509j = hVar;
        }
    }

    private final q3 a() {
        q3.a aVar = new q3.a();
        int i10 = b.f34513a[this.f34500a.ordinal()];
        if (i10 == 1) {
            this.f34504e = new n1.h().j(new Size(1080, 1920)).c();
        } else if (i10 == 2) {
            this.f34505f = g1.z0(new o0.h().d(w.d(b1.v.f7958b, b1.n.a(b1.v.f7957a))).b());
        } else if (i10 == 3) {
            r0 c10 = new r0.c().f(0).n(0).h(2).m(new Size(720, 1280)).c();
            this.f34506g = c10;
            ExecutorService executorService = this.f34503d;
            if (!(executorService == null || c10 == null)) {
                c10.a0(executorService, new kh.c(this));
            }
        }
        n1 n1Var = this.f34504e;
        if (n1Var != null) {
            aVar.a(n1Var);
        }
        g1<o0> g1Var = this.f34505f;
        if (g1Var != null) {
            aVar.a(g1Var);
        }
        r0 r0Var = this.f34506g;
        if (r0Var != null) {
            aVar.a(r0Var);
        }
        n2 c11 = new n2.b().c();
        PreviewView previewView = this.f34512m;
        c11.X(previewView != null ? previewView.getSurfaceProvider() : null);
        aVar.a(c11);
        this.f34507h = c11;
        return aVar.b();
    }

    /* access modifiers changed from: private */
    public static final void a(CameraX cameraX, v1 v1Var) {
        a aVar = cameraX.f34502c;
        if (aVar != null) {
            aVar.a(v1Var, cameraX.c());
        }
    }
}
