package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.h;
import androidx.core.view.n0;
import c0.j;
import java.lang.ref.WeakReference;
import java.util.Locale;

class u0 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f1497a;

    /* renamed from: b  reason: collision with root package name */
    private g2 f1498b;

    /* renamed from: c  reason: collision with root package name */
    private g2 f1499c;

    /* renamed from: d  reason: collision with root package name */
    private g2 f1500d;

    /* renamed from: e  reason: collision with root package name */
    private g2 f1501e;

    /* renamed from: f  reason: collision with root package name */
    private g2 f1502f;

    /* renamed from: g  reason: collision with root package name */
    private g2 f1503g;

    /* renamed from: h  reason: collision with root package name */
    private g2 f1504h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private final b1 f1505i;

    /* renamed from: j  reason: collision with root package name */
    private int f1506j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f1507k = -1;

    /* renamed from: l  reason: collision with root package name */
    private Typeface f1508l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1509m;

    class a extends h.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f1510a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f1511b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WeakReference f1512c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f1510a = i10;
            this.f1511b = i11;
            this.f1512c = weakReference;
        }

        public void onFontRetrievalFailed(int i10) {
        }

        public void onFontRetrieved(@NonNull Typeface typeface) {
            int i10;
            boolean z10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f1510a) != -1) {
                if ((this.f1511b & 2) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                typeface = g.a(typeface, i10, z10);
            }
            u0.this.n(this.f1512c, typeface);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f1514a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Typeface f1515b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f1516c;

        b(TextView textView, Typeface typeface, int i10) {
            this.f1514a = textView;
            this.f1515b = typeface;
            this.f1516c = i10;
        }

        public void run() {
            this.f1514a.setTypeface(this.f1515b, this.f1516c);
        }
    }

    @RequiresApi
    static class c {
        static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    @RequiresApi
    static class d {
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    @RequiresApi
    static class e {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    @RequiresApi
    static class f {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    @RequiresApi
    static class g {
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    u0(@NonNull TextView textView) {
        this.f1497a = textView;
        this.f1505i = new b1(textView);
    }

    private void B(int i10, float f10) {
        this.f1505i.t(i10, f10);
    }

    private void C(Context context, i2 i2Var) {
        String o10;
        boolean z10;
        boolean z11;
        this.f1506j = i2Var.k(j.f8372d3, this.f1506j);
        int i10 = Build.VERSION.SDK_INT;
        boolean z12 = false;
        if (i10 >= 28) {
            int k10 = i2Var.k(j.f8397i3, -1);
            this.f1507k = k10;
            if (k10 != -1) {
                this.f1506j = (this.f1506j & 2) | 0;
            }
        }
        int i11 = j.f8392h3;
        if (i2Var.s(i11) || i2Var.s(j.f8402j3)) {
            this.f1508l = null;
            int i12 = j.f8402j3;
            if (i2Var.s(i12)) {
                i11 = i12;
            }
            int i13 = this.f1507k;
            int i14 = this.f1506j;
            if (!context.isRestricted()) {
                try {
                    Typeface j10 = i2Var.j(i11, this.f1506j, new a(i13, i14, new WeakReference(this.f1497a)));
                    if (j10 != null) {
                        if (i10 < 28 || this.f1507k == -1) {
                            this.f1508l = j10;
                        } else {
                            Typeface create = Typeface.create(j10, 0);
                            int i15 = this.f1507k;
                            if ((this.f1506j & 2) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            this.f1508l = g.a(create, i15, z11);
                        }
                    }
                    if (this.f1508l == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    this.f1509m = z10;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f1508l == null && (o10 = i2Var.o(i11)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f1507k == -1) {
                    this.f1508l = Typeface.create(o10, this.f1506j);
                    return;
                }
                Typeface create2 = Typeface.create(o10, 0);
                int i16 = this.f1507k;
                if ((this.f1506j & 2) != 0) {
                    z12 = true;
                }
                this.f1508l = g.a(create2, i16, z12);
                return;
            }
            return;
        }
        int i17 = j.f8367c3;
        if (i2Var.s(i17)) {
            this.f1509m = false;
            int k11 = i2Var.k(i17, 1);
            if (k11 == 1) {
                this.f1508l = Typeface.SANS_SERIF;
            } else if (k11 == 2) {
                this.f1508l = Typeface.SERIF;
            } else if (k11 == 3) {
                this.f1508l = Typeface.MONOSPACE;
            }
        }
    }

    private void a(Drawable drawable, g2 g2Var) {
        if (drawable != null && g2Var != null) {
            j.i(drawable, g2Var, this.f1497a.getDrawableState());
        }
    }

    private static g2 d(Context context, j jVar, int i10) {
        ColorStateList f10 = jVar.f(context, i10);
        if (f10 == null) {
            return null;
        }
        g2 g2Var = new g2();
        g2Var.f1297d = true;
        g2Var.f1294a = f10;
        return g2Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] a10 = c.a(this.f1497a);
            TextView textView = this.f1497a;
            if (drawable5 == null) {
                drawable5 = a10[0];
            }
            if (drawable2 == null) {
                drawable2 = a10[1];
            }
            if (drawable6 == null) {
                drawable6 = a10[2];
            }
            if (drawable4 == null) {
                drawable4 = a10[3];
            }
            c.b(textView, drawable5, drawable2, drawable6, drawable4);
        } else if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
            Drawable[] a11 = c.a(this.f1497a);
            Drawable drawable7 = a11[0];
            if (drawable7 == null && a11[2] == null) {
                Drawable[] compoundDrawables = this.f1497a.getCompoundDrawables();
                TextView textView2 = this.f1497a;
                if (drawable == null) {
                    drawable = compoundDrawables[0];
                }
                if (drawable2 == null) {
                    drawable2 = compoundDrawables[1];
                }
                if (drawable3 == null) {
                    drawable3 = compoundDrawables[2];
                }
                if (drawable4 == null) {
                    drawable4 = compoundDrawables[3];
                }
                textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                return;
            }
            TextView textView3 = this.f1497a;
            if (drawable2 == null) {
                drawable2 = a11[1];
            }
            Drawable drawable8 = a11[2];
            if (drawable4 == null) {
                drawable4 = a11[3];
            }
            c.b(textView3, drawable7, drawable2, drawable8, drawable4);
        }
    }

    private void z() {
        g2 g2Var = this.f1504h;
        this.f1498b = g2Var;
        this.f1499c = g2Var;
        this.f1500d = g2Var;
        this.f1501e = g2Var;
        this.f1502f = g2Var;
        this.f1503g = g2Var;
    }

    /* access modifiers changed from: package-private */
    public void A(int i10, float f10) {
        if (!u2.f1519b && !l()) {
            B(i10, f10);
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (!(this.f1498b == null && this.f1499c == null && this.f1500d == null && this.f1501e == null)) {
            Drawable[] compoundDrawables = this.f1497a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1498b);
            a(compoundDrawables[1], this.f1499c);
            a(compoundDrawables[2], this.f1500d);
            a(compoundDrawables[3], this.f1501e);
        }
        if (this.f1502f != null || this.f1503g != null) {
            Drawable[] a10 = c.a(this.f1497a);
            a(a10[0], this.f1502f);
            a(a10[2], this.f1503g);
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        this.f1505i.a();
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f1505i.f();
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f1505i.g();
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return this.f1505i.h();
    }

    /* access modifiers changed from: package-private */
    public int[] h() {
        return this.f1505i.i();
    }

    /* access modifiers changed from: package-private */
    public int i() {
        return this.f1505i.j();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList j() {
        g2 g2Var = this.f1504h;
        if (g2Var != null) {
            return g2Var.f1294a;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public PorterDuff.Mode k() {
        g2 g2Var = this.f1504h;
        if (g2Var != null) {
            return g2Var.f1295b;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean l() {
        return this.f1505i.n();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0221  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x025e  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0264  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0273  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x027c  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0282  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x028b  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x02a9  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x02af  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x02c3  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x02d4  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x02e4  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x02fc  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x0303  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x030a  */
    /* JADX WARNING: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01ba  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01ca  */
    @android.annotation.SuppressLint({"NewApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m(@androidx.annotation.Nullable android.util.AttributeSet r24, int r25) {
        /*
            r23 = this;
            r7 = r23
            r8 = r24
            r9 = r25
            android.widget.TextView r0 = r7.f1497a
            android.content.Context r10 = r0.getContext()
            androidx.appcompat.widget.j r11 = androidx.appcompat.widget.j.b()
            int[] r2 = c0.j.Y
            r12 = 0
            androidx.appcompat.widget.i2 r13 = androidx.appcompat.widget.i2.v(r10, r8, r2, r9, r12)
            android.widget.TextView r0 = r7.f1497a
            android.content.Context r1 = r0.getContext()
            android.content.res.TypedArray r4 = r13.r()
            r6 = 0
            r3 = r24
            r5 = r25
            androidx.core.view.n0.t0(r0, r1, r2, r3, r4, r5, r6)
            int r0 = c0.j.Z
            r14 = -1
            int r0 = r13.n(r0, r14)
            int r1 = c0.j.f8364c0
            boolean r2 = r13.s(r1)
            if (r2 == 0) goto L_0x0042
            int r1 = r13.n(r1, r12)
            androidx.appcompat.widget.g2 r1 = d(r10, r11, r1)
            r7.f1498b = r1
        L_0x0042:
            int r1 = c0.j.f8352a0
            boolean r2 = r13.s(r1)
            if (r2 == 0) goto L_0x0054
            int r1 = r13.n(r1, r12)
            androidx.appcompat.widget.g2 r1 = d(r10, r11, r1)
            r7.f1499c = r1
        L_0x0054:
            int r1 = c0.j.f8369d0
            boolean r2 = r13.s(r1)
            if (r2 == 0) goto L_0x0066
            int r1 = r13.n(r1, r12)
            androidx.appcompat.widget.g2 r1 = d(r10, r11, r1)
            r7.f1500d = r1
        L_0x0066:
            int r1 = c0.j.f8358b0
            boolean r2 = r13.s(r1)
            if (r2 == 0) goto L_0x0078
            int r1 = r13.n(r1, r12)
            androidx.appcompat.widget.g2 r1 = d(r10, r11, r1)
            r7.f1501e = r1
        L_0x0078:
            int r1 = android.os.Build.VERSION.SDK_INT
            int r2 = c0.j.f8374e0
            boolean r3 = r13.s(r2)
            if (r3 == 0) goto L_0x008c
            int r2 = r13.n(r2, r12)
            androidx.appcompat.widget.g2 r2 = d(r10, r11, r2)
            r7.f1502f = r2
        L_0x008c:
            int r2 = c0.j.f8379f0
            boolean r3 = r13.s(r2)
            if (r3 == 0) goto L_0x009e
            int r2 = r13.n(r2, r12)
            androidx.appcompat.widget.g2 r2 = d(r10, r11, r2)
            r7.f1503g = r2
        L_0x009e:
            r13.w()
            android.widget.TextView r2 = r7.f1497a
            android.text.method.TransformationMethod r2 = r2.getTransformationMethod()
            boolean r2 = r2 instanceof android.text.method.PasswordTransformationMethod
            r3 = 26
            r5 = 23
            if (r0 == r14) goto L_0x011a
            int[] r6 = c0.j.f8355a3
            androidx.appcompat.widget.i2 r0 = androidx.appcompat.widget.i2.t(r10, r0, r6)
            if (r2 != 0) goto L_0x00c5
            int r6 = c0.j.f8412l3
            boolean r15 = r0.s(r6)
            if (r15 == 0) goto L_0x00c5
            boolean r6 = r0.a(r6, r12)
            r15 = 1
            goto L_0x00c7
        L_0x00c5:
            r6 = 0
            r15 = 0
        L_0x00c7:
            r7.C(r10, r0)
            if (r1 >= r5) goto L_0x00f5
            int r4 = c0.j.f8377e3
            boolean r17 = r0.s(r4)
            if (r17 == 0) goto L_0x00d9
            android.content.res.ColorStateList r4 = r0.c(r4)
            goto L_0x00da
        L_0x00d9:
            r4 = 0
        L_0x00da:
            int r13 = c0.j.f8382f3
            boolean r18 = r0.s(r13)
            if (r18 == 0) goto L_0x00e7
            android.content.res.ColorStateList r13 = r0.c(r13)
            goto L_0x00e8
        L_0x00e7:
            r13 = 0
        L_0x00e8:
            int r14 = c0.j.f8387g3
            boolean r19 = r0.s(r14)
            if (r19 == 0) goto L_0x00f7
            android.content.res.ColorStateList r14 = r0.c(r14)
            goto L_0x00f8
        L_0x00f5:
            r4 = 0
            r13 = 0
        L_0x00f7:
            r14 = 0
        L_0x00f8:
            int r5 = c0.j.f8417m3
            boolean r20 = r0.s(r5)
            if (r20 == 0) goto L_0x0105
            java.lang.String r5 = r0.o(r5)
            goto L_0x0106
        L_0x0105:
            r5 = 0
        L_0x0106:
            if (r1 < r3) goto L_0x0115
            int r3 = c0.j.f8407k3
            boolean r21 = r0.s(r3)
            if (r21 == 0) goto L_0x0115
            java.lang.String r3 = r0.o(r3)
            goto L_0x0116
        L_0x0115:
            r3 = 0
        L_0x0116:
            r0.w()
            goto L_0x0121
        L_0x011a:
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r13 = 0
            r14 = 0
            r15 = 0
        L_0x0121:
            int[] r0 = c0.j.f8355a3
            androidx.appcompat.widget.i2 r0 = androidx.appcompat.widget.i2.v(r10, r8, r0, r9, r12)
            if (r2 != 0) goto L_0x013c
            int r12 = c0.j.f8412l3
            boolean r22 = r0.s(r12)
            if (r22 == 0) goto L_0x013c
            r22 = r3
            r3 = 0
            boolean r6 = r0.a(r12, r3)
            r3 = 23
            r15 = 1
            goto L_0x0140
        L_0x013c:
            r22 = r3
            r3 = 23
        L_0x0140:
            if (r1 >= r3) goto L_0x0166
            int r3 = c0.j.f8377e3
            boolean r12 = r0.s(r3)
            if (r12 == 0) goto L_0x014e
            android.content.res.ColorStateList r4 = r0.c(r3)
        L_0x014e:
            int r3 = c0.j.f8382f3
            boolean r12 = r0.s(r3)
            if (r12 == 0) goto L_0x015a
            android.content.res.ColorStateList r13 = r0.c(r3)
        L_0x015a:
            int r3 = c0.j.f8387g3
            boolean r12 = r0.s(r3)
            if (r12 == 0) goto L_0x0166
            android.content.res.ColorStateList r14 = r0.c(r3)
        L_0x0166:
            int r3 = c0.j.f8417m3
            boolean r12 = r0.s(r3)
            if (r12 == 0) goto L_0x0172
            java.lang.String r5 = r0.o(r3)
        L_0x0172:
            r3 = 26
            if (r1 < r3) goto L_0x0183
            int r3 = c0.j.f8407k3
            boolean r12 = r0.s(r3)
            if (r12 == 0) goto L_0x0183
            java.lang.String r3 = r0.o(r3)
            goto L_0x0185
        L_0x0183:
            r3 = r22
        L_0x0185:
            r12 = 28
            if (r1 < r12) goto L_0x01a2
            int r12 = c0.j.f8361b3
            boolean r16 = r0.s(r12)
            if (r16 == 0) goto L_0x01a2
            r16 = r11
            r11 = -1
            int r12 = r0.f(r12, r11)
            if (r12 != 0) goto L_0x01a4
            android.widget.TextView r11 = r7.f1497a
            r12 = 0
            r8 = 0
            r11.setTextSize(r8, r12)
            goto L_0x01a4
        L_0x01a2:
            r16 = r11
        L_0x01a4:
            r7.C(r10, r0)
            r0.w()
            if (r4 == 0) goto L_0x01b1
            android.widget.TextView r0 = r7.f1497a
            r0.setTextColor(r4)
        L_0x01b1:
            if (r13 == 0) goto L_0x01b8
            android.widget.TextView r0 = r7.f1497a
            r0.setHintTextColor(r13)
        L_0x01b8:
            if (r14 == 0) goto L_0x01bf
            android.widget.TextView r0 = r7.f1497a
            r0.setLinkTextColor(r14)
        L_0x01bf:
            if (r2 != 0) goto L_0x01c6
            if (r15 == 0) goto L_0x01c6
            r7.s(r6)
        L_0x01c6:
            android.graphics.Typeface r0 = r7.f1508l
            if (r0 == 0) goto L_0x01dc
            int r2 = r7.f1507k
            r4 = -1
            if (r2 != r4) goto L_0x01d7
            android.widget.TextView r2 = r7.f1497a
            int r4 = r7.f1506j
            r2.setTypeface(r0, r4)
            goto L_0x01dc
        L_0x01d7:
            android.widget.TextView r2 = r7.f1497a
            r2.setTypeface(r0)
        L_0x01dc:
            if (r3 == 0) goto L_0x01e3
            android.widget.TextView r0 = r7.f1497a
            androidx.appcompat.widget.u0.f.d(r0, r3)
        L_0x01e3:
            if (r5 == 0) goto L_0x0205
            r0 = 24
            if (r1 < r0) goto L_0x01f3
            android.widget.TextView r0 = r7.f1497a
            android.os.LocaleList r1 = androidx.appcompat.widget.u0.e.a(r5)
            androidx.appcompat.widget.u0.e.b(r0, r1)
            goto L_0x0205
        L_0x01f3:
            java.lang.String r0 = ","
            java.lang.String[] r0 = r5.split(r0)
            r1 = 0
            r0 = r0[r1]
            android.widget.TextView r1 = r7.f1497a
            java.util.Locale r0 = androidx.appcompat.widget.u0.d.a(r0)
            androidx.appcompat.widget.u0.c.c(r1, r0)
        L_0x0205:
            androidx.appcompat.widget.b1 r0 = r7.f1505i
            r1 = r24
            r0.o(r1, r9)
            boolean r0 = androidx.appcompat.widget.u2.f1519b
            if (r0 == 0) goto L_0x024d
            androidx.appcompat.widget.b1 r0 = r7.f1505i
            int r0 = r0.j()
            if (r0 == 0) goto L_0x024d
            androidx.appcompat.widget.b1 r0 = r7.f1505i
            int[] r0 = r0.i()
            int r2 = r0.length
            if (r2 <= 0) goto L_0x024d
            android.widget.TextView r2 = r7.f1497a
            int r2 = androidx.appcompat.widget.u0.f.a(r2)
            float r2 = (float) r2
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x0247
            android.widget.TextView r0 = r7.f1497a
            androidx.appcompat.widget.b1 r2 = r7.f1505i
            int r2 = r2.g()
            androidx.appcompat.widget.b1 r3 = r7.f1505i
            int r3 = r3.f()
            androidx.appcompat.widget.b1 r4 = r7.f1505i
            int r4 = r4.h()
            r5 = 0
            androidx.appcompat.widget.u0.f.b(r0, r2, r3, r4, r5)
            goto L_0x024d
        L_0x0247:
            r5 = 0
            android.widget.TextView r2 = r7.f1497a
            androidx.appcompat.widget.u0.f.c(r2, r0, r5)
        L_0x024d:
            int[] r0 = c0.j.f8384g0
            androidx.appcompat.widget.i2 r8 = androidx.appcompat.widget.i2.u(r10, r1, r0)
            int r0 = c0.j.f8424o0
            r1 = -1
            int r0 = r8.n(r0, r1)
            r2 = r16
            if (r0 == r1) goto L_0x0264
            android.graphics.drawable.Drawable r0 = r2.c(r10, r0)
            r3 = r0
            goto L_0x0265
        L_0x0264:
            r3 = 0
        L_0x0265:
            int r0 = c0.j.f8449t0
            int r0 = r8.n(r0, r1)
            if (r0 == r1) goto L_0x0273
            android.graphics.drawable.Drawable r0 = r2.c(r10, r0)
            r4 = r0
            goto L_0x0274
        L_0x0273:
            r4 = 0
        L_0x0274:
            int r0 = c0.j.f8429p0
            int r0 = r8.n(r0, r1)
            if (r0 == r1) goto L_0x0282
            android.graphics.drawable.Drawable r0 = r2.c(r10, r0)
            r5 = r0
            goto L_0x0283
        L_0x0282:
            r5 = 0
        L_0x0283:
            int r0 = c0.j.f8414m0
            int r0 = r8.n(r0, r1)
            if (r0 == r1) goto L_0x0291
            android.graphics.drawable.Drawable r0 = r2.c(r10, r0)
            r6 = r0
            goto L_0x0292
        L_0x0291:
            r6 = 0
        L_0x0292:
            int r0 = c0.j.f8434q0
            int r0 = r8.n(r0, r1)
            if (r0 == r1) goto L_0x02a0
            android.graphics.drawable.Drawable r0 = r2.c(r10, r0)
            r9 = r0
            goto L_0x02a1
        L_0x02a0:
            r9 = 0
        L_0x02a1:
            int r0 = c0.j.f8419n0
            int r0 = r8.n(r0, r1)
            if (r0 == r1) goto L_0x02af
            android.graphics.drawable.Drawable r0 = r2.c(r10, r0)
            r10 = r0
            goto L_0x02b0
        L_0x02af:
            r10 = 0
        L_0x02b0:
            r0 = r23
            r1 = r3
            r2 = r4
            r3 = r5
            r4 = r6
            r5 = r9
            r6 = r10
            r0.y(r1, r2, r3, r4, r5, r6)
            int r0 = c0.j.f8439r0
            boolean r1 = r8.s(r0)
            if (r1 == 0) goto L_0x02cc
            android.content.res.ColorStateList r0 = r8.c(r0)
            android.widget.TextView r1 = r7.f1497a
            androidx.core.widget.t.i(r1, r0)
        L_0x02cc:
            int r0 = c0.j.f8444s0
            boolean r1 = r8.s(r0)
            if (r1 == 0) goto L_0x02e4
            r1 = -1
            int r0 = r8.k(r0, r1)
            r2 = 0
            android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.j1.e(r0, r2)
            android.widget.TextView r2 = r7.f1497a
            androidx.core.widget.t.j(r2, r0)
            goto L_0x02e5
        L_0x02e4:
            r1 = -1
        L_0x02e5:
            int r0 = c0.j.f8459v0
            int r0 = r8.f(r0, r1)
            int r2 = c0.j.f8464w0
            int r2 = r8.f(r2, r1)
            int r3 = c0.j.f8469x0
            int r3 = r8.f(r3, r1)
            r8.w()
            if (r0 == r1) goto L_0x0301
            android.widget.TextView r4 = r7.f1497a
            androidx.core.widget.t.l(r4, r0)
        L_0x0301:
            if (r2 == r1) goto L_0x0308
            android.widget.TextView r0 = r7.f1497a
            androidx.core.widget.t.m(r0, r2)
        L_0x0308:
            if (r3 == r1) goto L_0x030f
            android.widget.TextView r0 = r7.f1497a
            androidx.core.widget.t.n(r0, r3)
        L_0x030f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.u0.m(android.util.AttributeSet, int):void");
    }

    /* access modifiers changed from: package-private */
    public void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1509m) {
            this.f1508l = typeface;
            TextView textView = weakReference.get();
            if (textView == null) {
                return;
            }
            if (n0.Y(textView)) {
                textView.post(new b(textView, typeface, this.f1506j));
            } else {
                textView.setTypeface(typeface, this.f1506j);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (!u2.f1519b) {
            c();
        }
    }

    /* access modifiers changed from: package-private */
    public void p() {
        b();
    }

    /* access modifiers changed from: package-private */
    public void q(Context context, int i10) {
        String o10;
        ColorStateList c10;
        ColorStateList c11;
        ColorStateList c12;
        i2 t10 = i2.t(context, i10, j.f8355a3);
        int i11 = j.f8412l3;
        if (t10.s(i11)) {
            s(t10.a(i11, false));
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 23) {
            int i13 = j.f8377e3;
            if (t10.s(i13) && (c12 = t10.c(i13)) != null) {
                this.f1497a.setTextColor(c12);
            }
            int i14 = j.f8387g3;
            if (t10.s(i14) && (c11 = t10.c(i14)) != null) {
                this.f1497a.setLinkTextColor(c11);
            }
            int i15 = j.f8382f3;
            if (t10.s(i15) && (c10 = t10.c(i15)) != null) {
                this.f1497a.setHintTextColor(c10);
            }
        }
        int i16 = j.f8361b3;
        if (t10.s(i16) && t10.f(i16, -1) == 0) {
            this.f1497a.setTextSize(0, 0.0f);
        }
        C(context, t10);
        if (i12 >= 26) {
            int i17 = j.f8407k3;
            if (t10.s(i17) && (o10 = t10.o(i17)) != null) {
                f.d(this.f1497a, o10);
            }
        }
        t10.w();
        Typeface typeface = this.f1508l;
        if (typeface != null) {
            this.f1497a.setTypeface(typeface, this.f1506j);
        }
    }

    /* access modifiers changed from: package-private */
    public void r(@NonNull TextView textView, @Nullable InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT < 30 && inputConnection != null) {
            w1.b.f(editorInfo, textView.getText());
        }
    }

    /* access modifiers changed from: package-private */
    public void s(boolean z10) {
        this.f1497a.setAllCaps(z10);
    }

    /* access modifiers changed from: package-private */
    public void t(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        this.f1505i.p(i10, i11, i12, i13);
    }

    /* access modifiers changed from: package-private */
    public void u(@NonNull int[] iArr, int i10) throws IllegalArgumentException {
        this.f1505i.q(iArr, i10);
    }

    /* access modifiers changed from: package-private */
    public void v(int i10) {
        this.f1505i.r(i10);
    }

    /* access modifiers changed from: package-private */
    public void w(@Nullable ColorStateList colorStateList) {
        boolean z10;
        if (this.f1504h == null) {
            this.f1504h = new g2();
        }
        g2 g2Var = this.f1504h;
        g2Var.f1294a = colorStateList;
        if (colorStateList != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        g2Var.f1297d = z10;
        z();
    }

    /* access modifiers changed from: package-private */
    public void x(@Nullable PorterDuff.Mode mode) {
        boolean z10;
        if (this.f1504h == null) {
            this.f1504h = new g2();
        }
        g2 g2Var = this.f1504h;
        g2Var.f1295b = mode;
        if (mode != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        g2Var.f1296c = z10;
        z();
    }
}
