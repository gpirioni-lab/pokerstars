package b4;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.VisibleForTesting;
import b4.b;
import d4.l;
import d4.m;
import d4.o;
import d4.s;
import d4.t;
import f4.h;
import java.util.ArrayList;
import java.util.List;
import k4.k;
import k4.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.r;
import z3.e;
import z3.g;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 F2\u00020\u0001:\u0001\u0019BQ\u0012\u0006\u0010#\u001a\u00020!\u0012\u0006\u0010'\u001a\u00020$\u0012\u0006\u0010+\u001a\u00020(\u0012\u0006\u0010/\u001a\u00020,\u0012\u0006\u00103\u001a\u000200\u0012\u0006\u00107\u001a\u000204\u0012\u0006\u0010;\u001a\u000208\u0012\u0006\u0010?\u001a\u00020<\u0012\b\u0010C\u001a\u0004\u0018\u00010@¢\u0006\u0004\bD\u0010EJ*\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J*\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\nH\u0002J\u001b\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\u001f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u0004\u0018\u00010@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010B\u0002\u0004\n\u0002\b\u0019¨\u0006G"}, d2 = {"Lb4/a;", "Lb4/b;", "Ld4/l;", "cacheKey", "Ld4/o$a;", "cacheValue", "Lf4/h;", "request", "Lg4/g;", "size", "", "o", "", "data", "", "m", "Landroid/graphics/drawable/Drawable;", "drawable", "p", "key", "isSampled", "q", "Lb4/b$a;", "chain", "Lf4/i;", "a", "(Lb4/b$a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "La4/g;", "fetcher", "l", "(Lf4/h;Ljava/lang/Object;La4/g;Lg4/g;)Ld4/l;", "n", "(Ld4/l;Ld4/o$a;Lf4/h;Lg4/g;)Z", "Lv3/b;", "Lv3/b;", "registry", "Lx3/a;", "b", "Lx3/a;", "bitmapPool", "Lx3/c;", "c", "Lx3/c;", "referenceCounter", "Ld4/t;", "d", "Ld4/t;", "strongMemoryCache", "Ld4/m;", "e", "Ld4/m;", "memoryCacheService", "Ld4/s;", "f", "Ld4/s;", "requestService", "Lk4/l;", "g", "Lk4/l;", "systemCallbacks", "Lz3/g;", "h", "Lz3/g;", "drawableDecoder", "Lk4/k;", "i", "Lk4/k;", "logger", "<init>", "(Lv3/b;Lx3/a;Lx3/c;Ld4/t;Ld4/m;Ld4/s;Lk4/l;Lz3/g;Lk4/k;)V", "j", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class a implements b {

    /* renamed from: j  reason: collision with root package name */
    public static final C0120a f7989j = new C0120a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final v3.b f7990a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final x3.a f7991b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final x3.c f7992c;

    /* renamed from: d  reason: collision with root package name */
    private final t f7993d;

    /* renamed from: e  reason: collision with root package name */
    private final m f7994e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final s f7995f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final l f7996g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final g f7997h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final k f7998i;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lb4/a$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: b4.a$a  reason: collision with other inner class name */
    public static final class C0120a {
        private C0120a() {
        }

        public /* synthetic */ C0120a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H@"}, d2 = {"Lb4/b$a;", "chain", "Lkotlin/coroutines/d;", "Lf4/i;", "continuation", "", "intercept"}, k = 3, mv = {1, 4, 0})
    @f(c = "coil.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {110}, m = "intercept")
    static final class b extends d {
        Object A;
        Object B;
        Object C;
        Object D;
        Object E;

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f7999q;

        /* renamed from: r  reason: collision with root package name */
        int f8000r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ a f8001s;

        /* renamed from: t  reason: collision with root package name */
        Object f8002t;

        /* renamed from: u  reason: collision with root package name */
        Object f8003u;

        /* renamed from: v  reason: collision with root package name */
        Object f8004v;

        /* renamed from: w  reason: collision with root package name */
        Object f8005w;

        /* renamed from: x  reason: collision with root package name */
        Object f8006x;

        /* renamed from: y  reason: collision with root package name */
        Object f8007y;

        /* renamed from: z  reason: collision with root package name */
        Object f8008z;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a aVar, kotlin.coroutines.d dVar) {
            super(dVar);
            this.f8001s = aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f7999q = obj;
            this.f8000r |= Integer.MIN_VALUE;
            return this.f8001s.a((b.a) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lln/m0;", "Lf4/m;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    @f(c = "coil.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {405, 428, 480}, m = "invokeSuspend")
    static final class c extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super f4.m>, Object> {
        Object A;
        Object B;
        Object C;
        Object D;
        Object E;
        Object F;
        Object G;
        Object H;
        Object I;
        int K;
        int L;
        int O;
        int P;
        final /* synthetic */ a Q;
        final /* synthetic */ kotlin.jvm.internal.m0 R;
        final /* synthetic */ kotlin.jvm.internal.m0 S;
        final /* synthetic */ kotlin.jvm.internal.m0 T;
        final /* synthetic */ kotlin.jvm.internal.m0 X;
        final /* synthetic */ b.a Y;
        final /* synthetic */ kotlin.jvm.internal.m0 Z;

        /* renamed from: a0  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.m0 f8009a0;

        /* renamed from: f0  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.m0 f8010f0;

        /* renamed from: q  reason: collision with root package name */
        private m0 f8011q;

        /* renamed from: r  reason: collision with root package name */
        Object f8012r;

        /* renamed from: s  reason: collision with root package name */
        Object f8013s;

        /* renamed from: t  reason: collision with root package name */
        Object f8014t;

        /* renamed from: u  reason: collision with root package name */
        Object f8015u;

        /* renamed from: v  reason: collision with root package name */
        Object f8016v;

        /* renamed from: w  reason: collision with root package name */
        Object f8017w;

        /* renamed from: x  reason: collision with root package name */
        Object f8018x;

        /* renamed from: y  reason: collision with root package name */
        Object f8019y;

        /* renamed from: z  reason: collision with root package name */
        Object f8020z;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a aVar, kotlin.jvm.internal.m0 m0Var, kotlin.jvm.internal.m0 m0Var2, kotlin.jvm.internal.m0 m0Var3, kotlin.jvm.internal.m0 m0Var4, b.a aVar2, kotlin.jvm.internal.m0 m0Var5, kotlin.jvm.internal.m0 m0Var6, kotlin.jvm.internal.m0 m0Var7, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.Q = aVar;
            this.R = m0Var;
            this.S = m0Var2;
            this.T = m0Var3;
            this.X = m0Var4;
            this.Y = aVar2;
            this.Z = m0Var5;
            this.f8009a0 = m0Var6;
            this.f8010f0 = m0Var7;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            c cVar = new c(this.Q, this.R, this.S, this.T, this.X, this.Y, this.Z, this.f8009a0, this.f8010f0, dVar);
            cVar.f8011q = (m0) obj;
            return cVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((c) create(obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:101:0x04a2  */
        /* JADX WARNING: Removed duplicated region for block: B:102:0x04a4  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x0235 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x0236  */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0294  */
        /* JADX WARNING: Removed duplicated region for block: B:56:0x0298  */
        /* JADX WARNING: Removed duplicated region for block: B:81:0x0390  */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x044c  */
        /* JADX WARNING: Removed duplicated region for block: B:97:0x0495  */
        /* JADX WARNING: Removed duplicated region for block: B:98:0x0497  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r29) {
            /*
                r28 = this;
                r7 = r28
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.P
                r8 = 3
                r9 = 2
                r12 = 1
                if (r1 == 0) goto L_0x0103
                if (r1 == r12) goto L_0x00cc
                if (r1 == r9) goto L_0x0091
                if (r1 != r8) goto L_0x0089
                java.lang.Object r1 = r7.I
                android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                java.lang.Object r1 = r7.H
                i4.a r1 = (i4.a) r1
                java.lang.Object r1 = r7.G
                android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                int r2 = r7.O
                int r3 = r7.L
                java.lang.Object r4 = r7.F
                android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
                java.lang.Object r4 = r7.E
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r5 = r7.D
                a4.e r5 = (a4.e) r5
                java.lang.Object r6 = r7.C
                b4.a r6 = (b4.a) r6
                java.lang.Object r9 = r7.B
                java.util.List r9 = (java.util.List) r9
                java.lang.Object r13 = r7.A
                a4.f r13 = (a4.f) r13
                java.lang.Object r14 = r7.f8020z
                z3.j r14 = (z3.j) r14
                java.lang.Object r15 = r7.f8019y
                b4.a$c r15 = (b4.a.c) r15
                java.lang.Object r10 = r7.f8018x
                v3.c r10 = (v3.c) r10
                java.lang.Object r8 = r7.f8017w
                g4.g r8 = (g4.g) r8
                int r11 = r7.K
                java.lang.Object r12 = r7.f8016v
                f4.h r12 = (f4.h) r12
                r18 = r1
                java.lang.Object r1 = r7.f8015u
                a4.g r1 = (a4.g) r1
                r19 = r1
                java.lang.Object r1 = r7.f8014t
                r20 = r1
                java.lang.Object r1 = r7.f8013s
                b4.a r1 = (b4.a) r1
                r21 = r1
                java.lang.Object r1 = r7.f8012r
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r29)
                r16 = r5
                r22 = r9
                r5 = r15
                r15 = r19
                r9 = r8
                r19 = r18
                r18 = r0
                r8 = r7
                r0 = r12
                r7 = r6
                r12 = r10
                r6 = 3
                r10 = r4
                r4 = r2
                r2 = r29
                r27 = r13
                r13 = r1
                r1 = r14
                r14 = r21
                r21 = r27
                goto L_0x03ff
            L_0x0089:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0091:
                java.lang.Object r1 = r7.B
                z3.f r1 = (z3.f) r1
                java.lang.Object r2 = r7.A
                a4.f r2 = (a4.f) r2
                java.lang.Object r3 = r7.f8020z
                z3.j r3 = (z3.j) r3
                java.lang.Object r4 = r7.f8019y
                b4.a$c r4 = (b4.a.c) r4
                java.lang.Object r5 = r7.f8018x
                v3.c r5 = (v3.c) r5
                java.lang.Object r6 = r7.f8017w
                g4.g r6 = (g4.g) r6
                int r8 = r7.K
                java.lang.Object r9 = r7.f8016v
                f4.h r9 = (f4.h) r9
                java.lang.Object r10 = r7.f8015u
                a4.g r10 = (a4.g) r10
                java.lang.Object r11 = r7.f8014t
                java.lang.Object r12 = r7.f8013s
                b4.a r12 = (b4.a) r12
                java.lang.Object r13 = r7.f8012r
                ln.m0 r13 = (ln.m0) r13
                sk.u.b(r29)     // Catch:{ all -> 0x00c9 }
                r21 = r10
                r19 = r11
                r10 = r29
                r11 = r0
                goto L_0x023c
            L_0x00c9:
                r0 = move-exception
                goto L_0x0263
            L_0x00cc:
                java.lang.Object r1 = r7.f8020z
                z3.j r1 = (z3.j) r1
                java.lang.Object r2 = r7.f8019y
                b4.a$c r2 = (b4.a.c) r2
                java.lang.Object r3 = r7.f8018x
                v3.c r3 = (v3.c) r3
                java.lang.Object r4 = r7.f8017w
                g4.g r4 = (g4.g) r4
                int r5 = r7.K
                java.lang.Object r6 = r7.f8016v
                f4.h r6 = (f4.h) r6
                java.lang.Object r8 = r7.f8015u
                a4.g r8 = (a4.g) r8
                java.lang.Object r10 = r7.f8014t
                java.lang.Object r11 = r7.f8013s
                b4.a r11 = (b4.a) r11
                java.lang.Object r12 = r7.f8012r
                ln.m0 r12 = (ln.m0) r12
                sk.u.b(r29)
                r15 = r8
                r14 = r10
                r13 = r11
                r8 = r5
                r5 = r3
                r3 = r1
                r1 = r29
                r27 = r4
                r4 = r2
                r2 = r6
                r6 = r27
                goto L_0x01a6
            L_0x0103:
                sk.u.b(r29)
                ln.m0 r8 = r7.f8011q
                b4.a r1 = r7.Q
                kotlin.jvm.internal.m0 r2 = r7.R
                T r2 = r2.f39149a
                f4.h r2 = (f4.h) r2
                java.lang.Object r2 = r2.l()
                r1.m(r2)
                kotlin.jvm.internal.m0 r1 = r7.S
                T r1 = r1.f39149a
                d4.o$a r1 = (d4.o.a) r1
                if (r1 == 0) goto L_0x0132
                b4.a r1 = r7.Q
                x3.c r1 = r1.f7992c
                kotlin.jvm.internal.m0 r2 = r7.S
                T r2 = r2.f39149a
                d4.o$a r2 = (d4.o.a) r2
                android.graphics.Bitmap r2 = r2.b()
                r1.b(r2)
            L_0x0132:
                b4.a r10 = r7.Q
                kotlin.jvm.internal.m0 r1 = r7.T
                T r11 = r1.f39149a
                kotlin.jvm.internal.m0 r1 = r7.X
                T r1 = r1.f39149a
                r12 = r1
                a4.g r12 = (a4.g) r12
                kotlin.jvm.internal.m0 r1 = r7.R
                T r1 = r1.f39149a
                r13 = r1
                f4.h r13 = (f4.h) r13
                b4.b$a r1 = r7.Y
                b4.c r1 = (b4.c) r1
                int r14 = r1.f()
                kotlin.jvm.internal.m0 r1 = r7.Z
                T r1 = r1.f39149a
                r15 = r1
                g4.g r15 = (g4.g) r15
                kotlin.jvm.internal.m0 r1 = r7.f8009a0
                T r1 = r1.f39149a
                r6 = r1
                v3.c r6 = (v3.c) r6
                d4.s r1 = r10.f7995f
                k4.l r2 = r10.f7996g
                boolean r2 = r2.b()
                z3.j r5 = r1.e(r13, r15, r2)
                r6.g(r13, r12, r5)
                x3.a r2 = r10.f7991b
                r7.f8012r = r8
                r7.f8013s = r10
                r7.f8014t = r11
                r7.f8015u = r12
                r7.f8016v = r13
                r7.K = r14
                r7.f8017w = r15
                r7.f8018x = r6
                r7.f8019y = r7
                r7.f8020z = r5
                r1 = 1
                r7.P = r1
                r1 = r12
                r3 = r11
                r4 = r15
                r18 = r5
                r19 = r6
                r6 = r28
                java.lang.Object r1 = r1.c(r2, r3, r4, r5, r6)
                if (r1 != r0) goto L_0x019a
                return r0
            L_0x019a:
                r4 = r7
                r2 = r13
                r6 = r15
                r3 = r18
                r5 = r19
                r13 = r10
                r15 = r12
                r12 = r8
                r8 = r14
                r14 = r11
            L_0x01a6:
                a4.f r1 = (a4.f) r1
                r5.e(r2, r15, r3, r1)
                boolean r10 = r1 instanceof a4.m
                if (r10 == 0) goto L_0x026d
                kotlin.coroutines.CoroutineContext r10 = r28.getContext()     // Catch:{ all -> 0x0261 }
                ln.c2.i(r10)     // Catch:{ all -> 0x0261 }
                if (r8 != 0) goto L_0x01ca
                h4.b r10 = r2.G()     // Catch:{ all -> 0x0261 }
                if (r10 != 0) goto L_0x01ca
                f4.b r10 = r2.y()     // Catch:{ all -> 0x0261 }
                boolean r10 = r10.getWriteEnabled()     // Catch:{ all -> 0x0261 }
                if (r10 != 0) goto L_0x01ca
                r10 = 1
                goto L_0x01cb
            L_0x01ca:
                r10 = 0
            L_0x01cb:
                if (r10 == 0) goto L_0x01d0
                z3.h r10 = z3.h.f16380c     // Catch:{ all -> 0x0261 }
                goto L_0x01d6
            L_0x01d0:
                z3.f r10 = r2.m()     // Catch:{ all -> 0x0261 }
                if (r10 == 0) goto L_0x01da
            L_0x01d6:
                r20 = r0
                r0 = r10
                goto L_0x01f8
            L_0x01da:
                v3.b r10 = r13.f7990a     // Catch:{ all -> 0x0261 }
                java.lang.Object r11 = r2.l()     // Catch:{ all -> 0x0261 }
                r18 = r1
                a4.m r18 = (a4.m) r18     // Catch:{ all -> 0x0261 }
                okio.g r9 = r18.c()     // Catch:{ all -> 0x0261 }
                r18 = r1
                a4.m r18 = (a4.m) r18     // Catch:{ all -> 0x0261 }
                r20 = r0
                java.lang.String r0 = r18.b()     // Catch:{ all -> 0x0261 }
                z3.f r0 = k4.b.b(r10, r11, r9, r0)     // Catch:{ all -> 0x0261 }
            L_0x01f8:
                r5.k(r2, r0, r3)     // Catch:{ all -> 0x0261 }
                x3.a r11 = r13.f7991b     // Catch:{ all -> 0x0261 }
                r9 = r1
                a4.m r9 = (a4.m) r9     // Catch:{ all -> 0x0261 }
                okio.g r9 = r9.c()     // Catch:{ all -> 0x0261 }
                r7.f8012r = r12     // Catch:{ all -> 0x0261 }
                r7.f8013s = r13     // Catch:{ all -> 0x0261 }
                r7.f8014t = r14     // Catch:{ all -> 0x0261 }
                r7.f8015u = r15     // Catch:{ all -> 0x0261 }
                r7.f8016v = r2     // Catch:{ all -> 0x0261 }
                r7.K = r8     // Catch:{ all -> 0x0261 }
                r7.f8017w = r6     // Catch:{ all -> 0x0261 }
                r7.f8018x = r5     // Catch:{ all -> 0x0261 }
                r7.f8019y = r4     // Catch:{ all -> 0x0261 }
                r7.f8020z = r3     // Catch:{ all -> 0x0261 }
                r7.A = r1     // Catch:{ all -> 0x0261 }
                r7.B = r0     // Catch:{ all -> 0x0261 }
                r10 = 2
                r7.P = r10     // Catch:{ all -> 0x0261 }
                r10 = r0
                r18 = r12
                r12 = r9
                r9 = r13
                r13 = r6
                r19 = r14
                r14 = r3
                r21 = r15
                r15 = r4
                java.lang.Object r10 = r10.a(r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0261 }
                r11 = r20
                if (r10 != r11) goto L_0x0236
                return r11
            L_0x0236:
                r12 = r9
                r13 = r18
                r9 = r2
                r2 = r1
                r1 = r0
            L_0x023c:
                z3.c r10 = (z3.c) r10     // Catch:{ all -> 0x00c9 }
                r5.i(r9, r1, r3, r10)     // Catch:{ all -> 0x00c9 }
                a4.e r0 = new a4.e
                android.graphics.drawable.Drawable r1 = r10.a()
                boolean r10 = r10.b()
                r14 = r2
                a4.m r14 = (a4.m) r14
                z3.b r14 = r14.a()
                r0.<init>(r1, r10, r14)
                r1 = r2
                r2 = r9
                r14 = r19
                r15 = r21
                r27 = r13
                r13 = r12
                r12 = r27
                goto L_0x0283
            L_0x0261:
                r0 = move-exception
                r2 = r1
            L_0x0263:
                a4.m r2 = (a4.m) r2
                okio.g r1 = r2.c()
                k4.e.a(r1)
                throw r0
            L_0x026d:
                r11 = r0
                r18 = r12
                r9 = r13
                r19 = r14
                r21 = r15
                boolean r0 = r1 instanceof a4.e
                if (r0 == 0) goto L_0x04b0
                r0 = r1
                a4.e r0 = (a4.e) r0
                r13 = r9
                r12 = r18
                r14 = r19
                r15 = r21
            L_0x0283:
                kotlin.coroutines.CoroutineContext r9 = r28.getContext()
                ln.c2.i(r9)
                java.util.List r9 = r2.H()
                boolean r10 = r9.isEmpty()
                if (r10 == 0) goto L_0x0298
                r17 = 1
                goto L_0x0444
            L_0x0298:
                android.graphics.drawable.Drawable r10 = r0.f()
                boolean r10 = r10 instanceof android.graphics.drawable.BitmapDrawable
                r29 = r1
                java.lang.String r1 = " to apply transformations: "
                r24 = r4
                java.lang.String r4 = "EngineInterceptor"
                if (r10 == 0) goto L_0x0316
                android.graphics.drawable.Drawable r10 = r0.f()
                android.graphics.drawable.BitmapDrawable r10 = (android.graphics.drawable.BitmapDrawable) r10
                android.graphics.Bitmap r10 = r10.getBitmap()
                android.graphics.Bitmap$Config[] r7 = d4.s.f10958c
                r25 = r8
                android.graphics.Bitmap$Config r8 = k4.a.c(r10)
                boolean r7 = kotlin.collections.m.z(r7, r8)
                if (r7 == 0) goto L_0x02c6
                r1 = r10
                r26 = r11
            L_0x02c3:
                r10 = 0
                goto L_0x036f
            L_0x02c6:
                k4.k r7 = r13.f7998i
                if (r7 == 0) goto L_0x02f8
                int r8 = r7.getLevel()
                r26 = r11
                r11 = 4
                if (r8 > r11) goto L_0x02f5
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r11 = "Converting bitmap with config "
                r8.append(r11)
                android.graphics.Bitmap$Config r10 = k4.a.c(r10)
                r8.append(r10)
                r8.append(r1)
                r8.append(r9)
                java.lang.String r1 = r8.toString()
                r8 = 4
                r10 = 0
                r7.a(r4, r8, r1, r10)
            L_0x02f5:
                kotlin.Unit r1 = kotlin.Unit.f39065a
                goto L_0x02fa
            L_0x02f8:
                r26 = r11
            L_0x02fa:
                z3.g r18 = r13.f7997h
                android.graphics.drawable.Drawable r19 = r0.f()
                android.graphics.Bitmap$Config r20 = r3.d()
                g4.f r22 = r3.i()
                boolean r23 = r3.a()
                r21 = r6
                android.graphics.Bitmap r10 = r18.a(r19, r20, r21, r22, r23)
                r1 = r10
                goto L_0x02c3
            L_0x0316:
                r25 = r8
                r26 = r11
                k4.k r7 = r13.f7998i
                if (r7 == 0) goto L_0x0354
                int r8 = r7.getLevel()
                r10 = 4
                if (r8 > r10) goto L_0x0350
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r10 = "Converting drawable of type "
                r8.append(r10)
                android.graphics.drawable.Drawable r10 = r0.f()
                java.lang.Class r10 = r10.getClass()
                java.lang.String r10 = r10.getCanonicalName()
                r8.append(r10)
                r8.append(r1)
                r8.append(r9)
                java.lang.String r1 = r8.toString()
                r8 = 4
                r10 = 0
                r7.a(r4, r8, r1, r10)
                goto L_0x0351
            L_0x0350:
                r10 = 0
            L_0x0351:
                kotlin.Unit r1 = kotlin.Unit.f39065a
                goto L_0x0355
            L_0x0354:
                r10 = 0
            L_0x0355:
                z3.g r18 = r13.f7997h
                android.graphics.drawable.Drawable r19 = r0.f()
                android.graphics.Bitmap$Config r20 = r3.d()
                g4.f r22 = r3.i()
                boolean r23 = r3.a()
                r21 = r6
                android.graphics.Bitmap r1 = r18.a(r19, r20, r21, r22, r23)
            L_0x036f:
                r5.h(r2, r1)
                int r4 = r9.size()
                r7 = r28
                r21 = r0
                r19 = r1
                r20 = r19
                r0 = r2
                r1 = r3
                r11 = r5
                r8 = r6
                r22 = r9
                r6 = r13
                r5 = r24
                r10 = r25
                r18 = r26
                r3 = 0
                r2 = r29
            L_0x038e:
                if (r3 >= r4) goto L_0x041e
                java.lang.Object r23 = r9.get(r3)
                r24 = r4
                r4 = r23
                i4.a r4 = (i4.a) r4
                r29 = r4
                x3.a r4 = r6.f7991b
                r7.f8012r = r12
                r7.f8013s = r13
                r7.f8014t = r14
                r7.f8015u = r15
                r7.f8016v = r0
                r7.K = r10
                r7.f8017w = r8
                r7.f8018x = r11
                r7.f8019y = r5
                r7.f8020z = r1
                r7.A = r2
                r23 = r1
                r1 = r22
                r7.B = r1
                r7.C = r6
                r1 = r21
                r7.D = r1
                r7.E = r9
                r21 = r2
                r2 = r20
                r7.F = r2
                r7.L = r3
                r20 = r3
                r3 = r24
                r7.O = r3
                r3 = r19
                r7.G = r3
                r3 = r29
                r7.H = r3
                r7.I = r2
                r29 = r6
                r6 = 3
                r7.P = r6
                java.lang.Object r2 = r3.b(r4, r2, r8, r5)
                r3 = r18
                if (r2 != r3) goto L_0x03ea
                return r3
            L_0x03ea:
                r16 = r1
                r18 = r3
                r3 = r20
                r1 = r23
                r4 = r24
                r20 = r14
                r14 = r13
                r13 = r12
                r12 = r11
                r11 = r10
                r10 = r9
                r9 = r8
                r8 = r7
                r7 = r29
            L_0x03ff:
                android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
                kotlin.coroutines.CoroutineContext r23 = r8.getContext()
                ln.c2.i(r23)
                r17 = 1
                int r3 = r3 + 1
                r6 = r7
                r7 = r8
                r8 = r9
                r9 = r10
                r10 = r11
                r11 = r12
                r12 = r13
                r13 = r14
                r14 = r20
                r20 = r2
                r2 = r21
                r21 = r16
                goto L_0x038e
            L_0x041e:
                r2 = r20
                r1 = r21
                r17 = 1
                r11.o(r0, r2)
                android.content.Context r0 = r0.k()
                android.content.res.Resources r0 = r0.getResources()
                android.graphics.drawable.BitmapDrawable r3 = new android.graphics.drawable.BitmapDrawable
                r3.<init>(r0, r2)
                r20 = 0
                r21 = 0
                r22 = 6
                r23 = 0
                r18 = r1
                r19 = r3
                a4.e r0 = a4.e.e(r18, r19, r20, r21, r22, r23)
            L_0x0444:
                android.graphics.drawable.Drawable r10 = r0.f()
                boolean r1 = r10 instanceof android.graphics.drawable.BitmapDrawable
                if (r1 != 0) goto L_0x044d
                r10 = 0
            L_0x044d:
                android.graphics.drawable.BitmapDrawable r10 = (android.graphics.drawable.BitmapDrawable) r10
                if (r10 == 0) goto L_0x045c
                android.graphics.Bitmap r1 = r10.getBitmap()
                if (r1 == 0) goto L_0x045c
                r1.prepareToDraw()
                kotlin.Unit r1 = kotlin.Unit.f39065a
            L_0x045c:
                android.graphics.drawable.Drawable r1 = r0.a()
                boolean r2 = r0.b()
                z3.b r0 = r0.c()
                b4.a r3 = r7.Q
                r3.p(r1)
                b4.a r3 = r7.Q
                kotlin.jvm.internal.m0 r4 = r7.R
                T r4 = r4.f39149a
                f4.h r4 = (f4.h) r4
                kotlin.jvm.internal.m0 r5 = r7.f8010f0
                T r5 = r5.f39149a
                d4.l r5 = (d4.l) r5
                boolean r3 = r3.q(r4, r5, r1, r2)
                kotlin.jvm.internal.m0 r4 = r7.R
                T r4 = r4.f39149a
                f4.h r4 = (f4.h) r4
                kotlin.jvm.internal.m0 r5 = r7.f8010f0
                T r5 = r5.f39149a
                d4.l r5 = (d4.l) r5
                java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.b.a(r3)
                boolean r3 = r3.booleanValue()
                if (r3 == 0) goto L_0x0497
                r11 = r5
                goto L_0x0498
            L_0x0497:
                r11 = 0
            L_0x0498:
                b4.b$a r3 = r7.Y
                b4.c r3 = (b4.c) r3
                android.graphics.Bitmap r3 = r3.d()
                if (r3 == 0) goto L_0x04a4
                r10 = 1
                goto L_0x04a5
            L_0x04a4:
                r10 = 0
            L_0x04a5:
                f4.i$a r3 = new f4.i$a
                r3.<init>(r11, r2, r0, r10)
                f4.m r0 = new f4.m
                r0.<init>(r1, r4, r3)
                return r0
            L_0x04b0:
                sk.r r0 = new sk.r
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: b4.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public a(@NotNull v3.b bVar, @NotNull x3.a aVar, @NotNull x3.c cVar, @NotNull t tVar, @NotNull m mVar, @NotNull s sVar, @NotNull l lVar, @NotNull g gVar, k kVar) {
        this.f7990a = bVar;
        this.f7991b = aVar;
        this.f7992c = cVar;
        this.f7993d = tVar;
        this.f7994e = mVar;
        this.f7995f = sVar;
        this.f7996g = lVar;
        this.f7997h = gVar;
        this.f7998i = kVar;
    }

    /* access modifiers changed from: private */
    public final void m(Object obj) {
        if (obj instanceof BitmapDrawable) {
            x3.c cVar = this.f7992c;
            Bitmap bitmap = ((BitmapDrawable) obj).getBitmap();
            if (bitmap != null) {
                cVar.a(bitmap, false);
            }
        } else if (obj instanceof Bitmap) {
            this.f7992c.a((Bitmap) obj, false);
        }
    }

    private final boolean o(d4.l lVar, o.a aVar, h hVar, g4.g gVar) {
        g4.g gVar2;
        int i10;
        int i11;
        g4.g gVar3 = gVar;
        if (gVar3 instanceof g4.b) {
            if (!aVar.a()) {
                return true;
            }
            k kVar = this.f7998i;
            if (kVar != null && kVar.getLevel() <= 3) {
                kVar.a("EngineInterceptor", 3, hVar.l() + ": Requested original size, but cached image is sampled.", (Throwable) null);
            }
            return false;
        } else if (!(gVar3 instanceof g4.c)) {
            return true;
        } else {
            d4.l lVar2 = lVar;
            if (!(lVar2 instanceof l.b)) {
                lVar2 = null;
            }
            l.b bVar = (l.b) lVar2;
            if (bVar != null) {
                gVar2 = bVar.a();
            } else {
                gVar2 = null;
            }
            if (gVar2 instanceof g4.c) {
                g4.c cVar = (g4.c) gVar2;
                i10 = cVar.getWidth();
                i11 = cVar.getHeight();
            } else if (!Intrinsics.a(gVar2, g4.b.f11507a) && gVar2 != null) {
                throw new r();
            } else {
                Bitmap b10 = aVar.b();
                i10 = b10.getWidth();
                i11 = b10.getHeight();
            }
            g4.c cVar2 = (g4.c) gVar3;
            if (Math.abs(i10 - cVar2.getWidth()) <= 1 && Math.abs(i11 - cVar2.getHeight()) <= 1) {
                return true;
            }
            double d10 = e.d(i10, i11, cVar2.getWidth(), cVar2.getHeight(), hVar.E());
            if (d10 != 1.0d && !k4.h.b(hVar)) {
                k kVar2 = this.f7998i;
                if (kVar2 != null && kVar2.getLevel() <= 3) {
                    kVar2.a("EngineInterceptor", 3, hVar.l() + ": Cached image's request size (" + i10 + ", " + i11 + ") " + "does not exactly match the requested size (" + cVar2.getWidth() + ", " + cVar2.getHeight() + ", " + hVar.E() + ").", (Throwable) null);
                }
                return false;
            } else if (d10 <= 1.0d || !aVar.a()) {
                return true;
            } else {
                k kVar3 = this.f7998i;
                if (kVar3 != null && kVar3.getLevel() <= 3) {
                    kVar3.a("EngineInterceptor", 3, hVar.l() + ": Cached image's request size (" + i10 + ", " + i11 + ") " + "is smaller than the requested size (" + cVar2.getWidth() + ", " + cVar2.getHeight() + ", " + hVar.E() + ").", (Throwable) null);
                }
                return false;
            }
        }
    }

    /* access modifiers changed from: private */
    public final void p(Drawable drawable) {
        Bitmap bitmap = null;
        if (!(drawable instanceof BitmapDrawable)) {
            drawable = null;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        if (bitmapDrawable != null) {
            bitmap = bitmapDrawable.getBitmap();
        }
        if (bitmap != null) {
            this.f7992c.a(bitmap, true);
            this.f7992c.c(bitmap);
        }
    }

    /* access modifiers changed from: private */
    public final boolean q(h hVar, d4.l lVar, Drawable drawable, boolean z10) {
        if (hVar.y().getWriteEnabled() && lVar != null) {
            Bitmap bitmap = null;
            if (!(drawable instanceof BitmapDrawable)) {
                drawable = null;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable != null) {
                bitmap = bitmapDrawable.getBitmap();
            }
            if (bitmap != null) {
                this.f7993d.c(lVar, bitmap, z10);
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v16, resolved type: b4.a} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x015b A[Catch:{ all -> 0x022c }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01ad A[Catch:{ all -> 0x022c }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x021e A[Catch:{ all -> 0x022c }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull b4.b.a r29, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super f4.i> r30) {
        /*
            r28 = this;
            r12 = r28
            r13 = r29
            r0 = r30
            boolean r1 = r0 instanceof b4.a.b
            if (r1 == 0) goto L_0x0019
            r1 = r0
            b4.a$b r1 = (b4.a.b) r1
            int r2 = r1.f8000r
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0019
            int r2 = r2 - r3
            r1.f8000r = r2
            goto L_0x001e
        L_0x0019:
            b4.a$b r1 = new b4.a$b
            r1.<init>(r12, r0)
        L_0x001e:
            r0 = r1
            java.lang.Object r1 = r0.f7999q
            java.lang.Object r14 = vk.d.f()
            int r2 = r0.f8000r
            r15 = 1
            if (r2 == 0) goto L_0x006a
            if (r2 != r15) goto L_0x0062
            java.lang.Object r2 = r0.E
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
            java.lang.Object r2 = r0.D
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r2 = r0.C
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r2 = r0.B
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r2 = r0.A
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r2 = r0.f8008z
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r2 = r0.f8007y
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r2 = r0.f8005w
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r2 = r0.f8004v
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r2 = r0.f8003u
            b4.b$a r2 = (b4.b.a) r2
            java.lang.Object r0 = r0.f8002t
            r3 = r0
            b4.a r3 = (b4.a) r3
            sk.u.b(r1)     // Catch:{ all -> 0x005e }
            goto L_0x021f
        L_0x005e:
            r0 = move-exception
            r13 = r2
            goto L_0x022e
        L_0x0062:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x006a:
            sk.u.b(r1)
            boolean r1 = r13 instanceof b4.c     // Catch:{ all -> 0x022c }
            if (r1 == 0) goto L_0x0220
            kotlin.jvm.internal.m0 r11 = new kotlin.jvm.internal.m0     // Catch:{ all -> 0x022c }
            r11.<init>()     // Catch:{ all -> 0x022c }
            f4.h r1 = r29.getRequest()     // Catch:{ all -> 0x022c }
            r11.f39149a = r1     // Catch:{ all -> 0x022c }
            android.content.Context r10 = r1.k()     // Catch:{ all -> 0x022c }
            T r1 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r1 = (f4.h) r1     // Catch:{ all -> 0x022c }
            java.lang.Object r9 = r1.l()     // Catch:{ all -> 0x022c }
            kotlin.jvm.internal.m0 r8 = new kotlin.jvm.internal.m0     // Catch:{ all -> 0x022c }
            r8.<init>()     // Catch:{ all -> 0x022c }
            g4.g r1 = r29.getSize()     // Catch:{ all -> 0x022c }
            r8.f39149a = r1     // Catch:{ all -> 0x022c }
            kotlin.jvm.internal.m0 r7 = new kotlin.jvm.internal.m0     // Catch:{ all -> 0x022c }
            r7.<init>()     // Catch:{ all -> 0x022c }
            r1 = r13
            b4.c r1 = (b4.c) r1     // Catch:{ all -> 0x022c }
            v3.c r1 = r1.e()     // Catch:{ all -> 0x022c }
            r7.f39149a = r1     // Catch:{ all -> 0x022c }
            v3.c r1 = (v3.c) r1     // Catch:{ all -> 0x022c }
            T r2 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r2 = (f4.h) r2     // Catch:{ all -> 0x022c }
            r1.m(r2, r9)     // Catch:{ all -> 0x022c }
            kotlin.jvm.internal.m0 r6 = new kotlin.jvm.internal.m0     // Catch:{ all -> 0x022c }
            r6.<init>()     // Catch:{ all -> 0x022c }
            v3.b r1 = r12.f7990a     // Catch:{ all -> 0x022c }
            java.lang.Object r1 = k4.b.a(r1, r9)     // Catch:{ all -> 0x022c }
            r6.f39149a = r1     // Catch:{ all -> 0x022c }
            T r2 = r7.f39149a     // Catch:{ all -> 0x022c }
            v3.c r2 = (v3.c) r2     // Catch:{ all -> 0x022c }
            T r3 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r3 = (f4.h) r3     // Catch:{ all -> 0x022c }
            r2.f(r3, r1)     // Catch:{ all -> 0x022c }
            kotlin.jvm.internal.m0 r5 = new kotlin.jvm.internal.m0     // Catch:{ all -> 0x022c }
            r5.<init>()     // Catch:{ all -> 0x022c }
            T r1 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r1 = (f4.h) r1     // Catch:{ all -> 0x022c }
            T r2 = r6.f39149a     // Catch:{ all -> 0x022c }
            a4.g r1 = k4.h.a(r1, r2)     // Catch:{ all -> 0x022c }
            if (r1 == 0) goto L_0x00d4
            goto L_0x00dc
        L_0x00d4:
            v3.b r1 = r12.f7990a     // Catch:{ all -> 0x022c }
            T r2 = r6.f39149a     // Catch:{ all -> 0x022c }
            a4.g r1 = k4.b.c(r1, r2)     // Catch:{ all -> 0x022c }
        L_0x00dc:
            r5.f39149a = r1     // Catch:{ all -> 0x022c }
            kotlin.jvm.internal.m0 r4 = new kotlin.jvm.internal.m0     // Catch:{ all -> 0x022c }
            r4.<init>()     // Catch:{ all -> 0x022c }
            T r1 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r1 = (f4.h) r1     // Catch:{ all -> 0x022c }
            d4.l r1 = r1.x()     // Catch:{ all -> 0x022c }
            if (r1 == 0) goto L_0x00ee
            goto L_0x0100
        L_0x00ee:
            T r1 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r1 = (f4.h) r1     // Catch:{ all -> 0x022c }
            T r2 = r6.f39149a     // Catch:{ all -> 0x022c }
            T r3 = r5.f39149a     // Catch:{ all -> 0x022c }
            a4.g r3 = (a4.g) r3     // Catch:{ all -> 0x022c }
            T r15 = r8.f39149a     // Catch:{ all -> 0x022c }
            g4.g r15 = (g4.g) r15     // Catch:{ all -> 0x022c }
            d4.l r1 = r12.l(r1, r2, r3, r15)     // Catch:{ all -> 0x022c }
        L_0x0100:
            r4.f39149a = r1     // Catch:{ all -> 0x022c }
            kotlin.jvm.internal.m0 r15 = new kotlin.jvm.internal.m0     // Catch:{ all -> 0x022c }
            r15.<init>()     // Catch:{ all -> 0x022c }
            T r1 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r1 = (f4.h) r1     // Catch:{ all -> 0x022c }
            f4.b r1 = r1.y()     // Catch:{ all -> 0x022c }
            boolean r1 = r1.getReadEnabled()     // Catch:{ all -> 0x022c }
            if (r1 == 0) goto L_0x0120
            d4.m r1 = r12.f7994e     // Catch:{ all -> 0x022c }
            T r3 = r4.f39149a     // Catch:{ all -> 0x022c }
            d4.l r3 = (d4.l) r3     // Catch:{ all -> 0x022c }
            d4.o$a r1 = r1.a(r3)     // Catch:{ all -> 0x022c }
            goto L_0x0121
        L_0x0120:
            r1 = 0
        L_0x0121:
            r15.f39149a = r1     // Catch:{ all -> 0x022c }
            d4.o$a r1 = (d4.o.a) r1     // Catch:{ all -> 0x022c }
            if (r1 == 0) goto L_0x0156
            android.graphics.Bitmap r1 = r1.b()     // Catch:{ all -> 0x022c }
            if (r1 == 0) goto L_0x0156
            d4.s r3 = r12.f7995f     // Catch:{ all -> 0x022c }
            T r2 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r2 = (f4.h) r2     // Catch:{ all -> 0x022c }
            r17 = r5
            android.graphics.Bitmap$Config r5 = k4.a.c(r1)     // Catch:{ all -> 0x022c }
            boolean r2 = r3.b(r2, r5)     // Catch:{ all -> 0x022c }
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.b.a(r2)     // Catch:{ all -> 0x022c }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x022c }
            if (r2 == 0) goto L_0x0148
            goto L_0x0149
        L_0x0148:
            r1 = 0
        L_0x0149:
            if (r1 == 0) goto L_0x0158
            android.content.res.Resources r2 = r10.getResources()     // Catch:{ all -> 0x022c }
            android.graphics.drawable.BitmapDrawable r3 = new android.graphics.drawable.BitmapDrawable     // Catch:{ all -> 0x022c }
            r3.<init>(r2, r1)     // Catch:{ all -> 0x022c }
            r5 = r3
            goto L_0x0159
        L_0x0156:
            r17 = r5
        L_0x0158:
            r5 = 0
        L_0x0159:
            if (r5 == 0) goto L_0x01ad
            T r1 = r4.f39149a     // Catch:{ all -> 0x022c }
            d4.l r1 = (d4.l) r1     // Catch:{ all -> 0x022c }
            T r2 = r15.f39149a     // Catch:{ all -> 0x022c }
            d4.o$a r2 = (d4.o.a) r2     // Catch:{ all -> 0x022c }
            T r3 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r3 = (f4.h) r3     // Catch:{ all -> 0x022c }
            r16 = r5
            T r5 = r8.f39149a     // Catch:{ all -> 0x022c }
            g4.g r5 = (g4.g) r5     // Catch:{ all -> 0x022c }
            boolean r1 = r12.n(r1, r2, r3, r5)     // Catch:{ all -> 0x022c }
            if (r1 == 0) goto L_0x01af
            f4.m r0 = new f4.m     // Catch:{ all -> 0x022c }
            T r1 = r15.f39149a     // Catch:{ all -> 0x022c }
            d4.o$a r1 = (d4.o.a) r1     // Catch:{ all -> 0x022c }
            android.graphics.Bitmap r1 = r1.b()     // Catch:{ all -> 0x022c }
            android.content.res.Resources r2 = r10.getResources()     // Catch:{ all -> 0x022c }
            android.graphics.drawable.BitmapDrawable r3 = new android.graphics.drawable.BitmapDrawable     // Catch:{ all -> 0x022c }
            r3.<init>(r2, r1)     // Catch:{ all -> 0x022c }
            T r1 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r1 = (f4.h) r1     // Catch:{ all -> 0x022c }
            f4.i$a r2 = new f4.i$a     // Catch:{ all -> 0x022c }
            T r4 = r4.f39149a     // Catch:{ all -> 0x022c }
            d4.l r4 = (d4.l) r4     // Catch:{ all -> 0x022c }
            T r5 = r15.f39149a     // Catch:{ all -> 0x022c }
            d4.o$a r5 = (d4.o.a) r5     // Catch:{ all -> 0x022c }
            boolean r5 = r5.a()     // Catch:{ all -> 0x022c }
            z3.b r6 = z3.b.MEMORY_CACHE     // Catch:{ all -> 0x022c }
            r7 = r13
            b4.c r7 = (b4.c) r7     // Catch:{ all -> 0x022c }
            android.graphics.Bitmap r7 = r7.d()     // Catch:{ all -> 0x022c }
            if (r7 == 0) goto L_0x01a5
            r15 = 1
            goto L_0x01a6
        L_0x01a5:
            r15 = 0
        L_0x01a6:
            r2.<init>(r4, r5, r6, r15)     // Catch:{ all -> 0x022c }
            r0.<init>(r3, r1, r2)     // Catch:{ all -> 0x022c }
            return r0
        L_0x01ad:
            r16 = r5
        L_0x01af:
            T r1 = r11.f39149a     // Catch:{ all -> 0x022c }
            f4.h r1 = (f4.h) r1     // Catch:{ all -> 0x022c }
            ln.j0 r5 = r1.q()     // Catch:{ all -> 0x022c }
            b4.a$c r3 = new b4.a$c     // Catch:{ all -> 0x022c }
            r18 = 0
            r1 = r3
            r2 = r28
            r19 = r14
            r14 = r3
            r3 = r11
            r20 = r4
            r4 = r15
            r23 = r5
            r22 = r16
            r21 = r17
            r5 = r6
            r24 = r6
            r6 = r21
            r16 = r7
            r7 = r29
            r17 = r8
            r25 = r9
            r9 = r16
            r26 = r14
            r14 = r10
            r10 = r20
            r27 = r15
            r15 = r11
            r11 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x022c }
            r0.f8002t = r12     // Catch:{ all -> 0x022c }
            r0.f8003u = r13     // Catch:{ all -> 0x022c }
            r0.f8004v = r15     // Catch:{ all -> 0x022c }
            r0.f8005w = r14     // Catch:{ all -> 0x022c }
            r1 = r25
            r0.f8006x = r1     // Catch:{ all -> 0x022c }
            r1 = r17
            r0.f8007y = r1     // Catch:{ all -> 0x022c }
            r1 = r16
            r0.f8008z = r1     // Catch:{ all -> 0x022c }
            r1 = r24
            r0.A = r1     // Catch:{ all -> 0x022c }
            r1 = r21
            r0.B = r1     // Catch:{ all -> 0x022c }
            r1 = r20
            r0.C = r1     // Catch:{ all -> 0x022c }
            r1 = r27
            r0.D = r1     // Catch:{ all -> 0x022c }
            r3 = r22
            r0.E = r3     // Catch:{ all -> 0x022c }
            r1 = 1
            r0.f8000r = r1     // Catch:{ all -> 0x022c }
            r1 = r23
            r2 = r26
            java.lang.Object r1 = ln.i.g(r1, r2, r0)     // Catch:{ all -> 0x022c }
            r0 = r19
            if (r1 != r0) goto L_0x021f
            return r0
        L_0x021f:
            return r1
        L_0x0220:
            java.lang.String r0 = "Check failed."
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x022c }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x022c }
            r1.<init>(r0)     // Catch:{ all -> 0x022c }
            throw r1     // Catch:{ all -> 0x022c }
        L_0x022c:
            r0 = move-exception
            r3 = r12
        L_0x022e:
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException
            if (r1 != 0) goto L_0x023d
            d4.s r1 = r3.f7995f
            f4.h r2 = r13.getRequest()
            f4.f r0 = r1.a(r2, r0)
            return r0
        L_0x023d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.a.a(b4.b$a, kotlin.coroutines.d):java.lang.Object");
    }

    @VisibleForTesting
    public final d4.l l(@NotNull h hVar, @NotNull Object obj, @NotNull a4.g<Object> gVar, @NotNull g4.g gVar2) {
        String b10 = gVar.b(obj);
        if (b10 == null) {
            return null;
        }
        if (hVar.H().isEmpty()) {
            l.a aVar = d4.l.f10902a;
            return new l.b(b10, r.j(), (g4.g) null, hVar.A().c());
        }
        l.a aVar2 = d4.l.f10902a;
        List<i4.a> H = hVar.H();
        f4.l A = hVar.A();
        ArrayList arrayList = new ArrayList(H.size());
        int size = H.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(H.get(i10).a());
        }
        return new l.b(b10, arrayList, gVar2, A.c());
    }

    @VisibleForTesting
    public final boolean n(d4.l lVar, @NotNull o.a aVar, @NotNull h hVar, @NotNull g4.g gVar) {
        if (!o(lVar, aVar, hVar, gVar)) {
            return false;
        }
        if (this.f7995f.b(hVar, k4.a.c(aVar.b()))) {
            return true;
        }
        k kVar = this.f7998i;
        if (kVar != null && kVar.getLevel() <= 3) {
            kVar.a("EngineInterceptor", 3, hVar.l() + ": Cached bitmap is hardware-backed, which is incompatible with the request.", (Throwable) null);
        }
        return false;
    }
}
