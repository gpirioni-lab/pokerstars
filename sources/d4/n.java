package d4;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import f4.m;
import k4.e;
import k4.k;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import x3.c;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B-\u0012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b#\u0010$J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016J\u001b\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000fH@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u001e\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00138\u0016X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Ld4/n;", "Ld4/u;", "Landroid/graphics/Bitmap;", "bitmap", "", "m", "k", "Landroid/graphics/drawable/Drawable;", "placeholder", "cached", "e", "Lf4/m;", "result", "f", "(Lf4/m;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lf4/f;", "b", "(Lf4/f;Lkotlin/coroutines/d;)Ljava/lang/Object;", "a", "Lh4/a;", "Lh4/a;", "l", "()Lh4/a;", "target", "Lx3/c;", "Lx3/c;", "referenceCounter", "Lv3/c;", "c", "Lv3/c;", "eventListener", "Lk4/k;", "d", "Lk4/k;", "logger", "<init>", "(Lh4/a;Lx3/c;Lv3/c;Lk4/k;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class n extends u {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h4.a<?> f10910a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final c f10911b;

    /* renamed from: c  reason: collision with root package name */
    private final v3.c f10912c;

    /* renamed from: d  reason: collision with root package name */
    private final k f10913d;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H@"}, d2 = {"Lf4/f;", "result", "Lkotlin/coroutines/d;", "", "continuation", "", "error"}, k = 3, mv = {1, 4, 0})
    @f(c = "coil.memory.PoolableTargetDelegate", f = "TargetDelegate.kt", l = {277, 301}, m = "error")
    static final class a extends d {
        Object A;
        Object B;

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f10914q;

        /* renamed from: r  reason: collision with root package name */
        int f10915r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ n f10916s;

        /* renamed from: t  reason: collision with root package name */
        Object f10917t;

        /* renamed from: u  reason: collision with root package name */
        Object f10918u;

        /* renamed from: v  reason: collision with root package name */
        Object f10919v;

        /* renamed from: w  reason: collision with root package name */
        Object f10920w;

        /* renamed from: x  reason: collision with root package name */
        Object f10921x;

        /* renamed from: y  reason: collision with root package name */
        Object f10922y;

        /* renamed from: z  reason: collision with root package name */
        Object f10923z;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(n nVar, kotlin.coroutines.d dVar) {
            super(dVar);
            this.f10916s = nVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10914q = obj;
            this.f10915r |= Integer.MIN_VALUE;
            return this.f10916s.b((f4.f) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H@"}, d2 = {"Lf4/m;", "result", "Lkotlin/coroutines/d;", "", "continuation", "", "success"}, k = 3, mv = {1, 4, 0})
    @f(c = "coil.memory.PoolableTargetDelegate", f = "TargetDelegate.kt", l = {237, 250}, m = "success")
    static final class b extends d {
        Object A;
        Object B;
        Object C;

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f10924q;

        /* renamed from: r  reason: collision with root package name */
        int f10925r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ n f10926s;

        /* renamed from: t  reason: collision with root package name */
        Object f10927t;

        /* renamed from: u  reason: collision with root package name */
        Object f10928u;

        /* renamed from: v  reason: collision with root package name */
        Object f10929v;

        /* renamed from: w  reason: collision with root package name */
        Object f10930w;

        /* renamed from: x  reason: collision with root package name */
        Object f10931x;

        /* renamed from: y  reason: collision with root package name */
        Object f10932y;

        /* renamed from: z  reason: collision with root package name */
        Object f10933z;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(n nVar, kotlin.coroutines.d dVar) {
            super(dVar);
            this.f10926s = nVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10924q = obj;
            this.f10925r |= Integer.MIN_VALUE;
            return this.f10926s.f((m) null, this);
        }
    }

    public n(@NotNull h4.a<?> aVar, @NotNull c cVar, @NotNull v3.c cVar2, k kVar) {
        super((DefaultConstructorMarker) null);
        this.f10910a = aVar;
        this.f10911b = cVar;
        this.f10912c = cVar2;
        this.f10913d = kVar;
    }

    /* access modifiers changed from: private */
    public final void k(Bitmap bitmap) {
        Bitmap d10 = e.g(d().getView()).d(this, bitmap);
        if (d10 != null) {
            this.f10911b.b(d10);
        }
    }

    /* access modifiers changed from: private */
    public final void m(Bitmap bitmap) {
        if (bitmap != null) {
            this.f10911b.c(bitmap);
        }
    }

    public void a() {
        if (this.f10911b instanceof x3.d) {
            d().d();
            return;
        }
        m((Bitmap) null);
        d().d();
        k((Bitmap) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(@org.jetbrains.annotations.NotNull f4.f r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof d4.n.a
            if (r0 == 0) goto L_0x0013
            r0 = r15
            d4.n$a r0 = (d4.n.a) r0
            int r1 = r0.f10915r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f10915r = r1
            goto L_0x0018
        L_0x0013:
            d4.n$a r0 = new d4.n$a
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f10914q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f10915r
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0083
            if (r2 == r4) goto L_0x005a
            if (r2 != r3) goto L_0x0052
            java.lang.Object r14 = r0.B
            j4.b r14 = (j4.b) r14
            java.lang.Object r14 = r0.A
            k4.k r14 = (k4.k) r14
            java.lang.Object r14 = r0.f10923z
            v3.c r14 = (v3.c) r14
            java.lang.Object r1 = r0.f10922y
            f4.f r1 = (f4.f) r1
            java.lang.Object r2 = r0.f10921x
            h4.b r2 = (h4.b) r2
            java.lang.Object r2 = r0.f10920w
            h4.a r2 = (h4.a) r2
            java.lang.Object r2 = r0.f10919v
            d4.n r2 = (d4.n) r2
            java.lang.Object r3 = r0.f10918u
            f4.f r3 = (f4.f) r3
            java.lang.Object r0 = r0.f10917t
            d4.n r0 = (d4.n) r0
            sk.u.b(r15)
            goto L_0x01a7
        L_0x0052:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x005a:
            java.lang.Object r14 = r0.B
            j4.b r14 = (j4.b) r14
            java.lang.Object r14 = r0.A
            k4.k r14 = (k4.k) r14
            java.lang.Object r14 = r0.f10923z
            v3.c r14 = (v3.c) r14
            java.lang.Object r1 = r0.f10922y
            f4.f r1 = (f4.f) r1
            java.lang.Object r2 = r0.f10921x
            h4.b r2 = (h4.b) r2
            java.lang.Object r2 = r0.f10920w
            h4.a r2 = (h4.a) r2
            java.lang.Object r2 = r0.f10919v
            d4.n r2 = (d4.n) r2
            java.lang.Object r2 = r0.f10918u
            f4.f r2 = (f4.f) r2
            java.lang.Object r0 = r0.f10917t
            d4.n r0 = (d4.n) r0
            sk.u.b(r15)
            goto L_0x0119
        L_0x0083:
            sk.u.b(r15)
            x3.c r15 = r13.f10911b
            boolean r15 = r15 instanceof x3.d
            java.lang.String r2 = "' does not implement coil.transition.TransitionTarget."
            java.lang.String r6 = "' as '"
            java.lang.String r7 = "Ignoring '"
            r8 = 3
            java.lang.String r9 = "TargetDelegate"
            if (r15 == 0) goto L_0x0122
            h4.a r15 = r13.d()
            v3.c r3 = r13.f10912c
            k4.k r10 = r13.f10913d
            f4.h r11 = r14.b()
            j4.b r11 = r11.I()
            j4.b r12 = j4.b.f11754a
            if (r11 != r12) goto L_0x00b4
            android.graphics.drawable.Drawable r14 = r14.a()
            r15.c(r14)
            goto L_0x01b1
        L_0x00b4:
            boolean r12 = r15 instanceof j4.c
            if (r12 != 0) goto L_0x00f2
            f4.h r0 = r14.b()
            f4.d r0 = r0.o()
            j4.b r0 = r0.l()
            if (r0 == 0) goto L_0x00e9
            if (r10 == 0) goto L_0x00e9
            int r0 = r10.getLevel()
            if (r0 > r8) goto L_0x00e9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            r0.append(r11)
            r0.append(r6)
            r0.append(r15)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r10.a(r9, r8, r0, r5)
        L_0x00e9:
            android.graphics.drawable.Drawable r14 = r14.a()
            r15.c(r14)
            goto L_0x01b1
        L_0x00f2:
            f4.h r2 = r14.b()
            r3.j(r2)
            r2 = r15
            j4.c r2 = (j4.c) r2
            r0.f10917t = r13
            r0.f10918u = r14
            r0.f10919v = r13
            r0.f10920w = r15
            r0.f10921x = r15
            r0.f10922y = r14
            r0.f10923z = r3
            r0.A = r10
            r0.B = r11
            r0.f10915r = r4
            java.lang.Object r15 = r11.a(r2, r14, r0)
            if (r15 != r1) goto L_0x0117
            return r1
        L_0x0117:
            r1 = r14
            r14 = r3
        L_0x0119:
            f4.h r15 = r1.b()
            r14.n(r15)
            goto L_0x01b1
        L_0x0122:
            r13.m(r5)
            h4.a r15 = r13.d()
            v3.c r4 = r13.f10912c
            k4.k r10 = r13.f10913d
            f4.h r11 = r14.b()
            j4.b r11 = r11.I()
            j4.b r12 = j4.b.f11754a
            if (r11 != r12) goto L_0x0141
            android.graphics.drawable.Drawable r14 = r14.a()
            r15.c(r14)
            goto L_0x017d
        L_0x0141:
            boolean r12 = r15 instanceof j4.c
            if (r12 != 0) goto L_0x017f
            f4.h r0 = r14.b()
            f4.d r0 = r0.o()
            j4.b r0 = r0.l()
            if (r0 == 0) goto L_0x0176
            if (r10 == 0) goto L_0x0176
            int r0 = r10.getLevel()
            if (r0 > r8) goto L_0x0176
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            r0.append(r11)
            r0.append(r6)
            r0.append(r15)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r10.a(r9, r8, r0, r5)
        L_0x0176:
            android.graphics.drawable.Drawable r14 = r14.a()
            r15.c(r14)
        L_0x017d:
            r2 = r13
            goto L_0x01ae
        L_0x017f:
            f4.h r2 = r14.b()
            r4.j(r2)
            r2 = r15
            j4.c r2 = (j4.c) r2
            r0.f10917t = r13
            r0.f10918u = r14
            r0.f10919v = r13
            r0.f10920w = r15
            r0.f10921x = r15
            r0.f10922y = r14
            r0.f10923z = r4
            r0.A = r10
            r0.B = r11
            r0.f10915r = r3
            java.lang.Object r15 = r11.a(r2, r14, r0)
            if (r15 != r1) goto L_0x01a4
            return r1
        L_0x01a4:
            r2 = r13
            r1 = r14
            r14 = r4
        L_0x01a7:
            f4.h r15 = r1.b()
            r14.n(r15)
        L_0x01ae:
            r2.k(r5)
        L_0x01b1:
            kotlin.Unit r14 = kotlin.Unit.f39065a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: d4.n.b(f4.f, kotlin.coroutines.d):java.lang.Object");
    }

    public void e(Drawable drawable, Bitmap bitmap) {
        if (this.f10911b instanceof x3.d) {
            d().b(drawable);
            return;
        }
        m(bitmap);
        d().b(drawable);
        k(bitmap);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object f(@org.jetbrains.annotations.NotNull f4.m r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            boolean r3 = r2 instanceof d4.n.b
            if (r3 == 0) goto L_0x0019
            r3 = r2
            d4.n$b r3 = (d4.n.b) r3
            int r4 = r3.f10925r
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f10925r = r4
            goto L_0x001e
        L_0x0019:
            d4.n$b r3 = new d4.n$b
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f10924q
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f10925r
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L_0x0094
            if (r5 == r7) goto L_0x0065
            if (r5 != r6) goto L_0x005d
            java.lang.Object r1 = r3.C
            j4.b r1 = (j4.b) r1
            java.lang.Object r1 = r3.B
            k4.k r1 = (k4.k) r1
            java.lang.Object r1 = r3.A
            v3.c r1 = (v3.c) r1
            java.lang.Object r4 = r3.f10933z
            f4.m r4 = (f4.m) r4
            java.lang.Object r5 = r3.f10932y
            h4.b r5 = (h4.b) r5
            java.lang.Object r5 = r3.f10931x
            h4.a r5 = (h4.a) r5
            java.lang.Object r5 = r3.f10930w
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            java.lang.Object r6 = r3.f10929v
            d4.n r6 = (d4.n) r6
            java.lang.Object r7 = r3.f10928u
            f4.m r7 = (f4.m) r7
            java.lang.Object r3 = r3.f10927t
            d4.n r3 = (d4.n) r3
            sk.u.b(r2)
            r7 = r1
            r1 = r4
            goto L_0x01bf
        L_0x005d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0065:
            java.lang.Object r1 = r3.C
            j4.b r1 = (j4.b) r1
            java.lang.Object r1 = r3.B
            k4.k r1 = (k4.k) r1
            java.lang.Object r1 = r3.A
            v3.c r1 = (v3.c) r1
            java.lang.Object r4 = r3.f10933z
            f4.m r4 = (f4.m) r4
            java.lang.Object r5 = r3.f10932y
            h4.b r5 = (h4.b) r5
            java.lang.Object r5 = r3.f10931x
            h4.a r5 = (h4.a) r5
            java.lang.Object r5 = r3.f10930w
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            java.lang.Object r5 = r3.f10929v
            d4.n r5 = (d4.n) r5
            java.lang.Object r5 = r3.f10928u
            f4.m r5 = (f4.m) r5
            java.lang.Object r3 = r3.f10927t
            d4.n r3 = (d4.n) r3
            sk.u.b(r2)
            r6 = r1
            r1 = r4
            goto L_0x0130
        L_0x0094:
            sk.u.b(r2)
            android.graphics.Bitmap r5 = d4.v.b(r17)
            x3.c r2 = r16.f10911b
            boolean r2 = r2 instanceof x3.d
            r8 = 0
            java.lang.String r9 = "' does not implement coil.transition.TransitionTarget."
            java.lang.String r10 = "' as '"
            java.lang.String r11 = "Ignoring '"
            r12 = 3
            java.lang.String r13 = "TargetDelegate"
            if (r2 == 0) goto L_0x0139
            h4.a r2 = r16.d()
            v3.c r6 = r0.f10912c
            k4.k r14 = r0.f10913d
            f4.h r15 = r17.b()
            j4.b r15 = r15.I()
            j4.b r7 = j4.b.f11754a
            if (r15 != r7) goto L_0x00ca
            android.graphics.drawable.Drawable r1 = r17.a()
            r2.a(r1)
            goto L_0x01c9
        L_0x00ca:
            boolean r7 = r2 instanceof j4.c
            if (r7 != 0) goto L_0x0108
            f4.h r3 = r17.b()
            f4.d r3 = r3.o()
            j4.b r3 = r3.l()
            if (r3 == 0) goto L_0x00ff
            if (r14 == 0) goto L_0x00ff
            int r3 = r14.getLevel()
            if (r3 > r12) goto L_0x00ff
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r11)
            r3.append(r15)
            r3.append(r10)
            r3.append(r2)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            r14.a(r13, r12, r3, r8)
        L_0x00ff:
            android.graphics.drawable.Drawable r1 = r17.a()
            r2.a(r1)
            goto L_0x01c9
        L_0x0108:
            f4.h r7 = r17.b()
            r6.j(r7)
            r7 = r2
            j4.c r7 = (j4.c) r7
            r3.f10927t = r0
            r3.f10928u = r1
            r3.f10929v = r0
            r3.f10930w = r5
            r3.f10931x = r2
            r3.f10932y = r2
            r3.f10933z = r1
            r3.A = r6
            r3.B = r14
            r3.C = r15
            r2 = 1
            r3.f10925r = r2
            java.lang.Object r2 = r15.a(r7, r1, r3)
            if (r2 != r4) goto L_0x0130
            return r4
        L_0x0130:
            f4.h r1 = r1.b()
            r6.n(r1)
            goto L_0x01c9
        L_0x0139:
            r0.m(r5)
            h4.a r2 = r16.d()
            v3.c r7 = r0.f10912c
            k4.k r14 = r0.f10913d
            f4.h r15 = r17.b()
            j4.b r15 = r15.I()
            j4.b r6 = j4.b.f11754a
            if (r15 != r6) goto L_0x0158
            android.graphics.drawable.Drawable r1 = r17.a()
            r2.a(r1)
            goto L_0x0194
        L_0x0158:
            boolean r6 = r2 instanceof j4.c
            if (r6 != 0) goto L_0x0196
            f4.h r3 = r17.b()
            f4.d r3 = r3.o()
            j4.b r3 = r3.l()
            if (r3 == 0) goto L_0x018d
            if (r14 == 0) goto L_0x018d
            int r3 = r14.getLevel()
            if (r3 > r12) goto L_0x018d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r11)
            r3.append(r15)
            r3.append(r10)
            r3.append(r2)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            r14.a(r13, r12, r3, r8)
        L_0x018d:
            android.graphics.drawable.Drawable r1 = r17.a()
            r2.a(r1)
        L_0x0194:
            r6 = r0
            goto L_0x01c6
        L_0x0196:
            f4.h r6 = r17.b()
            r7.j(r6)
            r6 = r2
            j4.c r6 = (j4.c) r6
            r3.f10927t = r0
            r3.f10928u = r1
            r3.f10929v = r0
            r3.f10930w = r5
            r3.f10931x = r2
            r3.f10932y = r2
            r3.f10933z = r1
            r3.A = r7
            r3.B = r14
            r3.C = r15
            r2 = 2
            r3.f10925r = r2
            java.lang.Object r2 = r15.a(r6, r1, r3)
            if (r2 != r4) goto L_0x01be
            return r4
        L_0x01be:
            r6 = r0
        L_0x01bf:
            f4.h r1 = r1.b()
            r7.n(r1)
        L_0x01c6:
            r6.k(r5)
        L_0x01c9:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d4.n.f(f4.m, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    /* renamed from: l */
    public h4.a<?> d() {
        return this.f10910a;
    }
}
