package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsets$Builder;
import android.view.WindowInsets$Type;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

public class x2 {
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public static final x2 f4850b;

    /* renamed from: a  reason: collision with root package name */
    private final l f4851a;

    @RequiresApi
    @SuppressLint({"SoonBlockedPrivateApi"})
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Field f4852a;

        /* renamed from: b  reason: collision with root package name */
        private static Field f4853b;

        /* renamed from: c  reason: collision with root package name */
        private static Field f4854c;

        /* renamed from: d  reason: collision with root package name */
        private static boolean f4855d = true;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f4852a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f4853b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f4854c = declaredField3;
                declaredField3.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e10.getMessage(), e10);
            }
        }

        @Nullable
        public static x2 a(@NonNull View view) {
            if (f4855d && view.isAttachedToWindow()) {
                try {
                    Object obj = f4852a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f4853b.get(obj);
                        Rect rect2 = (Rect) f4854c.get(obj);
                        if (!(rect == null || rect2 == null)) {
                            x2 a10 = new b().c(androidx.core.graphics.e.c(rect)).d(androidx.core.graphics.e.c(rect2)).a();
                            a10.t(a10);
                            a10.d(view.getRootView());
                            return a10;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
                }
            }
            return null;
        }
    }

    @RequiresApi
    private static class e extends d {
        e() {
        }

        /* access modifiers changed from: package-private */
        public void c(int i10, @NonNull androidx.core.graphics.e eVar) {
            WindowInsets$Builder unused = this.f4863c.setInsets(n.a(i10), eVar.e());
        }

        e(@NonNull x2 x2Var) {
            super(x2Var);
        }
    }

    private static class f {

        /* renamed from: a  reason: collision with root package name */
        private final x2 f4864a;

        /* renamed from: b  reason: collision with root package name */
        androidx.core.graphics.e[] f4865b;

        f() {
            this(new x2((x2) null));
        }

        /* access modifiers changed from: protected */
        public final void a() {
            androidx.core.graphics.e[] eVarArr = this.f4865b;
            if (eVarArr != null) {
                androidx.core.graphics.e eVar = eVarArr[m.b(1)];
                androidx.core.graphics.e eVar2 = this.f4865b[m.b(2)];
                if (eVar2 == null) {
                    eVar2 = this.f4864a.f(2);
                }
                if (eVar == null) {
                    eVar = this.f4864a.f(1);
                }
                g(androidx.core.graphics.e.a(eVar, eVar2));
                androidx.core.graphics.e eVar3 = this.f4865b[m.b(16)];
                if (eVar3 != null) {
                    f(eVar3);
                }
                androidx.core.graphics.e eVar4 = this.f4865b[m.b(32)];
                if (eVar4 != null) {
                    d(eVar4);
                }
                androidx.core.graphics.e eVar5 = this.f4865b[m.b(64)];
                if (eVar5 != null) {
                    h(eVar5);
                }
            }
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public x2 b() {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void c(int i10, @NonNull androidx.core.graphics.e eVar) {
            if (this.f4865b == null) {
                this.f4865b = new androidx.core.graphics.e[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f4865b[m.b(i11)] = eVar;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull androidx.core.graphics.e eVar) {
        }

        /* access modifiers changed from: package-private */
        public void e(@NonNull androidx.core.graphics.e eVar) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void f(@NonNull androidx.core.graphics.e eVar) {
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull androidx.core.graphics.e eVar) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void h(@NonNull androidx.core.graphics.e eVar) {
        }

        f(@NonNull x2 x2Var) {
            this.f4864a = x2Var;
        }
    }

    @RequiresApi
    private static class i extends h {
        i(@NonNull x2 x2Var, @NonNull WindowInsets windowInsets) {
            super(x2Var, windowInsets);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public x2 a() {
            return x2.w(this.f4871c.consumeDisplayCutout());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (!Objects.equals(this.f4871c, iVar.f4871c) || !Objects.equals(this.f4875g, iVar.f4875g)) {
                return false;
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public d f() {
            return d.e(this.f4871c.getDisplayCutout());
        }

        public int hashCode() {
            return this.f4871c.hashCode();
        }

        i(@NonNull x2 x2Var, @NonNull i iVar) {
            super(x2Var, (h) iVar);
        }
    }

    @RequiresApi
    private static class k extends j {
        @NonNull

        /* renamed from: q  reason: collision with root package name */
        static final x2 f4880q = x2.w(WindowInsets.CONSUMED);

        k(@NonNull x2 x2Var, @NonNull WindowInsets windowInsets) {
            super(x2Var, windowInsets);
        }

        /* access modifiers changed from: package-private */
        public final void d(@NonNull View view) {
        }

        @NonNull
        public androidx.core.graphics.e g(int i10) {
            return androidx.core.graphics.e.d(this.f4871c.getInsets(n.a(i10)));
        }

        k(@NonNull x2 x2Var, @NonNull k kVar) {
            super(x2Var, (j) kVar);
        }
    }

    private static class l {
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        static final x2 f4881b = new b().a().a().b().c();

        /* renamed from: a  reason: collision with root package name */
        final x2 f4882a;

        l(@NonNull x2 x2Var) {
            this.f4882a = x2Var;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public x2 a() {
            return this.f4882a;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public x2 b() {
            return this.f4882a;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public x2 c() {
            return this.f4882a;
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull View view) {
        }

        /* access modifiers changed from: package-private */
        public void e(@NonNull x2 x2Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            if (o() != lVar.o() || n() != lVar.n() || !androidx.core.util.c.a(k(), lVar.k()) || !androidx.core.util.c.a(i(), lVar.i()) || !androidx.core.util.c.a(f(), lVar.f())) {
                return false;
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public d f() {
            return null;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.core.graphics.e g(int i10) {
            return androidx.core.graphics.e.f4499e;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.core.graphics.e h() {
            return k();
        }

        public int hashCode() {
            return androidx.core.util.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.core.graphics.e i() {
            return androidx.core.graphics.e.f4499e;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.core.graphics.e j() {
            return k();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.core.graphics.e k() {
            return androidx.core.graphics.e.f4499e;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.core.graphics.e l() {
            return k();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public x2 m(int i10, int i11, int i12, int i13) {
            return f4881b;
        }

        /* access modifiers changed from: package-private */
        public boolean n() {
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean o() {
            return false;
        }

        public void p(androidx.core.graphics.e[] eVarArr) {
        }

        /* access modifiers changed from: package-private */
        public void q(@NonNull androidx.core.graphics.e eVar) {
        }

        /* access modifiers changed from: package-private */
        public void r(@Nullable x2 x2Var) {
        }

        public void s(androidx.core.graphics.e eVar) {
        }
    }

    public static final class m {
        public static int a() {
            return 8;
        }

        static int b(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        public static int c() {
            return 32;
        }

        public static int d() {
            return 2;
        }

        public static int e() {
            return 7;
        }
    }

    @RequiresApi
    private static final class n {
        static int a(int i10) {
            int i11;
            int i12 = 0;
            for (int i13 = 1; i13 <= 256; i13 <<= 1) {
                if ((i10 & i13) != 0) {
                    if (i13 == 1) {
                        i11 = WindowInsets$Type.statusBars();
                    } else if (i13 == 2) {
                        i11 = WindowInsets$Type.navigationBars();
                    } else if (i13 == 4) {
                        i11 = WindowInsets$Type.captionBar();
                    } else if (i13 == 8) {
                        i11 = WindowInsets$Type.ime();
                    } else if (i13 == 16) {
                        i11 = WindowInsets$Type.systemGestures();
                    } else if (i13 == 32) {
                        i11 = WindowInsets$Type.mandatorySystemGestures();
                    } else if (i13 == 64) {
                        i11 = WindowInsets$Type.tappableElement();
                    } else if (i13 == 128) {
                        i11 = WindowInsets$Type.displayCutout();
                    }
                    i12 |= i11;
                }
            }
            return i12;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f4850b = k.f4880q;
        } else {
            f4850b = l.f4881b;
        }
    }

    @RequiresApi
    private x2(@NonNull WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f4851a = new k(this, windowInsets);
        } else if (i10 >= 29) {
            this.f4851a = new j(this, windowInsets);
        } else if (i10 >= 28) {
            this.f4851a = new i(this, windowInsets);
        } else {
            this.f4851a = new h(this, windowInsets);
        }
    }

    static androidx.core.graphics.e o(@NonNull androidx.core.graphics.e eVar, int i10, int i11, int i12, int i13) {
        int max = Math.max(0, eVar.f4500a - i10);
        int max2 = Math.max(0, eVar.f4501b - i11);
        int max3 = Math.max(0, eVar.f4502c - i12);
        int max4 = Math.max(0, eVar.f4503d - i13);
        if (max == i10 && max2 == i11 && max3 == i12 && max4 == i13) {
            return eVar;
        }
        return androidx.core.graphics.e.b(max, max2, max3, max4);
    }

    @RequiresApi
    @NonNull
    public static x2 w(@NonNull WindowInsets windowInsets) {
        return x(windowInsets, (View) null);
    }

    @RequiresApi
    @NonNull
    public static x2 x(@NonNull WindowInsets windowInsets, @Nullable View view) {
        x2 x2Var = new x2((WindowInsets) androidx.core.util.i.g(windowInsets));
        if (view != null && n0.Y(view)) {
            x2Var.t(n0.M(view));
            x2Var.d(view.getRootView());
        }
        return x2Var;
    }

    @NonNull
    @Deprecated
    public x2 a() {
        return this.f4851a.a();
    }

    @NonNull
    @Deprecated
    public x2 b() {
        return this.f4851a.b();
    }

    @NonNull
    @Deprecated
    public x2 c() {
        return this.f4851a.c();
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull View view) {
        this.f4851a.d(view);
    }

    @Nullable
    public d e() {
        return this.f4851a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x2)) {
            return false;
        }
        return androidx.core.util.c.a(this.f4851a, ((x2) obj).f4851a);
    }

    @NonNull
    public androidx.core.graphics.e f(int i10) {
        return this.f4851a.g(i10);
    }

    @NonNull
    @Deprecated
    public androidx.core.graphics.e g() {
        return this.f4851a.i();
    }

    @NonNull
    @Deprecated
    public androidx.core.graphics.e h() {
        return this.f4851a.j();
    }

    public int hashCode() {
        l lVar = this.f4851a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f4851a.k().f4503d;
    }

    @Deprecated
    public int j() {
        return this.f4851a.k().f4500a;
    }

    @Deprecated
    public int k() {
        return this.f4851a.k().f4502c;
    }

    @Deprecated
    public int l() {
        return this.f4851a.k().f4501b;
    }

    @Deprecated
    public boolean m() {
        return !this.f4851a.k().equals(androidx.core.graphics.e.f4499e);
    }

    @NonNull
    public x2 n(int i10, int i11, int i12, int i13) {
        return this.f4851a.m(i10, i11, i12, i13);
    }

    public boolean p() {
        return this.f4851a.n();
    }

    @NonNull
    @Deprecated
    public x2 q(int i10, int i11, int i12, int i13) {
        return new b(this).d(androidx.core.graphics.e.b(i10, i11, i12, i13)).a();
    }

    /* access modifiers changed from: package-private */
    public void r(androidx.core.graphics.e[] eVarArr) {
        this.f4851a.p(eVarArr);
    }

    /* access modifiers changed from: package-private */
    public void s(@NonNull androidx.core.graphics.e eVar) {
        this.f4851a.q(eVar);
    }

    /* access modifiers changed from: package-private */
    public void t(@Nullable x2 x2Var) {
        this.f4851a.r(x2Var);
    }

    /* access modifiers changed from: package-private */
    public void u(@Nullable androidx.core.graphics.e eVar) {
        this.f4851a.s(eVar);
    }

    @RequiresApi
    @Nullable
    public WindowInsets v() {
        l lVar = this.f4851a;
        if (lVar instanceof g) {
            return ((g) lVar).f4871c;
        }
        return null;
    }

    @RequiresApi
    private static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        private static Field f4857e = null;

        /* renamed from: f  reason: collision with root package name */
        private static boolean f4858f = false;

        /* renamed from: g  reason: collision with root package name */
        private static Constructor<WindowInsets> f4859g = null;

        /* renamed from: h  reason: collision with root package name */
        private static boolean f4860h = false;

        /* renamed from: c  reason: collision with root package name */
        private WindowInsets f4861c;

        /* renamed from: d  reason: collision with root package name */
        private androidx.core.graphics.e f4862d;

        c() {
            this.f4861c = i();
        }

        @Nullable
        private static WindowInsets i() {
            if (!f4858f) {
                try {
                    f4857e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f4858f = true;
            }
            Field field = f4857e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get((Object) null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f4860h) {
                try {
                    f4859g = WindowInsets.class.getConstructor(new Class[]{Rect.class});
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f4860h = true;
            }
            Constructor<WindowInsets> constructor = f4859g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Object[]{new Rect()});
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public x2 b() {
            a();
            x2 w10 = x2.w(this.f4861c);
            w10.r(this.f4865b);
            w10.u(this.f4862d);
            return w10;
        }

        /* access modifiers changed from: package-private */
        public void e(@Nullable androidx.core.graphics.e eVar) {
            this.f4862d = eVar;
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull androidx.core.graphics.e eVar) {
            WindowInsets windowInsets = this.f4861c;
            if (windowInsets != null) {
                this.f4861c = windowInsets.replaceSystemWindowInsets(eVar.f4500a, eVar.f4501b, eVar.f4502c, eVar.f4503d);
            }
        }

        c(@NonNull x2 x2Var) {
            super(x2Var);
            this.f4861c = x2Var.v();
        }
    }

    @RequiresApi
    private static class d extends f {

        /* renamed from: c  reason: collision with root package name */
        final WindowInsets$Builder f4863c;

        d() {
            this.f4863c = new WindowInsets$Builder();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public x2 b() {
            a();
            x2 w10 = x2.w(this.f4863c.build());
            w10.r(this.f4865b);
            return w10;
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull androidx.core.graphics.e eVar) {
            this.f4863c.setMandatorySystemGestureInsets(eVar.e());
        }

        /* access modifiers changed from: package-private */
        public void e(@NonNull androidx.core.graphics.e eVar) {
            this.f4863c.setStableInsets(eVar.e());
        }

        /* access modifiers changed from: package-private */
        public void f(@NonNull androidx.core.graphics.e eVar) {
            this.f4863c.setSystemGestureInsets(eVar.e());
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull androidx.core.graphics.e eVar) {
            this.f4863c.setSystemWindowInsets(eVar.e());
        }

        /* access modifiers changed from: package-private */
        public void h(@NonNull androidx.core.graphics.e eVar) {
            this.f4863c.setTappableElementInsets(eVar.e());
        }

        d(@NonNull x2 x2Var) {
            super(x2Var);
            WindowInsets$Builder windowInsets$Builder;
            WindowInsets v10 = x2Var.v();
            if (v10 != null) {
                windowInsets$Builder = new WindowInsets$Builder(v10);
            } else {
                new WindowInsets$Builder
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0011: CONSTRUCTOR  (r0v1 ? I:android.view.WindowInsets$Builder) =  call: android.view.WindowInsets$Builder.<init>():void type: CONSTRUCTOR in method: androidx.core.view.x2.d.<init>(androidx.core.view.x2):void, dex: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                    	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:156)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                    	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                    	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.util.ArrayList.forEach(ArrayList.java:1259)
                    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                    	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:249)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:238)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.util.ArrayList.forEach(ArrayList.java:1259)
                    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v1 ?
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                    	... 51 more
                    */
                /*
                    this = this;
                    r1.<init>(r2)
                    android.view.WindowInsets r2 = r2.v()
                    if (r2 == 0) goto L_0x000f
                    android.view.WindowInsets$Builder r0 = new android.view.WindowInsets$Builder
                    r0.<init>(r2)
                    goto L_0x0014
                L_0x000f:
                    android.view.WindowInsets$Builder r0 = new android.view.WindowInsets$Builder
                    r0.<init>()
                L_0x0014:
                    r1.f4863c = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.x2.d.<init>(androidx.core.view.x2):void");
            }
        }

        @RequiresApi
        private static class h extends g {

            /* renamed from: m  reason: collision with root package name */
            private androidx.core.graphics.e f4876m = null;

            h(@NonNull x2 x2Var, @NonNull WindowInsets windowInsets) {
                super(x2Var, windowInsets);
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public x2 b() {
                return x2.w(this.f4871c.consumeStableInsets());
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public x2 c() {
                return x2.w(this.f4871c.consumeSystemWindowInsets());
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public final androidx.core.graphics.e i() {
                if (this.f4876m == null) {
                    this.f4876m = androidx.core.graphics.e.b(this.f4871c.getStableInsetLeft(), this.f4871c.getStableInsetTop(), this.f4871c.getStableInsetRight(), this.f4871c.getStableInsetBottom());
                }
                return this.f4876m;
            }

            /* access modifiers changed from: package-private */
            public boolean n() {
                return this.f4871c.isConsumed();
            }

            public void s(@Nullable androidx.core.graphics.e eVar) {
                this.f4876m = eVar;
            }

            h(@NonNull x2 x2Var, @NonNull h hVar) {
                super(x2Var, (g) hVar);
                this.f4876m = hVar.f4876m;
            }
        }

        @RequiresApi
        private static class g extends l {

            /* renamed from: h  reason: collision with root package name */
            private static boolean f4866h = false;

            /* renamed from: i  reason: collision with root package name */
            private static Method f4867i;

            /* renamed from: j  reason: collision with root package name */
            private static Class<?> f4868j;

            /* renamed from: k  reason: collision with root package name */
            private static Field f4869k;

            /* renamed from: l  reason: collision with root package name */
            private static Field f4870l;
            @NonNull

            /* renamed from: c  reason: collision with root package name */
            final WindowInsets f4871c;

            /* renamed from: d  reason: collision with root package name */
            private androidx.core.graphics.e[] f4872d;

            /* renamed from: e  reason: collision with root package name */
            private androidx.core.graphics.e f4873e;

            /* renamed from: f  reason: collision with root package name */
            private x2 f4874f;

            /* renamed from: g  reason: collision with root package name */
            androidx.core.graphics.e f4875g;

            g(@NonNull x2 x2Var, @NonNull WindowInsets windowInsets) {
                super(x2Var);
                this.f4873e = null;
                this.f4871c = windowInsets;
            }

            @SuppressLint({"WrongConstant"})
            @NonNull
            private androidx.core.graphics.e t(int i10, boolean z10) {
                androidx.core.graphics.e eVar = androidx.core.graphics.e.f4499e;
                for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                    if ((i10 & i11) != 0) {
                        eVar = androidx.core.graphics.e.a(eVar, u(i11, z10));
                    }
                }
                return eVar;
            }

            private androidx.core.graphics.e v() {
                x2 x2Var = this.f4874f;
                if (x2Var != null) {
                    return x2Var.g();
                }
                return androidx.core.graphics.e.f4499e;
            }

            @Nullable
            private androidx.core.graphics.e w(@NonNull View view) {
                if (Build.VERSION.SDK_INT < 30) {
                    if (!f4866h) {
                        x();
                    }
                    Method method = f4867i;
                    if (!(method == null || f4868j == null || f4869k == null)) {
                        try {
                            Object invoke = method.invoke(view, new Object[0]);
                            if (invoke == null) {
                                Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                                return null;
                            }
                            Rect rect = (Rect) f4869k.get(f4870l.get(invoke));
                            if (rect != null) {
                                return androidx.core.graphics.e.c(rect);
                            }
                            return null;
                        } catch (ReflectiveOperationException e10) {
                            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                        }
                    }
                    return null;
                }
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }

            @SuppressLint({"PrivateApi"})
            private static void x() {
                try {
                    f4867i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                    Class<?> cls = Class.forName("android.view.View$AttachInfo");
                    f4868j = cls;
                    f4869k = cls.getDeclaredField("mVisibleInsets");
                    f4870l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                    f4869k.setAccessible(true);
                    f4870l.setAccessible(true);
                } catch (ReflectiveOperationException e10) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                }
                f4866h = true;
            }

            /* access modifiers changed from: package-private */
            public void d(@NonNull View view) {
                androidx.core.graphics.e w10 = w(view);
                if (w10 == null) {
                    w10 = androidx.core.graphics.e.f4499e;
                }
                q(w10);
            }

            /* access modifiers changed from: package-private */
            public void e(@NonNull x2 x2Var) {
                x2Var.t(this.f4874f);
                x2Var.s(this.f4875g);
            }

            public boolean equals(Object obj) {
                if (!super.equals(obj)) {
                    return false;
                }
                return Objects.equals(this.f4875g, ((g) obj).f4875g);
            }

            @NonNull
            public androidx.core.graphics.e g(int i10) {
                return t(i10, false);
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public final androidx.core.graphics.e k() {
                if (this.f4873e == null) {
                    this.f4873e = androidx.core.graphics.e.b(this.f4871c.getSystemWindowInsetLeft(), this.f4871c.getSystemWindowInsetTop(), this.f4871c.getSystemWindowInsetRight(), this.f4871c.getSystemWindowInsetBottom());
                }
                return this.f4873e;
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public x2 m(int i10, int i11, int i12, int i13) {
                b bVar = new b(x2.w(this.f4871c));
                bVar.d(x2.o(k(), i10, i11, i12, i13));
                bVar.c(x2.o(i(), i10, i11, i12, i13));
                return bVar.a();
            }

            /* access modifiers changed from: package-private */
            public boolean o() {
                return this.f4871c.isRound();
            }

            public void p(androidx.core.graphics.e[] eVarArr) {
                this.f4872d = eVarArr;
            }

            /* access modifiers changed from: package-private */
            public void q(@NonNull androidx.core.graphics.e eVar) {
                this.f4875g = eVar;
            }

            /* access modifiers changed from: package-private */
            public void r(@Nullable x2 x2Var) {
                this.f4874f = x2Var;
            }

            /* access modifiers changed from: protected */
            @NonNull
            public androidx.core.graphics.e u(int i10, boolean z10) {
                int i11;
                d dVar;
                if (i10 != 1) {
                    androidx.core.graphics.e eVar = null;
                    if (i10 != 2) {
                        if (i10 == 8) {
                            androidx.core.graphics.e[] eVarArr = this.f4872d;
                            if (eVarArr != null) {
                                eVar = eVarArr[m.b(8)];
                            }
                            if (eVar != null) {
                                return eVar;
                            }
                            androidx.core.graphics.e k10 = k();
                            androidx.core.graphics.e v10 = v();
                            int i12 = k10.f4503d;
                            if (i12 > v10.f4503d) {
                                return androidx.core.graphics.e.b(0, 0, 0, i12);
                            }
                            androidx.core.graphics.e eVar2 = this.f4875g;
                            if (eVar2 == null || eVar2.equals(androidx.core.graphics.e.f4499e) || (i11 = this.f4875g.f4503d) <= v10.f4503d) {
                                return androidx.core.graphics.e.f4499e;
                            }
                            return androidx.core.graphics.e.b(0, 0, 0, i11);
                        } else if (i10 == 16) {
                            return j();
                        } else {
                            if (i10 == 32) {
                                return h();
                            }
                            if (i10 == 64) {
                                return l();
                            }
                            if (i10 != 128) {
                                return androidx.core.graphics.e.f4499e;
                            }
                            x2 x2Var = this.f4874f;
                            if (x2Var != null) {
                                dVar = x2Var.e();
                            } else {
                                dVar = f();
                            }
                            if (dVar != null) {
                                return androidx.core.graphics.e.b(dVar.b(), dVar.d(), dVar.c(), dVar.a());
                            }
                            return androidx.core.graphics.e.f4499e;
                        }
                    } else if (z10) {
                        androidx.core.graphics.e v11 = v();
                        androidx.core.graphics.e i13 = i();
                        return androidx.core.graphics.e.b(Math.max(v11.f4500a, i13.f4500a), 0, Math.max(v11.f4502c, i13.f4502c), Math.max(v11.f4503d, i13.f4503d));
                    } else {
                        androidx.core.graphics.e k11 = k();
                        x2 x2Var2 = this.f4874f;
                        if (x2Var2 != null) {
                            eVar = x2Var2.g();
                        }
                        int i14 = k11.f4503d;
                        if (eVar != null) {
                            i14 = Math.min(i14, eVar.f4503d);
                        }
                        return androidx.core.graphics.e.b(k11.f4500a, 0, k11.f4502c, i14);
                    }
                } else if (z10) {
                    return androidx.core.graphics.e.b(0, Math.max(v().f4501b, k().f4501b), 0, 0);
                } else {
                    return androidx.core.graphics.e.b(0, k().f4501b, 0, 0);
                }
            }

            g(@NonNull x2 x2Var, @NonNull g gVar) {
                this(x2Var, new WindowInsets(gVar.f4871c));
            }
        }

        @RequiresApi
        private static class j extends i {

            /* renamed from: n  reason: collision with root package name */
            private androidx.core.graphics.e f4877n = null;

            /* renamed from: o  reason: collision with root package name */
            private androidx.core.graphics.e f4878o = null;

            /* renamed from: p  reason: collision with root package name */
            private androidx.core.graphics.e f4879p = null;

            j(@NonNull x2 x2Var, @NonNull WindowInsets windowInsets) {
                super(x2Var, windowInsets);
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public androidx.core.graphics.e h() {
                if (this.f4878o == null) {
                    this.f4878o = androidx.core.graphics.e.d(this.f4871c.getMandatorySystemGestureInsets());
                }
                return this.f4878o;
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public androidx.core.graphics.e j() {
                if (this.f4877n == null) {
                    this.f4877n = androidx.core.graphics.e.d(this.f4871c.getSystemGestureInsets());
                }
                return this.f4877n;
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public androidx.core.graphics.e l() {
                if (this.f4879p == null) {
                    this.f4879p = androidx.core.graphics.e.d(this.f4871c.getTappableElementInsets());
                }
                return this.f4879p;
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public x2 m(int i10, int i11, int i12, int i13) {
                return x2.w(this.f4871c.inset(i10, i11, i12, i13));
            }

            public void s(@Nullable androidx.core.graphics.e eVar) {
            }

            j(@NonNull x2 x2Var, @NonNull j jVar) {
                super(x2Var, (i) jVar);
            }
        }

        public static final class b {

            /* renamed from: a  reason: collision with root package name */
            private final f f4856a;

            public b() {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30) {
                    this.f4856a = new e();
                } else if (i10 >= 29) {
                    this.f4856a = new d();
                } else {
                    this.f4856a = new c();
                }
            }

            @NonNull
            public x2 a() {
                return this.f4856a.b();
            }

            @NonNull
            public b b(int i10, @NonNull androidx.core.graphics.e eVar) {
                this.f4856a.c(i10, eVar);
                return this;
            }

            @NonNull
            @Deprecated
            public b c(@NonNull androidx.core.graphics.e eVar) {
                this.f4856a.e(eVar);
                return this;
            }

            @NonNull
            @Deprecated
            public b d(@NonNull androidx.core.graphics.e eVar) {
                this.f4856a.g(eVar);
                return this;
            }

            public b(@NonNull x2 x2Var) {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30) {
                    this.f4856a = new e(x2Var);
                } else if (i10 >= 29) {
                    this.f4856a = new d(x2Var);
                } else {
                    this.f4856a = new c(x2Var);
                }
            }
        }

        public x2(@Nullable x2 x2Var) {
            if (x2Var != null) {
                l lVar = x2Var.f4851a;
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30 && (lVar instanceof k)) {
                    this.f4851a = new k(this, (k) lVar);
                } else if (i10 >= 29 && (lVar instanceof j)) {
                    this.f4851a = new j(this, (j) lVar);
                } else if (i10 >= 28 && (lVar instanceof i)) {
                    this.f4851a = new i(this, (i) lVar);
                } else if (lVar instanceof h) {
                    this.f4851a = new h(this, (h) lVar);
                } else if (lVar instanceof g) {
                    this.f4851a = new g(this, (g) lVar);
                } else {
                    this.f4851a = new l(this);
                }
                lVar.e(this);
                return;
            }
            this.f4851a = new l(this);
        }
    }
