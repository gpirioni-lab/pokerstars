package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.p;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import com.google.android.gms.ads.AdError;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class d {
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f3736h = {0, 4, 8};

    /* renamed from: i  reason: collision with root package name */
    private static SparseIntArray f3737i = new SparseIntArray();

    /* renamed from: j  reason: collision with root package name */
    private static SparseIntArray f3738j = new SparseIntArray();

    /* renamed from: a  reason: collision with root package name */
    private boolean f3739a;

    /* renamed from: b  reason: collision with root package name */
    public String f3740b;

    /* renamed from: c  reason: collision with root package name */
    public String f3741c = "";

    /* renamed from: d  reason: collision with root package name */
    public int f3742d = 0;

    /* renamed from: e  reason: collision with root package name */
    private HashMap<String, a> f3743e = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    private boolean f3744f = true;

    /* renamed from: g  reason: collision with root package name */
    private HashMap<Integer, a> f3745g = new HashMap<>();

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f3746a;

        /* renamed from: b  reason: collision with root package name */
        String f3747b;

        /* renamed from: c  reason: collision with root package name */
        public final C0035d f3748c = new C0035d();

        /* renamed from: d  reason: collision with root package name */
        public final c f3749d = new c();

        /* renamed from: e  reason: collision with root package name */
        public final b f3750e = new b();

        /* renamed from: f  reason: collision with root package name */
        public final e f3751f = new e();

        /* renamed from: g  reason: collision with root package name */
        public HashMap<String, a> f3752g = new HashMap<>();

        /* renamed from: h  reason: collision with root package name */
        C0034a f3753h;

        /* renamed from: androidx.constraintlayout.widget.d$a$a  reason: collision with other inner class name */
        static class C0034a {

            /* renamed from: a  reason: collision with root package name */
            int[] f3754a = new int[10];

            /* renamed from: b  reason: collision with root package name */
            int[] f3755b = new int[10];

            /* renamed from: c  reason: collision with root package name */
            int f3756c = 0;

            /* renamed from: d  reason: collision with root package name */
            int[] f3757d = new int[10];

            /* renamed from: e  reason: collision with root package name */
            float[] f3758e = new float[10];

            /* renamed from: f  reason: collision with root package name */
            int f3759f = 0;

            /* renamed from: g  reason: collision with root package name */
            int[] f3760g = new int[5];

            /* renamed from: h  reason: collision with root package name */
            String[] f3761h = new String[5];

            /* renamed from: i  reason: collision with root package name */
            int f3762i = 0;

            /* renamed from: j  reason: collision with root package name */
            int[] f3763j = new int[4];

            /* renamed from: k  reason: collision with root package name */
            boolean[] f3764k = new boolean[4];

            /* renamed from: l  reason: collision with root package name */
            int f3765l = 0;

            C0034a() {
            }

            /* access modifiers changed from: package-private */
            public void a(int i10, float f10) {
                int i11 = this.f3759f;
                int[] iArr = this.f3757d;
                if (i11 >= iArr.length) {
                    this.f3757d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f3758e;
                    this.f3758e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f3757d;
                int i12 = this.f3759f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f3758e;
                this.f3759f = i12 + 1;
                fArr2[i12] = f10;
            }

            /* access modifiers changed from: package-private */
            public void b(int i10, int i11) {
                int i12 = this.f3756c;
                int[] iArr = this.f3754a;
                if (i12 >= iArr.length) {
                    this.f3754a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f3755b;
                    this.f3755b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f3754a;
                int i13 = this.f3756c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f3755b;
                this.f3756c = i13 + 1;
                iArr4[i13] = i11;
            }

            /* access modifiers changed from: package-private */
            public void c(int i10, String str) {
                int i11 = this.f3762i;
                int[] iArr = this.f3760g;
                if (i11 >= iArr.length) {
                    this.f3760g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f3761h;
                    this.f3761h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f3760g;
                int i12 = this.f3762i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f3761h;
                this.f3762i = i12 + 1;
                strArr2[i12] = str;
            }

            /* access modifiers changed from: package-private */
            public void d(int i10, boolean z10) {
                int i11 = this.f3765l;
                int[] iArr = this.f3763j;
                if (i11 >= iArr.length) {
                    this.f3763j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f3764k;
                    this.f3764k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f3763j;
                int i12 = this.f3765l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f3764k;
                this.f3765l = i12 + 1;
                zArr2[i12] = z10;
            }

            /* access modifiers changed from: package-private */
            public void e(a aVar) {
                for (int i10 = 0; i10 < this.f3756c; i10++) {
                    d.I(aVar, this.f3754a[i10], this.f3755b[i10]);
                }
                for (int i11 = 0; i11 < this.f3759f; i11++) {
                    d.H(aVar, this.f3757d[i11], this.f3758e[i11]);
                }
                for (int i12 = 0; i12 < this.f3762i; i12++) {
                    d.J(aVar, this.f3760g[i12], this.f3761h[i12]);
                }
                for (int i13 = 0; i13 < this.f3765l; i13++) {
                    d.K(aVar, this.f3763j[i13], this.f3764k[i13]);
                }
            }
        }

        /* access modifiers changed from: private */
        public void g(int i10, ConstraintLayout.b bVar) {
            this.f3746a = i10;
            b bVar2 = this.f3750e;
            bVar2.f3785j = bVar.f3651e;
            bVar2.f3787k = bVar.f3653f;
            bVar2.f3789l = bVar.f3655g;
            bVar2.f3791m = bVar.f3657h;
            bVar2.f3793n = bVar.f3659i;
            bVar2.f3795o = bVar.f3661j;
            bVar2.f3797p = bVar.f3663k;
            bVar2.f3799q = bVar.f3665l;
            bVar2.f3801r = bVar.f3667m;
            bVar2.f3802s = bVar.f3669n;
            bVar2.f3803t = bVar.f3671o;
            bVar2.f3804u = bVar.f3679s;
            bVar2.f3805v = bVar.f3681t;
            bVar2.f3806w = bVar.f3683u;
            bVar2.f3807x = bVar.f3685v;
            bVar2.f3808y = bVar.G;
            bVar2.f3809z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f3673p;
            bVar2.C = bVar.f3675q;
            bVar2.D = bVar.f3677r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f3781h = bVar.f3647c;
            bVar2.f3777f = bVar.f3643a;
            bVar2.f3779g = bVar.f3645b;
            bVar2.f3773d = bVar.width;
            bVar2.f3775e = bVar.height;
            bVar2.H = bVar.leftMargin;
            bVar2.I = bVar.rightMargin;
            bVar2.J = bVar.topMargin;
            bVar2.K = bVar.bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f3794n0 = bVar.f3644a0;
            bVar2.f3796o0 = bVar.f3646b0;
            bVar2.Z = bVar.P;
            bVar2.f3768a0 = bVar.Q;
            bVar2.f3770b0 = bVar.T;
            bVar2.f3772c0 = bVar.U;
            bVar2.f3774d0 = bVar.R;
            bVar2.f3776e0 = bVar.S;
            bVar2.f3778f0 = bVar.V;
            bVar2.f3780g0 = bVar.W;
            bVar2.f3792m0 = bVar.f3648c0;
            bVar2.P = bVar.f3689x;
            bVar2.R = bVar.f3691z;
            bVar2.O = bVar.f3687w;
            bVar2.Q = bVar.f3690y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f3800q0 = bVar.f3650d0;
            bVar2.L = bVar.getMarginEnd();
            this.f3750e.M = bVar.getMarginStart();
        }

        /* access modifiers changed from: private */
        public void h(int i10, e.a aVar) {
            g(i10, aVar);
            this.f3748c.f3828d = aVar.f3846x0;
            e eVar = this.f3751f;
            eVar.f3832b = aVar.A0;
            eVar.f3833c = aVar.B0;
            eVar.f3834d = aVar.C0;
            eVar.f3835e = aVar.D0;
            eVar.f3836f = aVar.E0;
            eVar.f3837g = aVar.F0;
            eVar.f3838h = aVar.G0;
            eVar.f3840j = aVar.H0;
            eVar.f3841k = aVar.I0;
            eVar.f3842l = aVar.J0;
            eVar.f3844n = aVar.f3848z0;
            eVar.f3843m = aVar.f3847y0;
        }

        /* access modifiers changed from: private */
        public void i(b bVar, int i10, e.a aVar) {
            h(i10, aVar);
            if (bVar instanceof Barrier) {
                b bVar2 = this.f3750e;
                bVar2.f3786j0 = 1;
                Barrier barrier = (Barrier) bVar;
                bVar2.f3782h0 = barrier.getType();
                this.f3750e.f3788k0 = barrier.getReferencedIds();
                this.f3750e.f3784i0 = barrier.getMargin();
            }
        }

        public void d(a aVar) {
            C0034a aVar2 = this.f3753h;
            if (aVar2 != null) {
                aVar2.e(aVar);
            }
        }

        public void e(ConstraintLayout.b bVar) {
            b bVar2 = this.f3750e;
            bVar.f3651e = bVar2.f3785j;
            bVar.f3653f = bVar2.f3787k;
            bVar.f3655g = bVar2.f3789l;
            bVar.f3657h = bVar2.f3791m;
            bVar.f3659i = bVar2.f3793n;
            bVar.f3661j = bVar2.f3795o;
            bVar.f3663k = bVar2.f3797p;
            bVar.f3665l = bVar2.f3799q;
            bVar.f3667m = bVar2.f3801r;
            bVar.f3669n = bVar2.f3802s;
            bVar.f3671o = bVar2.f3803t;
            bVar.f3679s = bVar2.f3804u;
            bVar.f3681t = bVar2.f3805v;
            bVar.f3683u = bVar2.f3806w;
            bVar.f3685v = bVar2.f3807x;
            bVar.leftMargin = bVar2.H;
            bVar.rightMargin = bVar2.I;
            bVar.topMargin = bVar2.J;
            bVar.bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f3689x = bVar2.P;
            bVar.f3691z = bVar2.R;
            bVar.G = bVar2.f3808y;
            bVar.H = bVar2.f3809z;
            bVar.f3673p = bVar2.B;
            bVar.f3675q = bVar2.C;
            bVar.f3677r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f3644a0 = bVar2.f3794n0;
            bVar.f3646b0 = bVar2.f3796o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f3768a0;
            bVar.T = bVar2.f3770b0;
            bVar.U = bVar2.f3772c0;
            bVar.R = bVar2.f3774d0;
            bVar.S = bVar2.f3776e0;
            bVar.V = bVar2.f3778f0;
            bVar.W = bVar2.f3780g0;
            bVar.Z = bVar2.G;
            bVar.f3647c = bVar2.f3781h;
            bVar.f3643a = bVar2.f3777f;
            bVar.f3645b = bVar2.f3779g;
            bVar.width = bVar2.f3773d;
            bVar.height = bVar2.f3775e;
            String str = bVar2.f3792m0;
            if (str != null) {
                bVar.f3648c0 = str;
            }
            bVar.f3650d0 = bVar2.f3800q0;
            bVar.setMarginStart(bVar2.M);
            bVar.setMarginEnd(this.f3750e.L);
            bVar.b();
        }

        /* renamed from: f */
        public a clone() {
            a aVar = new a();
            aVar.f3750e.a(this.f3750e);
            aVar.f3749d.a(this.f3749d);
            aVar.f3748c.a(this.f3748c);
            aVar.f3751f.a(this.f3751f);
            aVar.f3746a = this.f3746a;
            aVar.f3753h = this.f3753h;
            return aVar;
        }
    }

    public static class b {

        /* renamed from: r0  reason: collision with root package name */
        private static SparseIntArray f3766r0;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public int U = Integer.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* renamed from: a  reason: collision with root package name */
        public boolean f3767a = false;

        /* renamed from: a0  reason: collision with root package name */
        public int f3768a0 = 0;

        /* renamed from: b  reason: collision with root package name */
        public boolean f3769b = false;

        /* renamed from: b0  reason: collision with root package name */
        public int f3770b0 = 0;

        /* renamed from: c  reason: collision with root package name */
        public boolean f3771c = false;

        /* renamed from: c0  reason: collision with root package name */
        public int f3772c0 = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f3773d;

        /* renamed from: d0  reason: collision with root package name */
        public int f3774d0 = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f3775e;

        /* renamed from: e0  reason: collision with root package name */
        public int f3776e0 = 0;

        /* renamed from: f  reason: collision with root package name */
        public int f3777f = -1;

        /* renamed from: f0  reason: collision with root package name */
        public float f3778f0 = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        public int f3779g = -1;

        /* renamed from: g0  reason: collision with root package name */
        public float f3780g0 = 1.0f;

        /* renamed from: h  reason: collision with root package name */
        public float f3781h = -1.0f;

        /* renamed from: h0  reason: collision with root package name */
        public int f3782h0 = -1;

        /* renamed from: i  reason: collision with root package name */
        public boolean f3783i = true;

        /* renamed from: i0  reason: collision with root package name */
        public int f3784i0 = 0;

        /* renamed from: j  reason: collision with root package name */
        public int f3785j = -1;

        /* renamed from: j0  reason: collision with root package name */
        public int f3786j0 = -1;

        /* renamed from: k  reason: collision with root package name */
        public int f3787k = -1;

        /* renamed from: k0  reason: collision with root package name */
        public int[] f3788k0;

        /* renamed from: l  reason: collision with root package name */
        public int f3789l = -1;

        /* renamed from: l0  reason: collision with root package name */
        public String f3790l0;

        /* renamed from: m  reason: collision with root package name */
        public int f3791m = -1;

        /* renamed from: m0  reason: collision with root package name */
        public String f3792m0;

        /* renamed from: n  reason: collision with root package name */
        public int f3793n = -1;

        /* renamed from: n0  reason: collision with root package name */
        public boolean f3794n0 = false;

        /* renamed from: o  reason: collision with root package name */
        public int f3795o = -1;

        /* renamed from: o0  reason: collision with root package name */
        public boolean f3796o0 = false;

        /* renamed from: p  reason: collision with root package name */
        public int f3797p = -1;

        /* renamed from: p0  reason: collision with root package name */
        public boolean f3798p0 = true;

        /* renamed from: q  reason: collision with root package name */
        public int f3799q = -1;

        /* renamed from: q0  reason: collision with root package name */
        public int f3800q0 = 0;

        /* renamed from: r  reason: collision with root package name */
        public int f3801r = -1;

        /* renamed from: s  reason: collision with root package name */
        public int f3802s = -1;

        /* renamed from: t  reason: collision with root package name */
        public int f3803t = -1;

        /* renamed from: u  reason: collision with root package name */
        public int f3804u = -1;

        /* renamed from: v  reason: collision with root package name */
        public int f3805v = -1;

        /* renamed from: w  reason: collision with root package name */
        public int f3806w = -1;

        /* renamed from: x  reason: collision with root package name */
        public int f3807x = -1;

        /* renamed from: y  reason: collision with root package name */
        public float f3808y = 0.5f;

        /* renamed from: z  reason: collision with root package name */
        public float f3809z = 0.5f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3766r0 = sparseIntArray;
            sparseIntArray.append(i.O7, 24);
            f3766r0.append(i.P7, 25);
            f3766r0.append(i.R7, 28);
            f3766r0.append(i.S7, 29);
            f3766r0.append(i.X7, 35);
            f3766r0.append(i.W7, 34);
            f3766r0.append(i.f4150y7, 4);
            f3766r0.append(i.f4138x7, 3);
            f3766r0.append(i.f4114v7, 1);
            f3766r0.append(i.f3899d8, 6);
            f3766r0.append(i.f3911e8, 7);
            f3766r0.append(i.F7, 17);
            f3766r0.append(i.G7, 18);
            f3766r0.append(i.H7, 19);
            f3766r0.append(i.f4066r7, 90);
            f3766r0.append(i.f3898d7, 26);
            f3766r0.append(i.T7, 31);
            f3766r0.append(i.U7, 32);
            f3766r0.append(i.E7, 10);
            f3766r0.append(i.D7, 9);
            f3766r0.append(i.f3947h8, 13);
            f3766r0.append(i.f3983k8, 16);
            f3766r0.append(i.f3959i8, 14);
            f3766r0.append(i.f3923f8, 11);
            f3766r0.append(i.f3971j8, 15);
            f3766r0.append(i.f3935g8, 12);
            f3766r0.append(i.f3863a8, 38);
            f3766r0.append(i.M7, 37);
            f3766r0.append(i.L7, 39);
            f3766r0.append(i.Z7, 40);
            f3766r0.append(i.K7, 20);
            f3766r0.append(i.Y7, 36);
            f3766r0.append(i.C7, 5);
            f3766r0.append(i.N7, 91);
            f3766r0.append(i.V7, 91);
            f3766r0.append(i.Q7, 91);
            f3766r0.append(i.f4126w7, 91);
            f3766r0.append(i.f4102u7, 91);
            f3766r0.append(i.f3934g7, 23);
            f3766r0.append(i.f3958i7, 27);
            f3766r0.append(i.f3982k7, 30);
            f3766r0.append(i.f3994l7, 8);
            f3766r0.append(i.f3946h7, 33);
            f3766r0.append(i.f3970j7, 2);
            f3766r0.append(i.f3910e7, 22);
            f3766r0.append(i.f3922f7, 21);
            f3766r0.append(i.f3875b8, 41);
            f3766r0.append(i.I7, 42);
            f3766r0.append(i.f4090t7, 41);
            f3766r0.append(i.f4078s7, 42);
            f3766r0.append(i.f3995l8, 76);
            f3766r0.append(i.f4162z7, 61);
            f3766r0.append(i.B7, 62);
            f3766r0.append(i.A7, 63);
            f3766r0.append(i.f3887c8, 69);
            f3766r0.append(i.J7, 70);
            f3766r0.append(i.f4042p7, 71);
            f3766r0.append(i.f4018n7, 72);
            f3766r0.append(i.f4030o7, 73);
            f3766r0.append(i.f4054q7, 74);
            f3766r0.append(i.f4006m7, 75);
        }

        public void a(b bVar) {
            this.f3767a = bVar.f3767a;
            this.f3773d = bVar.f3773d;
            this.f3769b = bVar.f3769b;
            this.f3775e = bVar.f3775e;
            this.f3777f = bVar.f3777f;
            this.f3779g = bVar.f3779g;
            this.f3781h = bVar.f3781h;
            this.f3783i = bVar.f3783i;
            this.f3785j = bVar.f3785j;
            this.f3787k = bVar.f3787k;
            this.f3789l = bVar.f3789l;
            this.f3791m = bVar.f3791m;
            this.f3793n = bVar.f3793n;
            this.f3795o = bVar.f3795o;
            this.f3797p = bVar.f3797p;
            this.f3799q = bVar.f3799q;
            this.f3801r = bVar.f3801r;
            this.f3802s = bVar.f3802s;
            this.f3803t = bVar.f3803t;
            this.f3804u = bVar.f3804u;
            this.f3805v = bVar.f3805v;
            this.f3806w = bVar.f3806w;
            this.f3807x = bVar.f3807x;
            this.f3808y = bVar.f3808y;
            this.f3809z = bVar.f3809z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f3768a0 = bVar.f3768a0;
            this.f3770b0 = bVar.f3770b0;
            this.f3772c0 = bVar.f3772c0;
            this.f3774d0 = bVar.f3774d0;
            this.f3776e0 = bVar.f3776e0;
            this.f3778f0 = bVar.f3778f0;
            this.f3780g0 = bVar.f3780g0;
            this.f3782h0 = bVar.f3782h0;
            this.f3784i0 = bVar.f3784i0;
            this.f3786j0 = bVar.f3786j0;
            this.f3792m0 = bVar.f3792m0;
            int[] iArr = bVar.f3788k0;
            if (iArr == null || bVar.f3790l0 != null) {
                this.f3788k0 = null;
            } else {
                this.f3788k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f3790l0 = bVar.f3790l0;
            this.f3794n0 = bVar.f3794n0;
            this.f3796o0 = bVar.f3796o0;
            this.f3798p0 = bVar.f3798p0;
            this.f3800q0 = bVar.f3800q0;
        }

        /* access modifiers changed from: package-private */
        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f3886c7);
            this.f3769b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                int i11 = f3766r0.get(index);
                switch (i11) {
                    case 1:
                        this.f3801r = d.z(obtainStyledAttributes, index, this.f3801r);
                        break;
                    case 2:
                        this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f3799q = d.z(obtainStyledAttributes, index, this.f3799q);
                        break;
                    case 4:
                        this.f3797p = d.z(obtainStyledAttributes, index, this.f3797p);
                        break;
                    case 5:
                        this.A = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = obtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = obtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.f3807x = d.z(obtainStyledAttributes, index, this.f3807x);
                        break;
                    case 10:
                        this.f3806w = d.z(obtainStyledAttributes, index, this.f3806w);
                        break;
                    case 11:
                        this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = obtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = obtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f3777f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3777f);
                        break;
                    case 18:
                        this.f3779g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3779g);
                        break;
                    case 19:
                        this.f3781h = obtainStyledAttributes.getFloat(index, this.f3781h);
                        break;
                    case 20:
                        this.f3808y = obtainStyledAttributes.getFloat(index, this.f3808y);
                        break;
                    case 21:
                        this.f3775e = obtainStyledAttributes.getLayoutDimension(index, this.f3775e);
                        break;
                    case 22:
                        this.f3773d = obtainStyledAttributes.getLayoutDimension(index, this.f3773d);
                        break;
                    case 23:
                        this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f3785j = d.z(obtainStyledAttributes, index, this.f3785j);
                        break;
                    case 25:
                        this.f3787k = d.z(obtainStyledAttributes, index, this.f3787k);
                        break;
                    case 26:
                        this.G = obtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f3789l = d.z(obtainStyledAttributes, index, this.f3789l);
                        break;
                    case 29:
                        this.f3791m = d.z(obtainStyledAttributes, index, this.f3791m);
                        break;
                    case 30:
                        this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f3804u = d.z(obtainStyledAttributes, index, this.f3804u);
                        break;
                    case 32:
                        this.f3805v = d.z(obtainStyledAttributes, index, this.f3805v);
                        break;
                    case 33:
                        this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f3795o = d.z(obtainStyledAttributes, index, this.f3795o);
                        break;
                    case 35:
                        this.f3793n = d.z(obtainStyledAttributes, index, this.f3793n);
                        break;
                    case 36:
                        this.f3809z = obtainStyledAttributes.getFloat(index, this.f3809z);
                        break;
                    case 37:
                        this.W = obtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = obtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = obtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = obtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        d.A(this, obtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        d.A(this, obtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.B = d.z(obtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = obtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f3778f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f3780g0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f3782h0 = obtainStyledAttributes.getInt(index, this.f3782h0);
                                        break;
                                    case 73:
                                        this.f3784i0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f3784i0);
                                        break;
                                    case 74:
                                        this.f3790l0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f3798p0 = obtainStyledAttributes.getBoolean(index, this.f3798p0);
                                        break;
                                    case 76:
                                        this.f3800q0 = obtainStyledAttributes.getInt(index, this.f3800q0);
                                        break;
                                    case 77:
                                        this.f3802s = d.z(obtainStyledAttributes, index, this.f3802s);
                                        break;
                                    case 78:
                                        this.f3803t = d.z(obtainStyledAttributes, index, this.f3803t);
                                        break;
                                    case 79:
                                        this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case 81:
                                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 82:
                                        this.f3768a0 = obtainStyledAttributes.getInt(index, this.f3768a0);
                                        break;
                                    case 83:
                                        this.f3772c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f3772c0);
                                        break;
                                    case 84:
                                        this.f3770b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f3770b0);
                                        break;
                                    case 85:
                                        this.f3776e0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f3776e0);
                                        break;
                                    case 86:
                                        this.f3774d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f3774d0);
                                        break;
                                    case 87:
                                        this.f3794n0 = obtainStyledAttributes.getBoolean(index, this.f3794n0);
                                        break;
                                    case 88:
                                        this.f3796o0 = obtainStyledAttributes.getBoolean(index, this.f3796o0);
                                        break;
                                    case 89:
                                        this.f3792m0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f3783i = obtainStyledAttributes.getBoolean(index, this.f3783i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3766r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3766r0.get(index));
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* renamed from: o  reason: collision with root package name */
        private static SparseIntArray f3810o;

        /* renamed from: a  reason: collision with root package name */
        public boolean f3811a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f3812b = -1;

        /* renamed from: c  reason: collision with root package name */
        public int f3813c = 0;

        /* renamed from: d  reason: collision with root package name */
        public String f3814d = null;

        /* renamed from: e  reason: collision with root package name */
        public int f3815e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f3816f = 0;

        /* renamed from: g  reason: collision with root package name */
        public float f3817g = Float.NaN;

        /* renamed from: h  reason: collision with root package name */
        public int f3818h = -1;

        /* renamed from: i  reason: collision with root package name */
        public float f3819i = Float.NaN;

        /* renamed from: j  reason: collision with root package name */
        public float f3820j = Float.NaN;

        /* renamed from: k  reason: collision with root package name */
        public int f3821k = -1;

        /* renamed from: l  reason: collision with root package name */
        public String f3822l = null;

        /* renamed from: m  reason: collision with root package name */
        public int f3823m = -3;

        /* renamed from: n  reason: collision with root package name */
        public int f3824n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3810o = sparseIntArray;
            sparseIntArray.append(i.f4139x8, 1);
            f3810o.append(i.f4163z8, 2);
            f3810o.append(i.D8, 3);
            f3810o.append(i.f4127w8, 4);
            f3810o.append(i.f4115v8, 5);
            f3810o.append(i.f4103u8, 6);
            f3810o.append(i.f4151y8, 7);
            f3810o.append(i.C8, 8);
            f3810o.append(i.B8, 9);
            f3810o.append(i.A8, 10);
        }

        public void a(c cVar) {
            this.f3811a = cVar.f3811a;
            this.f3812b = cVar.f3812b;
            this.f3814d = cVar.f3814d;
            this.f3815e = cVar.f3815e;
            this.f3816f = cVar.f3816f;
            this.f3819i = cVar.f3819i;
            this.f3817g = cVar.f3817g;
            this.f3818h = cVar.f3818h;
        }

        /* access modifiers changed from: package-private */
        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4091t8);
            this.f3811a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f3810o.get(index)) {
                    case 1:
                        this.f3819i = obtainStyledAttributes.getFloat(index, this.f3819i);
                        break;
                    case 2:
                        this.f3815e = obtainStyledAttributes.getInt(index, this.f3815e);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type != 3) {
                            this.f3814d = n1.c.f12547c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        } else {
                            this.f3814d = obtainStyledAttributes.getString(index);
                            break;
                        }
                    case 4:
                        this.f3816f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f3812b = d.z(obtainStyledAttributes, index, this.f3812b);
                        break;
                    case 6:
                        this.f3813c = obtainStyledAttributes.getInteger(index, this.f3813c);
                        break;
                    case 7:
                        this.f3817g = obtainStyledAttributes.getFloat(index, this.f3817g);
                        break;
                    case 8:
                        this.f3821k = obtainStyledAttributes.getInteger(index, this.f3821k);
                        break;
                    case 9:
                        this.f3820j = obtainStyledAttributes.getFloat(index, this.f3820j);
                        break;
                    case 10:
                        int i11 = obtainStyledAttributes.peekValue(index).type;
                        if (i11 != 1) {
                            if (i11 != 3) {
                                this.f3823m = obtainStyledAttributes.getInteger(index, this.f3824n);
                                break;
                            } else {
                                String string = obtainStyledAttributes.getString(index);
                                this.f3822l = string;
                                if (string.indexOf("/") <= 0) {
                                    this.f3823m = -1;
                                    break;
                                } else {
                                    this.f3824n = obtainStyledAttributes.getResourceId(index, -1);
                                    this.f3823m = -2;
                                    break;
                                }
                            }
                        } else {
                            int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                            this.f3824n = resourceId;
                            if (resourceId == -1) {
                                break;
                            } else {
                                this.f3823m = -2;
                                break;
                            }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.d$d  reason: collision with other inner class name */
    public static class C0035d {

        /* renamed from: a  reason: collision with root package name */
        public boolean f3825a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f3826b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f3827c = 0;

        /* renamed from: d  reason: collision with root package name */
        public float f3828d = 1.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f3829e = Float.NaN;

        public void a(C0035d dVar) {
            this.f3825a = dVar.f3825a;
            this.f3826b = dVar.f3826b;
            this.f3828d = dVar.f3828d;
            this.f3829e = dVar.f3829e;
            this.f3827c = dVar.f3827c;
        }

        /* access modifiers changed from: package-private */
        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4020n9);
            this.f3825a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.f4044p9) {
                    this.f3828d = obtainStyledAttributes.getFloat(index, this.f3828d);
                } else if (index == i.f4032o9) {
                    this.f3826b = obtainStyledAttributes.getInt(index, this.f3826b);
                    this.f3826b = d.f3736h[this.f3826b];
                } else if (index == i.f4068r9) {
                    this.f3827c = obtainStyledAttributes.getInt(index, this.f3827c);
                } else if (index == i.f4056q9) {
                    this.f3829e = obtainStyledAttributes.getFloat(index, this.f3829e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* renamed from: o  reason: collision with root package name */
        private static SparseIntArray f3830o;

        /* renamed from: a  reason: collision with root package name */
        public boolean f3831a = false;

        /* renamed from: b  reason: collision with root package name */
        public float f3832b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        public float f3833c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        public float f3834d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f3835e = 1.0f;

        /* renamed from: f  reason: collision with root package name */
        public float f3836f = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        public float f3837g = Float.NaN;

        /* renamed from: h  reason: collision with root package name */
        public float f3838h = Float.NaN;

        /* renamed from: i  reason: collision with root package name */
        public int f3839i = -1;

        /* renamed from: j  reason: collision with root package name */
        public float f3840j = 0.0f;

        /* renamed from: k  reason: collision with root package name */
        public float f3841k = 0.0f;

        /* renamed from: l  reason: collision with root package name */
        public float f3842l = 0.0f;

        /* renamed from: m  reason: collision with root package name */
        public boolean f3843m = false;

        /* renamed from: n  reason: collision with root package name */
        public float f3844n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3830o = sparseIntArray;
            sparseIntArray.append(i.N9, 1);
            f3830o.append(i.O9, 2);
            f3830o.append(i.P9, 3);
            f3830o.append(i.L9, 4);
            f3830o.append(i.M9, 5);
            f3830o.append(i.H9, 6);
            f3830o.append(i.I9, 7);
            f3830o.append(i.J9, 8);
            f3830o.append(i.K9, 9);
            f3830o.append(i.Q9, 10);
            f3830o.append(i.R9, 11);
            f3830o.append(i.S9, 12);
        }

        public void a(e eVar) {
            this.f3831a = eVar.f3831a;
            this.f3832b = eVar.f3832b;
            this.f3833c = eVar.f3833c;
            this.f3834d = eVar.f3834d;
            this.f3835e = eVar.f3835e;
            this.f3836f = eVar.f3836f;
            this.f3837g = eVar.f3837g;
            this.f3838h = eVar.f3838h;
            this.f3839i = eVar.f3839i;
            this.f3840j = eVar.f3840j;
            this.f3841k = eVar.f3841k;
            this.f3842l = eVar.f3842l;
            this.f3843m = eVar.f3843m;
            this.f3844n = eVar.f3844n;
        }

        /* access modifiers changed from: package-private */
        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.G9);
            this.f3831a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f3830o.get(index)) {
                    case 1:
                        this.f3832b = obtainStyledAttributes.getFloat(index, this.f3832b);
                        break;
                    case 2:
                        this.f3833c = obtainStyledAttributes.getFloat(index, this.f3833c);
                        break;
                    case 3:
                        this.f3834d = obtainStyledAttributes.getFloat(index, this.f3834d);
                        break;
                    case 4:
                        this.f3835e = obtainStyledAttributes.getFloat(index, this.f3835e);
                        break;
                    case 5:
                        this.f3836f = obtainStyledAttributes.getFloat(index, this.f3836f);
                        break;
                    case 6:
                        this.f3837g = obtainStyledAttributes.getDimension(index, this.f3837g);
                        break;
                    case 7:
                        this.f3838h = obtainStyledAttributes.getDimension(index, this.f3838h);
                        break;
                    case 8:
                        this.f3840j = obtainStyledAttributes.getDimension(index, this.f3840j);
                        break;
                    case 9:
                        this.f3841k = obtainStyledAttributes.getDimension(index, this.f3841k);
                        break;
                    case 10:
                        this.f3842l = obtainStyledAttributes.getDimension(index, this.f3842l);
                        break;
                    case 11:
                        this.f3843m = true;
                        this.f3844n = obtainStyledAttributes.getDimension(index, this.f3844n);
                        break;
                    case 12:
                        this.f3839i = d.z(obtainStyledAttributes, index, this.f3839i);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        f3737i.append(i.A0, 25);
        f3737i.append(i.B0, 26);
        f3737i.append(i.D0, 29);
        f3737i.append(i.E0, 30);
        f3737i.append(i.K0, 36);
        f3737i.append(i.J0, 35);
        f3737i.append(i.f3939h0, 4);
        f3737i.append(i.f3927g0, 3);
        f3737i.append(i.f3879c0, 1);
        f3737i.append(i.f3903e0, 91);
        f3737i.append(i.f3891d0, 92);
        f3737i.append(i.T0, 6);
        f3737i.append(i.U0, 7);
        f3737i.append(i.f4023o0, 17);
        f3737i.append(i.f4035p0, 18);
        f3737i.append(i.f4047q0, 19);
        f3737i.append(i.Y, 99);
        f3737i.append(i.f4094u, 27);
        f3737i.append(i.F0, 32);
        f3737i.append(i.G0, 33);
        f3737i.append(i.f4011n0, 10);
        f3737i.append(i.f3999m0, 9);
        f3737i.append(i.X0, 13);
        f3737i.append(i.f3856a1, 16);
        f3737i.append(i.Y0, 14);
        f3737i.append(i.V0, 11);
        f3737i.append(i.Z0, 15);
        f3737i.append(i.W0, 12);
        f3737i.append(i.N0, 40);
        f3737i.append(i.f4143y0, 39);
        f3737i.append(i.f4131x0, 41);
        f3737i.append(i.M0, 42);
        f3737i.append(i.f4119w0, 20);
        f3737i.append(i.L0, 37);
        f3737i.append(i.f3987l0, 5);
        f3737i.append(i.f4155z0, 87);
        f3737i.append(i.I0, 87);
        f3737i.append(i.C0, 87);
        f3737i.append(i.f3915f0, 87);
        f3737i.append(i.f3867b0, 87);
        f3737i.append(i.f4154z, 24);
        f3737i.append(i.B, 28);
        f3737i.append(i.N, 31);
        f3737i.append(i.O, 8);
        f3737i.append(i.A, 34);
        f3737i.append(i.C, 2);
        f3737i.append(i.f4130x, 23);
        f3737i.append(i.f4142y, 21);
        f3737i.append(i.O0, 95);
        f3737i.append(i.f4059r0, 96);
        f3737i.append(i.f4118w, 22);
        f3737i.append(i.D, 43);
        f3737i.append(i.Q, 44);
        f3737i.append(i.L, 45);
        f3737i.append(i.M, 46);
        f3737i.append(i.K, 60);
        f3737i.append(i.I, 47);
        f3737i.append(i.J, 48);
        f3737i.append(i.E, 49);
        f3737i.append(i.F, 50);
        f3737i.append(i.G, 51);
        f3737i.append(i.H, 52);
        f3737i.append(i.P, 53);
        f3737i.append(i.P0, 54);
        f3737i.append(i.f4071s0, 55);
        f3737i.append(i.Q0, 56);
        f3737i.append(i.f4083t0, 57);
        f3737i.append(i.R0, 58);
        f3737i.append(i.f4095u0, 59);
        f3737i.append(i.f3951i0, 61);
        f3737i.append(i.f3975k0, 62);
        f3737i.append(i.f3963j0, 63);
        f3737i.append(i.R, 64);
        f3737i.append(i.f3976k1, 65);
        f3737i.append(i.X, 66);
        f3737i.append(i.f3988l1, 67);
        f3737i.append(i.f3892d1, 79);
        f3737i.append(i.f4106v, 38);
        f3737i.append(i.f3880c1, 68);
        f3737i.append(i.S0, 69);
        f3737i.append(i.f4107v0, 70);
        f3737i.append(i.f3868b1, 97);
        f3737i.append(i.V, 71);
        f3737i.append(i.T, 72);
        f3737i.append(i.U, 73);
        f3737i.append(i.W, 74);
        f3737i.append(i.S, 75);
        f3737i.append(i.f3904e1, 76);
        f3737i.append(i.H0, 77);
        f3737i.append(i.f4000m1, 78);
        f3737i.append(i.f3855a0, 80);
        f3737i.append(i.Z, 81);
        f3737i.append(i.f3916f1, 82);
        f3737i.append(i.f3964j1, 83);
        f3737i.append(i.f3952i1, 84);
        f3737i.append(i.f3940h1, 85);
        f3737i.append(i.f3928g1, 86);
        SparseIntArray sparseIntArray = f3738j;
        int i10 = i.f4051q4;
        sparseIntArray.append(i10, 6);
        f3738j.append(i10, 7);
        f3738j.append(i.f3990l3, 27);
        f3738j.append(i.f4087t4, 13);
        f3738j.append(i.f4123w4, 16);
        f3738j.append(i.f4099u4, 14);
        f3738j.append(i.f4063r4, 11);
        f3738j.append(i.f4111v4, 15);
        f3738j.append(i.f4075s4, 12);
        f3738j.append(i.f3979k4, 40);
        f3738j.append(i.f3895d4, 39);
        f3738j.append(i.f3883c4, 41);
        f3738j.append(i.f3967j4, 42);
        f3738j.append(i.f3871b4, 20);
        f3738j.append(i.f3955i4, 37);
        f3738j.append(i.V3, 5);
        f3738j.append(i.f3907e4, 87);
        f3738j.append(i.f3943h4, 87);
        f3738j.append(i.f3919f4, 87);
        f3738j.append(i.S3, 87);
        f3738j.append(i.R3, 87);
        f3738j.append(i.f4050q3, 24);
        f3738j.append(i.f4074s3, 28);
        f3738j.append(i.E3, 31);
        f3738j.append(i.F3, 8);
        f3738j.append(i.f4062r3, 34);
        f3738j.append(i.f4086t3, 2);
        f3738j.append(i.f4026o3, 23);
        f3738j.append(i.f4038p3, 21);
        f3738j.append(i.f3991l4, 95);
        f3738j.append(i.W3, 96);
        f3738j.append(i.f4014n3, 22);
        f3738j.append(i.f4098u3, 43);
        f3738j.append(i.H3, 44);
        f3738j.append(i.C3, 45);
        f3738j.append(i.D3, 46);
        f3738j.append(i.B3, 60);
        f3738j.append(i.f4158z3, 47);
        f3738j.append(i.A3, 48);
        f3738j.append(i.f4110v3, 49);
        f3738j.append(i.f4122w3, 50);
        f3738j.append(i.f4134x3, 51);
        f3738j.append(i.f4146y3, 52);
        f3738j.append(i.G3, 53);
        f3738j.append(i.f4003m4, 54);
        f3738j.append(i.X3, 55);
        f3738j.append(i.f4015n4, 56);
        f3738j.append(i.Y3, 57);
        f3738j.append(i.f4027o4, 58);
        f3738j.append(i.Z3, 59);
        f3738j.append(i.U3, 62);
        f3738j.append(i.T3, 63);
        f3738j.append(i.I3, 64);
        f3738j.append(i.H4, 65);
        f3738j.append(i.O3, 66);
        f3738j.append(i.I4, 67);
        f3738j.append(i.f4159z4, 79);
        f3738j.append(i.f4002m3, 38);
        f3738j.append(i.A4, 98);
        f3738j.append(i.f4147y4, 68);
        f3738j.append(i.f4039p4, 69);
        f3738j.append(i.f3859a4, 70);
        f3738j.append(i.M3, 71);
        f3738j.append(i.K3, 72);
        f3738j.append(i.L3, 73);
        f3738j.append(i.N3, 74);
        f3738j.append(i.J3, 75);
        f3738j.append(i.B4, 76);
        f3738j.append(i.f3931g4, 77);
        f3738j.append(i.J4, 78);
        f3738j.append(i.Q3, 80);
        f3738j.append(i.P3, 81);
        f3738j.append(i.C4, 82);
        f3738j.append(i.G4, 83);
        f3738j.append(i.F4, 84);
        f3738j.append(i.E4, 85);
        f3738j.append(i.D4, 86);
        f3738j.append(i.f4135x4, 97);
    }

    static void A(Object obj, TypedArray typedArray, int i10, int i11) {
        if (obj != null) {
            int i12 = typedArray.peekValue(i10).type;
            if (i12 != 3) {
                int i13 = -2;
                boolean z10 = false;
                if (i12 != 5) {
                    int i14 = typedArray.getInt(i10, 0);
                    if (i14 == -4) {
                        z10 = true;
                    } else if (i14 == -3 || !(i14 == -2 || i14 == -1)) {
                        i13 = 0;
                    } else {
                        i13 = i14;
                    }
                } else {
                    i13 = typedArray.getDimensionPixelSize(i10, 0);
                }
                if (obj instanceof ConstraintLayout.b) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                    if (i11 == 0) {
                        bVar.width = i13;
                        bVar.f3644a0 = z10;
                        return;
                    }
                    bVar.height = i13;
                    bVar.f3646b0 = z10;
                } else if (obj instanceof b) {
                    b bVar2 = (b) obj;
                    if (i11 == 0) {
                        bVar2.f3773d = i13;
                        bVar2.f3794n0 = z10;
                        return;
                    }
                    bVar2.f3775e = i13;
                    bVar2.f3796o0 = z10;
                } else if (obj instanceof a.C0034a) {
                    a.C0034a aVar = (a.C0034a) obj;
                    if (i11 == 0) {
                        aVar.b(23, i13);
                        aVar.d(80, z10);
                        return;
                    }
                    aVar.b(21, i13);
                    aVar.d(81, z10);
                }
            } else {
                B(obj, typedArray.getString(i10), i11);
            }
        }
    }

    static void B(Object obj, String str, int i10) {
        if (str != null) {
            int indexOf = str.indexOf(61);
            int length = str.length();
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                String substring2 = str.substring(indexOf + 1);
                if (substring2.length() > 0) {
                    String trim = substring.trim();
                    String trim2 = substring2.trim();
                    if ("ratio".equalsIgnoreCase(trim)) {
                        if (obj instanceof ConstraintLayout.b) {
                            ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                            if (i10 == 0) {
                                bVar.width = 0;
                            } else {
                                bVar.height = 0;
                            }
                            C(bVar, trim2);
                        } else if (obj instanceof b) {
                            ((b) obj).A = trim2;
                        } else if (obj instanceof a.C0034a) {
                            ((a.C0034a) obj).c(5, trim2);
                        }
                    } else if ("weight".equalsIgnoreCase(trim)) {
                        try {
                            float parseFloat = Float.parseFloat(trim2);
                            if (obj instanceof ConstraintLayout.b) {
                                ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                                if (i10 == 0) {
                                    bVar2.width = 0;
                                    bVar2.L = parseFloat;
                                    return;
                                }
                                bVar2.height = 0;
                                bVar2.M = parseFloat;
                            } else if (obj instanceof b) {
                                b bVar3 = (b) obj;
                                if (i10 == 0) {
                                    bVar3.f3773d = 0;
                                    bVar3.W = parseFloat;
                                    return;
                                }
                                bVar3.f3775e = 0;
                                bVar3.V = parseFloat;
                            } else if (obj instanceof a.C0034a) {
                                a.C0034a aVar = (a.C0034a) obj;
                                if (i10 == 0) {
                                    aVar.b(23, 0);
                                    aVar.a(39, parseFloat);
                                    return;
                                }
                                aVar.b(21, 0);
                                aVar.a(40, parseFloat);
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } else if ("parent".equalsIgnoreCase(trim)) {
                        float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                        if (obj instanceof ConstraintLayout.b) {
                            ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                            if (i10 == 0) {
                                bVar4.width = 0;
                                bVar4.V = max;
                                bVar4.P = 2;
                                return;
                            }
                            bVar4.height = 0;
                            bVar4.W = max;
                            bVar4.Q = 2;
                        } else if (obj instanceof b) {
                            b bVar5 = (b) obj;
                            if (i10 == 0) {
                                bVar5.f3773d = 0;
                                bVar5.f3778f0 = max;
                                bVar5.Z = 2;
                                return;
                            }
                            bVar5.f3775e = 0;
                            bVar5.f3780g0 = max;
                            bVar5.f3768a0 = 2;
                        } else if (obj instanceof a.C0034a) {
                            a.C0034a aVar2 = (a.C0034a) obj;
                            if (i10 == 0) {
                                aVar2.b(23, 0);
                                aVar2.b(54, 2);
                                return;
                            }
                            aVar2.b(21, 0);
                            aVar2.b(55, 2);
                        }
                    }
                }
            }
        }
    }

    static void C(ConstraintLayout.b bVar, String str) {
        float f10 = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i11 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                String substring2 = str.substring(i11);
                if (substring2.length() > 0) {
                    f10 = Float.parseFloat(substring2);
                }
            } else {
                String substring3 = str.substring(i11, indexOf2);
                String substring4 = str.substring(indexOf2 + 1);
                if (substring3.length() > 0 && substring4.length() > 0) {
                    try {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            f10 = i10 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        bVar.I = str;
        bVar.J = f10;
        bVar.K = i10;
    }

    private void D(Context context, a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            E(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (!(index == i.f4106v || i.N == index || i.O == index)) {
                aVar.f3749d.f3811a = true;
                aVar.f3750e.f3769b = true;
                aVar.f3748c.f3825a = true;
                aVar.f3751f.f3831a = true;
            }
            switch (f3737i.get(index)) {
                case 1:
                    b bVar = aVar.f3750e;
                    bVar.f3801r = z(typedArray, index, bVar.f3801r);
                    break;
                case 2:
                    b bVar2 = aVar.f3750e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = aVar.f3750e;
                    bVar3.f3799q = z(typedArray, index, bVar3.f3799q);
                    break;
                case 4:
                    b bVar4 = aVar.f3750e;
                    bVar4.f3797p = z(typedArray, index, bVar4.f3797p);
                    break;
                case 5:
                    aVar.f3750e.A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f3750e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = aVar.f3750e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = aVar.f3750e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    break;
                case 9:
                    b bVar8 = aVar.f3750e;
                    bVar8.f3807x = z(typedArray, index, bVar8.f3807x);
                    break;
                case 10:
                    b bVar9 = aVar.f3750e;
                    bVar9.f3806w = z(typedArray, index, bVar9.f3806w);
                    break;
                case 11:
                    b bVar10 = aVar.f3750e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = aVar.f3750e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = aVar.f3750e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = aVar.f3750e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = aVar.f3750e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = aVar.f3750e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = aVar.f3750e;
                    bVar16.f3777f = typedArray.getDimensionPixelOffset(index, bVar16.f3777f);
                    break;
                case 18:
                    b bVar17 = aVar.f3750e;
                    bVar17.f3779g = typedArray.getDimensionPixelOffset(index, bVar17.f3779g);
                    break;
                case 19:
                    b bVar18 = aVar.f3750e;
                    bVar18.f3781h = typedArray.getFloat(index, bVar18.f3781h);
                    break;
                case 20:
                    b bVar19 = aVar.f3750e;
                    bVar19.f3808y = typedArray.getFloat(index, bVar19.f3808y);
                    break;
                case 21:
                    b bVar20 = aVar.f3750e;
                    bVar20.f3775e = typedArray.getLayoutDimension(index, bVar20.f3775e);
                    break;
                case 22:
                    C0035d dVar = aVar.f3748c;
                    dVar.f3826b = typedArray.getInt(index, dVar.f3826b);
                    C0035d dVar2 = aVar.f3748c;
                    dVar2.f3826b = f3736h[dVar2.f3826b];
                    break;
                case 23:
                    b bVar21 = aVar.f3750e;
                    bVar21.f3773d = typedArray.getLayoutDimension(index, bVar21.f3773d);
                    break;
                case 24:
                    b bVar22 = aVar.f3750e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    break;
                case 25:
                    b bVar23 = aVar.f3750e;
                    bVar23.f3785j = z(typedArray, index, bVar23.f3785j);
                    break;
                case 26:
                    b bVar24 = aVar.f3750e;
                    bVar24.f3787k = z(typedArray, index, bVar24.f3787k);
                    break;
                case 27:
                    b bVar25 = aVar.f3750e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = aVar.f3750e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = aVar.f3750e;
                    bVar27.f3789l = z(typedArray, index, bVar27.f3789l);
                    break;
                case 30:
                    b bVar28 = aVar.f3750e;
                    bVar28.f3791m = z(typedArray, index, bVar28.f3791m);
                    break;
                case 31:
                    b bVar29 = aVar.f3750e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = aVar.f3750e;
                    bVar30.f3804u = z(typedArray, index, bVar30.f3804u);
                    break;
                case 33:
                    b bVar31 = aVar.f3750e;
                    bVar31.f3805v = z(typedArray, index, bVar31.f3805v);
                    break;
                case 34:
                    b bVar32 = aVar.f3750e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = aVar.f3750e;
                    bVar33.f3795o = z(typedArray, index, bVar33.f3795o);
                    break;
                case 36:
                    b bVar34 = aVar.f3750e;
                    bVar34.f3793n = z(typedArray, index, bVar34.f3793n);
                    break;
                case 37:
                    b bVar35 = aVar.f3750e;
                    bVar35.f3809z = typedArray.getFloat(index, bVar35.f3809z);
                    break;
                case 38:
                    aVar.f3746a = typedArray.getResourceId(index, aVar.f3746a);
                    break;
                case 39:
                    b bVar36 = aVar.f3750e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = aVar.f3750e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = aVar.f3750e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    break;
                case 42:
                    b bVar39 = aVar.f3750e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    break;
                case 43:
                    C0035d dVar3 = aVar.f3748c;
                    dVar3.f3828d = typedArray.getFloat(index, dVar3.f3828d);
                    break;
                case 44:
                    e eVar = aVar.f3751f;
                    eVar.f3843m = true;
                    eVar.f3844n = typedArray.getDimension(index, eVar.f3844n);
                    break;
                case 45:
                    e eVar2 = aVar.f3751f;
                    eVar2.f3833c = typedArray.getFloat(index, eVar2.f3833c);
                    break;
                case 46:
                    e eVar3 = aVar.f3751f;
                    eVar3.f3834d = typedArray.getFloat(index, eVar3.f3834d);
                    break;
                case 47:
                    e eVar4 = aVar.f3751f;
                    eVar4.f3835e = typedArray.getFloat(index, eVar4.f3835e);
                    break;
                case 48:
                    e eVar5 = aVar.f3751f;
                    eVar5.f3836f = typedArray.getFloat(index, eVar5.f3836f);
                    break;
                case 49:
                    e eVar6 = aVar.f3751f;
                    eVar6.f3837g = typedArray.getDimension(index, eVar6.f3837g);
                    break;
                case 50:
                    e eVar7 = aVar.f3751f;
                    eVar7.f3838h = typedArray.getDimension(index, eVar7.f3838h);
                    break;
                case 51:
                    e eVar8 = aVar.f3751f;
                    eVar8.f3840j = typedArray.getDimension(index, eVar8.f3840j);
                    break;
                case 52:
                    e eVar9 = aVar.f3751f;
                    eVar9.f3841k = typedArray.getDimension(index, eVar9.f3841k);
                    break;
                case 53:
                    e eVar10 = aVar.f3751f;
                    eVar10.f3842l = typedArray.getDimension(index, eVar10.f3842l);
                    break;
                case 54:
                    b bVar40 = aVar.f3750e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    break;
                case 55:
                    b bVar41 = aVar.f3750e;
                    bVar41.f3768a0 = typedArray.getInt(index, bVar41.f3768a0);
                    break;
                case 56:
                    b bVar42 = aVar.f3750e;
                    bVar42.f3770b0 = typedArray.getDimensionPixelSize(index, bVar42.f3770b0);
                    break;
                case 57:
                    b bVar43 = aVar.f3750e;
                    bVar43.f3772c0 = typedArray.getDimensionPixelSize(index, bVar43.f3772c0);
                    break;
                case 58:
                    b bVar44 = aVar.f3750e;
                    bVar44.f3774d0 = typedArray.getDimensionPixelSize(index, bVar44.f3774d0);
                    break;
                case 59:
                    b bVar45 = aVar.f3750e;
                    bVar45.f3776e0 = typedArray.getDimensionPixelSize(index, bVar45.f3776e0);
                    break;
                case 60:
                    e eVar11 = aVar.f3751f;
                    eVar11.f3832b = typedArray.getFloat(index, eVar11.f3832b);
                    break;
                case 61:
                    b bVar46 = aVar.f3750e;
                    bVar46.B = z(typedArray, index, bVar46.B);
                    break;
                case 62:
                    b bVar47 = aVar.f3750e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    break;
                case 63:
                    b bVar48 = aVar.f3750e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    break;
                case 64:
                    c cVar = aVar.f3749d;
                    cVar.f3812b = z(typedArray, index, cVar.f3812b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type != 3) {
                        aVar.f3749d.f3814d = n1.c.f12547c[typedArray.getInteger(index, 0)];
                        break;
                    } else {
                        aVar.f3749d.f3814d = typedArray.getString(index);
                        break;
                    }
                case 66:
                    aVar.f3749d.f3816f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f3749d;
                    cVar2.f3819i = typedArray.getFloat(index, cVar2.f3819i);
                    break;
                case 68:
                    C0035d dVar4 = aVar.f3748c;
                    dVar4.f3829e = typedArray.getFloat(index, dVar4.f3829e);
                    break;
                case 69:
                    aVar.f3750e.f3778f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f3750e.f3780g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f3750e;
                    bVar49.f3782h0 = typedArray.getInt(index, bVar49.f3782h0);
                    break;
                case 73:
                    b bVar50 = aVar.f3750e;
                    bVar50.f3784i0 = typedArray.getDimensionPixelSize(index, bVar50.f3784i0);
                    break;
                case 74:
                    aVar.f3750e.f3790l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f3750e;
                    bVar51.f3798p0 = typedArray.getBoolean(index, bVar51.f3798p0);
                    break;
                case 76:
                    c cVar3 = aVar.f3749d;
                    cVar3.f3815e = typedArray.getInt(index, cVar3.f3815e);
                    break;
                case 77:
                    aVar.f3750e.f3792m0 = typedArray.getString(index);
                    break;
                case 78:
                    C0035d dVar5 = aVar.f3748c;
                    dVar5.f3827c = typedArray.getInt(index, dVar5.f3827c);
                    break;
                case 79:
                    c cVar4 = aVar.f3749d;
                    cVar4.f3817g = typedArray.getFloat(index, cVar4.f3817g);
                    break;
                case 80:
                    b bVar52 = aVar.f3750e;
                    bVar52.f3794n0 = typedArray.getBoolean(index, bVar52.f3794n0);
                    break;
                case 81:
                    b bVar53 = aVar.f3750e;
                    bVar53.f3796o0 = typedArray.getBoolean(index, bVar53.f3796o0);
                    break;
                case 82:
                    c cVar5 = aVar.f3749d;
                    cVar5.f3813c = typedArray.getInteger(index, cVar5.f3813c);
                    break;
                case 83:
                    e eVar12 = aVar.f3751f;
                    eVar12.f3839i = z(typedArray, index, eVar12.f3839i);
                    break;
                case 84:
                    c cVar6 = aVar.f3749d;
                    cVar6.f3821k = typedArray.getInteger(index, cVar6.f3821k);
                    break;
                case 85:
                    c cVar7 = aVar.f3749d;
                    cVar7.f3820j = typedArray.getFloat(index, cVar7.f3820j);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 != 1) {
                        if (i11 != 3) {
                            c cVar8 = aVar.f3749d;
                            cVar8.f3823m = typedArray.getInteger(index, cVar8.f3824n);
                            break;
                        } else {
                            aVar.f3749d.f3822l = typedArray.getString(index);
                            if (aVar.f3749d.f3822l.indexOf("/") <= 0) {
                                aVar.f3749d.f3823m = -1;
                                break;
                            } else {
                                aVar.f3749d.f3824n = typedArray.getResourceId(index, -1);
                                aVar.f3749d.f3823m = -2;
                                break;
                            }
                        }
                    } else {
                        aVar.f3749d.f3824n = typedArray.getResourceId(index, -1);
                        c cVar9 = aVar.f3749d;
                        if (cVar9.f3824n == -1) {
                            break;
                        } else {
                            cVar9.f3823m = -2;
                            break;
                        }
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3737i.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f3750e;
                    bVar54.f3802s = z(typedArray, index, bVar54.f3802s);
                    break;
                case 92:
                    b bVar55 = aVar.f3750e;
                    bVar55.f3803t = z(typedArray, index, bVar55.f3803t);
                    break;
                case 93:
                    b bVar56 = aVar.f3750e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    break;
                case 94:
                    b bVar57 = aVar.f3750e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    break;
                case 95:
                    A(aVar.f3750e, typedArray, index, 0);
                    break;
                case 96:
                    A(aVar.f3750e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f3750e;
                    bVar58.f3800q0 = typedArray.getInt(index, bVar58.f3800q0);
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3737i.get(index));
                    break;
            }
        }
        b bVar59 = aVar.f3750e;
        if (bVar59.f3790l0 != null) {
            bVar59.f3788k0 = null;
        }
    }

    private static void E(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0034a aVar2 = new a.C0034a();
        aVar.f3753h = aVar2;
        aVar.f3749d.f3811a = false;
        aVar.f3750e.f3769b = false;
        aVar.f3748c.f3825a = false;
        aVar.f3751f.f3831a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f3738j.get(index)) {
                case 2:
                    aVar2.b(2, typedArray.getDimensionPixelSize(index, aVar.f3750e.K));
                    break;
                case 5:
                    aVar2.c(5, typedArray.getString(index));
                    break;
                case 6:
                    aVar2.b(6, typedArray.getDimensionPixelOffset(index, aVar.f3750e.E));
                    break;
                case 7:
                    aVar2.b(7, typedArray.getDimensionPixelOffset(index, aVar.f3750e.F));
                    break;
                case 8:
                    aVar2.b(8, typedArray.getDimensionPixelSize(index, aVar.f3750e.L));
                    break;
                case 11:
                    aVar2.b(11, typedArray.getDimensionPixelSize(index, aVar.f3750e.R));
                    break;
                case 12:
                    aVar2.b(12, typedArray.getDimensionPixelSize(index, aVar.f3750e.S));
                    break;
                case 13:
                    aVar2.b(13, typedArray.getDimensionPixelSize(index, aVar.f3750e.O));
                    break;
                case 14:
                    aVar2.b(14, typedArray.getDimensionPixelSize(index, aVar.f3750e.Q));
                    break;
                case 15:
                    aVar2.b(15, typedArray.getDimensionPixelSize(index, aVar.f3750e.T));
                    break;
                case 16:
                    aVar2.b(16, typedArray.getDimensionPixelSize(index, aVar.f3750e.P));
                    break;
                case 17:
                    aVar2.b(17, typedArray.getDimensionPixelOffset(index, aVar.f3750e.f3777f));
                    break;
                case 18:
                    aVar2.b(18, typedArray.getDimensionPixelOffset(index, aVar.f3750e.f3779g));
                    break;
                case 19:
                    aVar2.a(19, typedArray.getFloat(index, aVar.f3750e.f3781h));
                    break;
                case 20:
                    aVar2.a(20, typedArray.getFloat(index, aVar.f3750e.f3808y));
                    break;
                case 21:
                    aVar2.b(21, typedArray.getLayoutDimension(index, aVar.f3750e.f3775e));
                    break;
                case 22:
                    aVar2.b(22, f3736h[typedArray.getInt(index, aVar.f3748c.f3826b)]);
                    break;
                case 23:
                    aVar2.b(23, typedArray.getLayoutDimension(index, aVar.f3750e.f3773d));
                    break;
                case 24:
                    aVar2.b(24, typedArray.getDimensionPixelSize(index, aVar.f3750e.H));
                    break;
                case 27:
                    aVar2.b(27, typedArray.getInt(index, aVar.f3750e.G));
                    break;
                case 28:
                    aVar2.b(28, typedArray.getDimensionPixelSize(index, aVar.f3750e.I));
                    break;
                case 31:
                    aVar2.b(31, typedArray.getDimensionPixelSize(index, aVar.f3750e.M));
                    break;
                case 34:
                    aVar2.b(34, typedArray.getDimensionPixelSize(index, aVar.f3750e.J));
                    break;
                case 37:
                    aVar2.a(37, typedArray.getFloat(index, aVar.f3750e.f3809z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f3746a);
                    aVar.f3746a = resourceId;
                    aVar2.b(38, resourceId);
                    break;
                case 39:
                    aVar2.a(39, typedArray.getFloat(index, aVar.f3750e.W));
                    break;
                case 40:
                    aVar2.a(40, typedArray.getFloat(index, aVar.f3750e.V));
                    break;
                case 41:
                    aVar2.b(41, typedArray.getInt(index, aVar.f3750e.X));
                    break;
                case 42:
                    aVar2.b(42, typedArray.getInt(index, aVar.f3750e.Y));
                    break;
                case 43:
                    aVar2.a(43, typedArray.getFloat(index, aVar.f3748c.f3828d));
                    break;
                case 44:
                    aVar2.d(44, true);
                    aVar2.a(44, typedArray.getDimension(index, aVar.f3751f.f3844n));
                    break;
                case 45:
                    aVar2.a(45, typedArray.getFloat(index, aVar.f3751f.f3833c));
                    break;
                case 46:
                    aVar2.a(46, typedArray.getFloat(index, aVar.f3751f.f3834d));
                    break;
                case 47:
                    aVar2.a(47, typedArray.getFloat(index, aVar.f3751f.f3835e));
                    break;
                case 48:
                    aVar2.a(48, typedArray.getFloat(index, aVar.f3751f.f3836f));
                    break;
                case 49:
                    aVar2.a(49, typedArray.getDimension(index, aVar.f3751f.f3837g));
                    break;
                case 50:
                    aVar2.a(50, typedArray.getDimension(index, aVar.f3751f.f3838h));
                    break;
                case 51:
                    aVar2.a(51, typedArray.getDimension(index, aVar.f3751f.f3840j));
                    break;
                case 52:
                    aVar2.a(52, typedArray.getDimension(index, aVar.f3751f.f3841k));
                    break;
                case 53:
                    aVar2.a(53, typedArray.getDimension(index, aVar.f3751f.f3842l));
                    break;
                case 54:
                    aVar2.b(54, typedArray.getInt(index, aVar.f3750e.Z));
                    break;
                case 55:
                    aVar2.b(55, typedArray.getInt(index, aVar.f3750e.f3768a0));
                    break;
                case 56:
                    aVar2.b(56, typedArray.getDimensionPixelSize(index, aVar.f3750e.f3770b0));
                    break;
                case 57:
                    aVar2.b(57, typedArray.getDimensionPixelSize(index, aVar.f3750e.f3772c0));
                    break;
                case 58:
                    aVar2.b(58, typedArray.getDimensionPixelSize(index, aVar.f3750e.f3774d0));
                    break;
                case 59:
                    aVar2.b(59, typedArray.getDimensionPixelSize(index, aVar.f3750e.f3776e0));
                    break;
                case 60:
                    aVar2.a(60, typedArray.getFloat(index, aVar.f3751f.f3832b));
                    break;
                case 62:
                    aVar2.b(62, typedArray.getDimensionPixelSize(index, aVar.f3750e.C));
                    break;
                case 63:
                    aVar2.a(63, typedArray.getFloat(index, aVar.f3750e.D));
                    break;
                case 64:
                    aVar2.b(64, z(typedArray, index, aVar.f3749d.f3812b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type != 3) {
                        aVar2.c(65, n1.c.f12547c[typedArray.getInteger(index, 0)]);
                        break;
                    } else {
                        aVar2.c(65, typedArray.getString(index));
                        break;
                    }
                case 66:
                    aVar2.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    aVar2.a(67, typedArray.getFloat(index, aVar.f3749d.f3819i));
                    break;
                case 68:
                    aVar2.a(68, typedArray.getFloat(index, aVar.f3748c.f3829e));
                    break;
                case 69:
                    aVar2.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    aVar2.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    aVar2.b(72, typedArray.getInt(index, aVar.f3750e.f3782h0));
                    break;
                case 73:
                    aVar2.b(73, typedArray.getDimensionPixelSize(index, aVar.f3750e.f3784i0));
                    break;
                case 74:
                    aVar2.c(74, typedArray.getString(index));
                    break;
                case 75:
                    aVar2.d(75, typedArray.getBoolean(index, aVar.f3750e.f3798p0));
                    break;
                case 76:
                    aVar2.b(76, typedArray.getInt(index, aVar.f3749d.f3815e));
                    break;
                case 77:
                    aVar2.c(77, typedArray.getString(index));
                    break;
                case 78:
                    aVar2.b(78, typedArray.getInt(index, aVar.f3748c.f3827c));
                    break;
                case 79:
                    aVar2.a(79, typedArray.getFloat(index, aVar.f3749d.f3817g));
                    break;
                case 80:
                    aVar2.d(80, typedArray.getBoolean(index, aVar.f3750e.f3794n0));
                    break;
                case 81:
                    aVar2.d(81, typedArray.getBoolean(index, aVar.f3750e.f3796o0));
                    break;
                case 82:
                    aVar2.b(82, typedArray.getInteger(index, aVar.f3749d.f3813c));
                    break;
                case 83:
                    aVar2.b(83, z(typedArray, index, aVar.f3751f.f3839i));
                    break;
                case 84:
                    aVar2.b(84, typedArray.getInteger(index, aVar.f3749d.f3821k));
                    break;
                case 85:
                    aVar2.a(85, typedArray.getFloat(index, aVar.f3749d.f3820j));
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 != 1) {
                        if (i11 != 3) {
                            c cVar = aVar.f3749d;
                            cVar.f3823m = typedArray.getInteger(index, cVar.f3824n);
                            aVar2.b(88, aVar.f3749d.f3823m);
                            break;
                        } else {
                            aVar.f3749d.f3822l = typedArray.getString(index);
                            aVar2.c(90, aVar.f3749d.f3822l);
                            if (aVar.f3749d.f3822l.indexOf("/") <= 0) {
                                aVar.f3749d.f3823m = -1;
                                aVar2.b(88, -1);
                                break;
                            } else {
                                aVar.f3749d.f3824n = typedArray.getResourceId(index, -1);
                                aVar2.b(89, aVar.f3749d.f3824n);
                                aVar.f3749d.f3823m = -2;
                                aVar2.b(88, -2);
                                break;
                            }
                        }
                    } else {
                        aVar.f3749d.f3824n = typedArray.getResourceId(index, -1);
                        aVar2.b(89, aVar.f3749d.f3824n);
                        c cVar2 = aVar.f3749d;
                        if (cVar2.f3824n == -1) {
                            break;
                        } else {
                            cVar2.f3823m = -2;
                            aVar2.b(88, -2);
                            break;
                        }
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3737i.get(index));
                    break;
                case 93:
                    aVar2.b(93, typedArray.getDimensionPixelSize(index, aVar.f3750e.N));
                    break;
                case 94:
                    aVar2.b(94, typedArray.getDimensionPixelSize(index, aVar.f3750e.U));
                    break;
                case 95:
                    A(aVar2, typedArray, index, 0);
                    break;
                case 96:
                    A(aVar2, typedArray, index, 1);
                    break;
                case 97:
                    aVar2.b(97, typedArray.getInt(index, aVar.f3750e.f3800q0));
                    break;
                case 98:
                    if (!p.O0) {
                        if (typedArray.peekValue(index).type != 3) {
                            aVar.f3746a = typedArray.getResourceId(index, aVar.f3746a);
                            break;
                        } else {
                            aVar.f3747b = typedArray.getString(index);
                            break;
                        }
                    } else {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f3746a);
                        aVar.f3746a = resourceId2;
                        if (resourceId2 != -1) {
                            break;
                        } else {
                            aVar.f3747b = typedArray.getString(index);
                            break;
                        }
                    }
                case 99:
                    aVar2.d(99, typedArray.getBoolean(index, aVar.f3750e.f3783i));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3737i.get(index));
                    break;
            }
        }
    }

    /* access modifiers changed from: private */
    public static void H(a aVar, int i10, float f10) {
        if (i10 == 19) {
            aVar.f3750e.f3781h = f10;
        } else if (i10 == 20) {
            aVar.f3750e.f3808y = f10;
        } else if (i10 == 37) {
            aVar.f3750e.f3809z = f10;
        } else if (i10 == 60) {
            aVar.f3751f.f3832b = f10;
        } else if (i10 == 63) {
            aVar.f3750e.D = f10;
        } else if (i10 == 79) {
            aVar.f3749d.f3817g = f10;
        } else if (i10 == 85) {
            aVar.f3749d.f3820j = f10;
        } else if (i10 == 87) {
        } else {
            if (i10 == 39) {
                aVar.f3750e.W = f10;
            } else if (i10 != 40) {
                switch (i10) {
                    case 43:
                        aVar.f3748c.f3828d = f10;
                        return;
                    case 44:
                        e eVar = aVar.f3751f;
                        eVar.f3844n = f10;
                        eVar.f3843m = true;
                        return;
                    case 45:
                        aVar.f3751f.f3833c = f10;
                        return;
                    case 46:
                        aVar.f3751f.f3834d = f10;
                        return;
                    case 47:
                        aVar.f3751f.f3835e = f10;
                        return;
                    case 48:
                        aVar.f3751f.f3836f = f10;
                        return;
                    case 49:
                        aVar.f3751f.f3837g = f10;
                        return;
                    case 50:
                        aVar.f3751f.f3838h = f10;
                        return;
                    case 51:
                        aVar.f3751f.f3840j = f10;
                        return;
                    case 52:
                        aVar.f3751f.f3841k = f10;
                        return;
                    case 53:
                        aVar.f3751f.f3842l = f10;
                        return;
                    default:
                        switch (i10) {
                            case 67:
                                aVar.f3749d.f3819i = f10;
                                return;
                            case 68:
                                aVar.f3748c.f3829e = f10;
                                return;
                            case 69:
                                aVar.f3750e.f3778f0 = f10;
                                return;
                            case 70:
                                aVar.f3750e.f3780g0 = f10;
                                return;
                            default:
                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                return;
                        }
                }
            } else {
                aVar.f3750e.V = f10;
            }
        }
    }

    /* access modifiers changed from: private */
    public static void I(a aVar, int i10, int i11) {
        if (i10 == 6) {
            aVar.f3750e.E = i11;
        } else if (i10 == 7) {
            aVar.f3750e.F = i11;
        } else if (i10 == 8) {
            aVar.f3750e.L = i11;
        } else if (i10 == 27) {
            aVar.f3750e.G = i11;
        } else if (i10 == 28) {
            aVar.f3750e.I = i11;
        } else if (i10 == 41) {
            aVar.f3750e.X = i11;
        } else if (i10 == 42) {
            aVar.f3750e.Y = i11;
        } else if (i10 == 61) {
            aVar.f3750e.B = i11;
        } else if (i10 == 62) {
            aVar.f3750e.C = i11;
        } else if (i10 == 72) {
            aVar.f3750e.f3782h0 = i11;
        } else if (i10 != 73) {
            switch (i10) {
                case 2:
                    aVar.f3750e.K = i11;
                    return;
                case 11:
                    aVar.f3750e.R = i11;
                    return;
                case 12:
                    aVar.f3750e.S = i11;
                    return;
                case 13:
                    aVar.f3750e.O = i11;
                    return;
                case 14:
                    aVar.f3750e.Q = i11;
                    return;
                case 15:
                    aVar.f3750e.T = i11;
                    return;
                case 16:
                    aVar.f3750e.P = i11;
                    return;
                case 17:
                    aVar.f3750e.f3777f = i11;
                    return;
                case 18:
                    aVar.f3750e.f3779g = i11;
                    return;
                case 31:
                    aVar.f3750e.M = i11;
                    return;
                case 34:
                    aVar.f3750e.J = i11;
                    return;
                case 38:
                    aVar.f3746a = i11;
                    return;
                case 64:
                    aVar.f3749d.f3812b = i11;
                    return;
                case 66:
                    aVar.f3749d.f3816f = i11;
                    return;
                case 76:
                    aVar.f3749d.f3815e = i11;
                    return;
                case 78:
                    aVar.f3748c.f3827c = i11;
                    return;
                case 93:
                    aVar.f3750e.N = i11;
                    return;
                case 94:
                    aVar.f3750e.U = i11;
                    return;
                case 97:
                    aVar.f3750e.f3800q0 = i11;
                    return;
                default:
                    switch (i10) {
                        case 21:
                            aVar.f3750e.f3775e = i11;
                            return;
                        case 22:
                            aVar.f3748c.f3826b = i11;
                            return;
                        case 23:
                            aVar.f3750e.f3773d = i11;
                            return;
                        case 24:
                            aVar.f3750e.H = i11;
                            return;
                        default:
                            switch (i10) {
                                case 54:
                                    aVar.f3750e.Z = i11;
                                    return;
                                case 55:
                                    aVar.f3750e.f3768a0 = i11;
                                    return;
                                case 56:
                                    aVar.f3750e.f3770b0 = i11;
                                    return;
                                case 57:
                                    aVar.f3750e.f3772c0 = i11;
                                    return;
                                case 58:
                                    aVar.f3750e.f3774d0 = i11;
                                    return;
                                case 59:
                                    aVar.f3750e.f3776e0 = i11;
                                    return;
                                default:
                                    switch (i10) {
                                        case 82:
                                            aVar.f3749d.f3813c = i11;
                                            return;
                                        case 83:
                                            aVar.f3751f.f3839i = i11;
                                            return;
                                        case 84:
                                            aVar.f3749d.f3821k = i11;
                                            return;
                                        default:
                                            switch (i10) {
                                                case 87:
                                                    return;
                                                case 88:
                                                    aVar.f3749d.f3823m = i11;
                                                    return;
                                                case 89:
                                                    aVar.f3749d.f3824n = i11;
                                                    return;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x");
                                                    return;
                                            }
                                    }
                            }
                    }
            }
        } else {
            aVar.f3750e.f3784i0 = i11;
        }
    }

    /* access modifiers changed from: private */
    public static void J(a aVar, int i10, String str) {
        if (i10 == 5) {
            aVar.f3750e.A = str;
        } else if (i10 == 65) {
            aVar.f3749d.f3814d = str;
        } else if (i10 == 74) {
            b bVar = aVar.f3750e;
            bVar.f3790l0 = str;
            bVar.f3788k0 = null;
        } else if (i10 == 77) {
            aVar.f3750e.f3792m0 = str;
        } else if (i10 == 87) {
        } else {
            if (i10 != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f3749d.f3822l = str;
            }
        }
    }

    /* access modifiers changed from: private */
    public static void K(a aVar, int i10, boolean z10) {
        if (i10 == 44) {
            aVar.f3751f.f3843m = z10;
        } else if (i10 == 75) {
            aVar.f3750e.f3798p0 = z10;
        } else if (i10 == 87) {
        } else {
            if (i10 == 80) {
                aVar.f3750e.f3794n0 = z10;
            } else if (i10 != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f3750e.f3796o0 = z10;
            }
        }
    }

    private String O(int i10) {
        switch (i10) {
            case 1:
                return TtmlNode.LEFT;
            case 2:
                return TtmlNode.RIGHT;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return TtmlNode.START;
            case 7:
                return TtmlNode.END;
            default:
                return AdError.UNDEFINED_DOMAIN;
        }
    }

    public static a k(Context context, XmlPullParser xmlPullParser) {
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(asAttributeSet, i.f3978k3);
        E(context, aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private int[] t(View view, String str) {
        int i10;
        Object designInformation;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < split.length) {
            String trim = split[i11].trim();
            try {
                i10 = h.class.getField(trim).getInt((Object) null);
            } catch (Exception unused) {
                i10 = 0;
            }
            if (i10 == 0) {
                i10 = context.getResources().getIdentifier(trim, TtmlNode.ATTR_ID, context.getPackageName());
            }
            if (i10 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, trim)) != null && (designInformation instanceof Integer)) {
                i10 = ((Integer) designInformation).intValue();
            }
            iArr[i12] = i10;
            i11++;
            i12++;
        }
        if (i12 != split.length) {
            return Arrays.copyOf(iArr, i12);
        }
        return iArr;
    }

    private a u(Context context, AttributeSet attributeSet, boolean z10) {
        int[] iArr;
        a aVar = new a();
        if (z10) {
            iArr = i.f3978k3;
        } else {
            iArr = i.f4082t;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        D(context, aVar, obtainStyledAttributes, z10);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private a v(int i10) {
        if (!this.f3745g.containsKey(Integer.valueOf(i10))) {
            this.f3745g.put(Integer.valueOf(i10), new a());
        }
        return this.f3745g.get(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public static int z(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        if (resourceId == -1) {
            return typedArray.getInt(i10, -1);
        }
        return resourceId;
    }

    public void F(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (!this.f3744f || id2 != -1) {
                if (!this.f3745g.containsKey(Integer.valueOf(id2))) {
                    this.f3745g.put(Integer.valueOf(id2), new a());
                }
                a aVar = this.f3745g.get(Integer.valueOf(id2));
                if (aVar != null) {
                    if (!aVar.f3750e.f3769b) {
                        aVar.g(id2, bVar);
                        if (childAt instanceof b) {
                            aVar.f3750e.f3788k0 = ((b) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                aVar.f3750e.f3798p0 = barrier.getAllowsGoneWidget();
                                aVar.f3750e.f3782h0 = barrier.getType();
                                aVar.f3750e.f3784i0 = barrier.getMargin();
                            }
                        }
                        aVar.f3750e.f3769b = true;
                    }
                    C0035d dVar = aVar.f3748c;
                    if (!dVar.f3825a) {
                        dVar.f3826b = childAt.getVisibility();
                        aVar.f3748c.f3828d = childAt.getAlpha();
                        aVar.f3748c.f3825a = true;
                    }
                    e eVar = aVar.f3751f;
                    if (!eVar.f3831a) {
                        eVar.f3831a = true;
                        eVar.f3832b = childAt.getRotation();
                        aVar.f3751f.f3833c = childAt.getRotationX();
                        aVar.f3751f.f3834d = childAt.getRotationY();
                        aVar.f3751f.f3835e = childAt.getScaleX();
                        aVar.f3751f.f3836f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                            e eVar2 = aVar.f3751f;
                            eVar2.f3837g = pivotX;
                            eVar2.f3838h = pivotY;
                        }
                        aVar.f3751f.f3840j = childAt.getTranslationX();
                        aVar.f3751f.f3841k = childAt.getTranslationY();
                        aVar.f3751f.f3842l = childAt.getTranslationZ();
                        e eVar3 = aVar.f3751f;
                        if (eVar3.f3843m) {
                            eVar3.f3844n = childAt.getElevation();
                        }
                    }
                }
                i10++;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void G(d dVar) {
        for (Integer next : dVar.f3745g.keySet()) {
            int intValue = next.intValue();
            a aVar = dVar.f3745g.get(next);
            if (!this.f3745g.containsKey(Integer.valueOf(intValue))) {
                this.f3745g.put(Integer.valueOf(intValue), new a());
            }
            a aVar2 = this.f3745g.get(Integer.valueOf(intValue));
            if (aVar2 != null) {
                b bVar = aVar2.f3750e;
                if (!bVar.f3769b) {
                    bVar.a(aVar.f3750e);
                }
                C0035d dVar2 = aVar2.f3748c;
                if (!dVar2.f3825a) {
                    dVar2.a(aVar.f3748c);
                }
                e eVar = aVar2.f3751f;
                if (!eVar.f3831a) {
                    eVar.a(aVar.f3751f);
                }
                c cVar = aVar2.f3749d;
                if (!cVar.f3811a) {
                    cVar.a(aVar.f3749d);
                }
                for (String next2 : aVar.f3752g.keySet()) {
                    if (!aVar2.f3752g.containsKey(next2)) {
                        aVar2.f3752g.put(next2, aVar.f3752g.get(next2));
                    }
                }
            }
        }
    }

    public void L(boolean z10) {
        this.f3744f = z10;
    }

    public void M(int i10, float f10) {
        v(i10).f3750e.f3808y = f10;
    }

    public void N(boolean z10) {
        this.f3739a = z10;
    }

    public void g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f3745g.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.c(childAt));
            } else if (this.f3744f && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (this.f3745g.containsKey(Integer.valueOf(id2)) && (aVar = this.f3745g.get(Integer.valueOf(id2))) != null) {
                a.i(childAt, aVar.f3752g);
            }
        }
    }

    public void h(d dVar) {
        for (a next : dVar.f3745g.values()) {
            if (next.f3753h != null) {
                if (next.f3747b != null) {
                    for (Integer intValue : this.f3745g.keySet()) {
                        a w10 = w(intValue.intValue());
                        String str = w10.f3750e.f3792m0;
                        if (str != null && next.f3747b.matches(str)) {
                            next.f3753h.e(w10);
                            w10.f3752g.putAll((HashMap) next.f3752g.clone());
                        }
                    }
                } else {
                    next.f3753h.e(w(next.f3746a));
                }
            }
        }
    }

    public void i(ConstraintLayout constraintLayout) {
        j(constraintLayout, true);
        constraintLayout.setConstraintSet((d) null);
        constraintLayout.requestLayout();
    }

    /* access modifiers changed from: package-private */
    public void j(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f3745g.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f3745g.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.c(childAt));
            } else if (this.f3744f && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (id2 != -1) {
                if (this.f3745g.containsKey(Integer.valueOf(id2))) {
                    hashSet.remove(Integer.valueOf(id2));
                    a aVar = this.f3745g.get(Integer.valueOf(id2));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f3750e.f3786j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            barrier.setType(aVar.f3750e.f3782h0);
                            barrier.setMargin(aVar.f3750e.f3784i0);
                            barrier.setAllowsGoneWidget(aVar.f3750e.f3798p0);
                            b bVar = aVar.f3750e;
                            int[] iArr = bVar.f3788k0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f3790l0;
                                if (str != null) {
                                    bVar.f3788k0 = t(barrier, str);
                                    barrier.setReferencedIds(aVar.f3750e.f3788k0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.b();
                        aVar.e(bVar2);
                        if (z10) {
                            a.i(childAt, aVar.f3752g);
                        }
                        childAt.setLayoutParams(bVar2);
                        C0035d dVar = aVar.f3748c;
                        if (dVar.f3827c == 0) {
                            childAt.setVisibility(dVar.f3826b);
                        }
                        childAt.setAlpha(aVar.f3748c.f3828d);
                        childAt.setRotation(aVar.f3751f.f3832b);
                        childAt.setRotationX(aVar.f3751f.f3833c);
                        childAt.setRotationY(aVar.f3751f.f3834d);
                        childAt.setScaleX(aVar.f3751f.f3835e);
                        childAt.setScaleY(aVar.f3751f.f3836f);
                        e eVar = aVar.f3751f;
                        if (eVar.f3839i != -1) {
                            View findViewById = ((View) childAt.getParent()).findViewById(aVar.f3751f.f3839i);
                            if (findViewById != null) {
                                float top = ((float) (findViewById.getTop() + findViewById.getBottom())) / 2.0f;
                                float left = ((float) (findViewById.getLeft() + findViewById.getRight())) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(left - ((float) childAt.getLeft()));
                                    childAt.setPivotY(top - ((float) childAt.getTop()));
                                }
                            }
                        } else {
                            if (!Float.isNaN(eVar.f3837g)) {
                                childAt.setPivotX(aVar.f3751f.f3837g);
                            }
                            if (!Float.isNaN(aVar.f3751f.f3838h)) {
                                childAt.setPivotY(aVar.f3751f.f3838h);
                            }
                        }
                        childAt.setTranslationX(aVar.f3751f.f3840j);
                        childAt.setTranslationY(aVar.f3751f.f3841k);
                        childAt.setTranslationZ(aVar.f3751f.f3842l);
                        e eVar2 = aVar.f3751f;
                        if (eVar2.f3843m) {
                            childAt.setElevation(eVar2.f3844n);
                        }
                    }
                } else {
                    Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar2 = this.f3745g.get(num);
            if (aVar2 != null) {
                if (aVar2.f3750e.f3786j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f3750e;
                    int[] iArr2 = bVar3.f3788k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f3790l0;
                        if (str2 != null) {
                            bVar3.f3788k0 = t(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f3750e.f3788k0);
                        }
                    }
                    barrier2.setType(aVar2.f3750e.f3782h0);
                    barrier2.setMargin(aVar2.f3750e.f3784i0);
                    ConstraintLayout.b generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.t();
                    aVar2.e(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
                if (aVar2.f3750e.f3767a) {
                    Guideline guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.e(generateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, generateDefaultLayoutParams2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof b) {
                ((b) childAt2).j(constraintLayout);
            }
        }
    }

    public void l(int i10, int i11) {
        a aVar;
        if (this.f3745g.containsKey(Integer.valueOf(i10)) && (aVar = this.f3745g.get(Integer.valueOf(i10))) != null) {
            switch (i11) {
                case 1:
                    b bVar = aVar.f3750e;
                    bVar.f3787k = -1;
                    bVar.f3785j = -1;
                    bVar.H = -1;
                    bVar.O = Integer.MIN_VALUE;
                    return;
                case 2:
                    b bVar2 = aVar.f3750e;
                    bVar2.f3791m = -1;
                    bVar2.f3789l = -1;
                    bVar2.I = -1;
                    bVar2.Q = Integer.MIN_VALUE;
                    return;
                case 3:
                    b bVar3 = aVar.f3750e;
                    bVar3.f3795o = -1;
                    bVar3.f3793n = -1;
                    bVar3.J = 0;
                    bVar3.P = Integer.MIN_VALUE;
                    return;
                case 4:
                    b bVar4 = aVar.f3750e;
                    bVar4.f3797p = -1;
                    bVar4.f3799q = -1;
                    bVar4.K = 0;
                    bVar4.R = Integer.MIN_VALUE;
                    return;
                case 5:
                    b bVar5 = aVar.f3750e;
                    bVar5.f3801r = -1;
                    bVar5.f3802s = -1;
                    bVar5.f3803t = -1;
                    bVar5.N = 0;
                    bVar5.U = Integer.MIN_VALUE;
                    return;
                case 6:
                    b bVar6 = aVar.f3750e;
                    bVar6.f3804u = -1;
                    bVar6.f3805v = -1;
                    bVar6.M = 0;
                    bVar6.T = Integer.MIN_VALUE;
                    return;
                case 7:
                    b bVar7 = aVar.f3750e;
                    bVar7.f3806w = -1;
                    bVar7.f3807x = -1;
                    bVar7.L = 0;
                    bVar7.S = Integer.MIN_VALUE;
                    return;
                case 8:
                    b bVar8 = aVar.f3750e;
                    bVar8.D = -1.0f;
                    bVar8.C = -1;
                    bVar8.B = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void m(Context context, int i10) {
        n((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void n(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f3745g.clear();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (!this.f3744f || id2 != -1) {
                if (!this.f3745g.containsKey(Integer.valueOf(id2))) {
                    this.f3745g.put(Integer.valueOf(id2), new a());
                }
                a aVar = this.f3745g.get(Integer.valueOf(id2));
                if (aVar != null) {
                    aVar.f3752g = a.b(this.f3743e, childAt);
                    aVar.g(id2, bVar);
                    aVar.f3748c.f3826b = childAt.getVisibility();
                    aVar.f3748c.f3828d = childAt.getAlpha();
                    aVar.f3751f.f3832b = childAt.getRotation();
                    aVar.f3751f.f3833c = childAt.getRotationX();
                    aVar.f3751f.f3834d = childAt.getRotationY();
                    aVar.f3751f.f3835e = childAt.getScaleX();
                    aVar.f3751f.f3836f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                        e eVar = aVar.f3751f;
                        eVar.f3837g = pivotX;
                        eVar.f3838h = pivotY;
                    }
                    aVar.f3751f.f3840j = childAt.getTranslationX();
                    aVar.f3751f.f3841k = childAt.getTranslationY();
                    aVar.f3751f.f3842l = childAt.getTranslationZ();
                    e eVar2 = aVar.f3751f;
                    if (eVar2.f3843m) {
                        eVar2.f3844n = childAt.getElevation();
                    }
                    if (childAt instanceof Barrier) {
                        Barrier barrier = (Barrier) childAt;
                        aVar.f3750e.f3798p0 = barrier.getAllowsGoneWidget();
                        aVar.f3750e.f3788k0 = barrier.getReferencedIds();
                        aVar.f3750e.f3782h0 = barrier.getType();
                        aVar.f3750e.f3784i0 = barrier.getMargin();
                    }
                }
                i10++;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void o(d dVar) {
        this.f3745g.clear();
        for (Integer next : dVar.f3745g.keySet()) {
            a aVar = dVar.f3745g.get(next);
            if (aVar != null) {
                this.f3745g.put(next, aVar.clone());
            }
        }
    }

    public void p(e eVar) {
        int childCount = eVar.getChildCount();
        this.f3745g.clear();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = eVar.getChildAt(i10);
            e.a aVar = (e.a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (!this.f3744f || id2 != -1) {
                if (!this.f3745g.containsKey(Integer.valueOf(id2))) {
                    this.f3745g.put(Integer.valueOf(id2), new a());
                }
                a aVar2 = this.f3745g.get(Integer.valueOf(id2));
                if (aVar2 != null) {
                    if (childAt instanceof b) {
                        aVar2.i((b) childAt, id2, aVar);
                    }
                    aVar2.h(id2, aVar);
                }
                i10++;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void q(int i10, int i11, int i12, int i13) {
        if (!this.f3745g.containsKey(Integer.valueOf(i10))) {
            this.f3745g.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f3745g.get(Integer.valueOf(i10));
        if (aVar != null) {
            switch (i11) {
                case 1:
                    if (i13 == 1) {
                        b bVar = aVar.f3750e;
                        bVar.f3785j = i12;
                        bVar.f3787k = -1;
                        return;
                    } else if (i13 == 2) {
                        b bVar2 = aVar.f3750e;
                        bVar2.f3787k = i12;
                        bVar2.f3785j = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("left to " + O(i13) + " undefined");
                    }
                case 2:
                    if (i13 == 1) {
                        b bVar3 = aVar.f3750e;
                        bVar3.f3789l = i12;
                        bVar3.f3791m = -1;
                        return;
                    } else if (i13 == 2) {
                        b bVar4 = aVar.f3750e;
                        bVar4.f3791m = i12;
                        bVar4.f3789l = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                case 3:
                    if (i13 == 3) {
                        b bVar5 = aVar.f3750e;
                        bVar5.f3793n = i12;
                        bVar5.f3795o = -1;
                        bVar5.f3801r = -1;
                        bVar5.f3802s = -1;
                        bVar5.f3803t = -1;
                        return;
                    } else if (i13 == 4) {
                        b bVar6 = aVar.f3750e;
                        bVar6.f3795o = i12;
                        bVar6.f3793n = -1;
                        bVar6.f3801r = -1;
                        bVar6.f3802s = -1;
                        bVar6.f3803t = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                case 4:
                    if (i13 == 4) {
                        b bVar7 = aVar.f3750e;
                        bVar7.f3799q = i12;
                        bVar7.f3797p = -1;
                        bVar7.f3801r = -1;
                        bVar7.f3802s = -1;
                        bVar7.f3803t = -1;
                        return;
                    } else if (i13 == 3) {
                        b bVar8 = aVar.f3750e;
                        bVar8.f3797p = i12;
                        bVar8.f3799q = -1;
                        bVar8.f3801r = -1;
                        bVar8.f3802s = -1;
                        bVar8.f3803t = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                case 5:
                    if (i13 == 5) {
                        b bVar9 = aVar.f3750e;
                        bVar9.f3801r = i12;
                        bVar9.f3799q = -1;
                        bVar9.f3797p = -1;
                        bVar9.f3793n = -1;
                        bVar9.f3795o = -1;
                        return;
                    } else if (i13 == 3) {
                        b bVar10 = aVar.f3750e;
                        bVar10.f3802s = i12;
                        bVar10.f3799q = -1;
                        bVar10.f3797p = -1;
                        bVar10.f3793n = -1;
                        bVar10.f3795o = -1;
                        return;
                    } else if (i13 == 4) {
                        b bVar11 = aVar.f3750e;
                        bVar11.f3803t = i12;
                        bVar11.f3799q = -1;
                        bVar11.f3797p = -1;
                        bVar11.f3793n = -1;
                        bVar11.f3795o = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                case 6:
                    if (i13 == 6) {
                        b bVar12 = aVar.f3750e;
                        bVar12.f3805v = i12;
                        bVar12.f3804u = -1;
                        return;
                    } else if (i13 == 7) {
                        b bVar13 = aVar.f3750e;
                        bVar13.f3804u = i12;
                        bVar13.f3805v = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                case 7:
                    if (i13 == 7) {
                        b bVar14 = aVar.f3750e;
                        bVar14.f3807x = i12;
                        bVar14.f3806w = -1;
                        return;
                    } else if (i13 == 6) {
                        b bVar15 = aVar.f3750e;
                        bVar15.f3806w = i12;
                        bVar15.f3807x = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                default:
                    throw new IllegalArgumentException(O(i11) + " to " + O(i13) + " unknown");
            }
        }
    }

    public void r(int i10, int i11, int i12, int i13, int i14) {
        if (!this.f3745g.containsKey(Integer.valueOf(i10))) {
            this.f3745g.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f3745g.get(Integer.valueOf(i10));
        if (aVar != null) {
            switch (i11) {
                case 1:
                    if (i13 == 1) {
                        b bVar = aVar.f3750e;
                        bVar.f3785j = i12;
                        bVar.f3787k = -1;
                    } else if (i13 == 2) {
                        b bVar2 = aVar.f3750e;
                        bVar2.f3787k = i12;
                        bVar2.f3785j = -1;
                    } else {
                        throw new IllegalArgumentException("Left to " + O(i13) + " undefined");
                    }
                    aVar.f3750e.H = i14;
                    return;
                case 2:
                    if (i13 == 1) {
                        b bVar3 = aVar.f3750e;
                        bVar3.f3789l = i12;
                        bVar3.f3791m = -1;
                    } else if (i13 == 2) {
                        b bVar4 = aVar.f3750e;
                        bVar4.f3791m = i12;
                        bVar4.f3789l = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                    aVar.f3750e.I = i14;
                    return;
                case 3:
                    if (i13 == 3) {
                        b bVar5 = aVar.f3750e;
                        bVar5.f3793n = i12;
                        bVar5.f3795o = -1;
                        bVar5.f3801r = -1;
                        bVar5.f3802s = -1;
                        bVar5.f3803t = -1;
                    } else if (i13 == 4) {
                        b bVar6 = aVar.f3750e;
                        bVar6.f3795o = i12;
                        bVar6.f3793n = -1;
                        bVar6.f3801r = -1;
                        bVar6.f3802s = -1;
                        bVar6.f3803t = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                    aVar.f3750e.J = i14;
                    return;
                case 4:
                    if (i13 == 4) {
                        b bVar7 = aVar.f3750e;
                        bVar7.f3799q = i12;
                        bVar7.f3797p = -1;
                        bVar7.f3801r = -1;
                        bVar7.f3802s = -1;
                        bVar7.f3803t = -1;
                    } else if (i13 == 3) {
                        b bVar8 = aVar.f3750e;
                        bVar8.f3797p = i12;
                        bVar8.f3799q = -1;
                        bVar8.f3801r = -1;
                        bVar8.f3802s = -1;
                        bVar8.f3803t = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                    aVar.f3750e.K = i14;
                    return;
                case 5:
                    if (i13 == 5) {
                        b bVar9 = aVar.f3750e;
                        bVar9.f3801r = i12;
                        bVar9.f3799q = -1;
                        bVar9.f3797p = -1;
                        bVar9.f3793n = -1;
                        bVar9.f3795o = -1;
                        return;
                    } else if (i13 == 3) {
                        b bVar10 = aVar.f3750e;
                        bVar10.f3802s = i12;
                        bVar10.f3799q = -1;
                        bVar10.f3797p = -1;
                        bVar10.f3793n = -1;
                        bVar10.f3795o = -1;
                        return;
                    } else if (i13 == 4) {
                        b bVar11 = aVar.f3750e;
                        bVar11.f3803t = i12;
                        bVar11.f3799q = -1;
                        bVar11.f3797p = -1;
                        bVar11.f3793n = -1;
                        bVar11.f3795o = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                case 6:
                    if (i13 == 6) {
                        b bVar12 = aVar.f3750e;
                        bVar12.f3805v = i12;
                        bVar12.f3804u = -1;
                    } else if (i13 == 7) {
                        b bVar13 = aVar.f3750e;
                        bVar13.f3804u = i12;
                        bVar13.f3805v = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                    aVar.f3750e.M = i14;
                    return;
                case 7:
                    if (i13 == 7) {
                        b bVar14 = aVar.f3750e;
                        bVar14.f3807x = i12;
                        bVar14.f3806w = -1;
                    } else if (i13 == 6) {
                        b bVar15 = aVar.f3750e;
                        bVar15.f3806w = i12;
                        bVar15.f3807x = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + O(i13) + " undefined");
                    }
                    aVar.f3750e.L = i14;
                    return;
                default:
                    throw new IllegalArgumentException(O(i11) + " to " + O(i13) + " unknown");
            }
        }
    }

    public void s(int i10, int i11, int i12, float f10) {
        b bVar = v(i10).f3750e;
        bVar.B = i11;
        bVar.C = i12;
        bVar.D = f10;
    }

    public a w(int i10) {
        if (this.f3745g.containsKey(Integer.valueOf(i10))) {
            return this.f3745g.get(Integer.valueOf(i10));
        }
        return null;
    }

    public void x(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a u10 = u(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        u10.f3750e.f3767a = true;
                    }
                    this.f3745g.put(Integer.valueOf(u10.f3746a), u10);
                }
            }
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:115:0x01cb, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void y(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            r9 = this;
            int r0 = r11.getEventType()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1 = 0
            r2 = r1
        L_0x0006:
            r3 = 1
            if (r0 == r3) goto L_0x01da
            if (r0 == 0) goto L_0x01c8
            r4 = -1
            r5 = 3
            r6 = 2
            r7 = 0
            if (r0 == r6) goto L_0x0067
            if (r0 == r5) goto L_0x0015
            goto L_0x01cb
        L_0x0015:
            java.lang.String r0 = r11.getName()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.util.Locale r8 = java.util.Locale.ROOT     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r0 = r0.toLowerCase(r8)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r8 = r0.hashCode()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            switch(r8) {
                case -2075718416: goto L_0x0045;
                case -190376483: goto L_0x003b;
                case 426575017: goto L_0x0031;
                case 2146106725: goto L_0x0027;
                default: goto L_0x0026;
            }     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0026:
            goto L_0x004e
        L_0x0027:
            java.lang.String r8 = "constraintset"
            boolean r0 = r0.equals(r8)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x004e
            r4 = 0
            goto L_0x004e
        L_0x0031:
            java.lang.String r7 = "constraintoverride"
            boolean r0 = r0.equals(r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x004e
            r4 = 2
            goto L_0x004e
        L_0x003b:
            java.lang.String r7 = "constraint"
            boolean r0 = r0.equals(r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x004e
            r4 = 1
            goto L_0x004e
        L_0x0045:
            java.lang.String r7 = "guideline"
            boolean r0 = r0.equals(r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x004e
            r4 = 3
        L_0x004e:
            if (r4 == 0) goto L_0x0066
            if (r4 == r3) goto L_0x0058
            if (r4 == r6) goto L_0x0058
            if (r4 == r5) goto L_0x0058
            goto L_0x01cb
        L_0x0058:
            java.util.HashMap<java.lang.Integer, androidx.constraintlayout.widget.d$a> r0 = r9.f3745g     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r3 = r2.f3746a     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.put(r3, r2)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r2 = r1
            goto L_0x01cb
        L_0x0066:
            return
        L_0x0067:
            java.lang.String r0 = r11.getName()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r8 = r0.hashCode()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            switch(r8) {
                case -2025855158: goto L_0x00d0;
                case -1984451626: goto L_0x00c6;
                case -1962203927: goto L_0x00bc;
                case -1269513683: goto L_0x00b2;
                case -1238332596: goto L_0x00a8;
                case -71750448: goto L_0x009e;
                case 366511058: goto L_0x0093;
                case 1331510167: goto L_0x0089;
                case 1791837707: goto L_0x007e;
                case 1803088381: goto L_0x0074;
                default: goto L_0x0072;
            }     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0072:
            goto L_0x00d9
        L_0x0074:
            java.lang.String r5 = "Constraint"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 0
            goto L_0x00d9
        L_0x007e:
            java.lang.String r5 = "CustomAttribute"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 8
            goto L_0x00d9
        L_0x0089:
            java.lang.String r6 = "Barrier"
            boolean r0 = r0.equals(r6)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 3
            goto L_0x00d9
        L_0x0093:
            java.lang.String r5 = "CustomMethod"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 9
            goto L_0x00d9
        L_0x009e:
            java.lang.String r5 = "Guideline"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 2
            goto L_0x00d9
        L_0x00a8:
            java.lang.String r5 = "Transform"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 5
            goto L_0x00d9
        L_0x00b2:
            java.lang.String r5 = "PropertySet"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 4
            goto L_0x00d9
        L_0x00bc:
            java.lang.String r5 = "ConstraintOverride"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 1
            goto L_0x00d9
        L_0x00c6:
            java.lang.String r5 = "Motion"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 7
            goto L_0x00d9
        L_0x00d0:
            java.lang.String r5 = "Layout"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 6
        L_0x00d9:
            java.lang.String r0 = "XML parser error must be within a Constraint "
            switch(r4) {
                case 0: goto L_0x01be;
                case 1: goto L_0x01b5;
                case 2: goto L_0x01a6;
                case 3: goto L_0x0199;
                case 4: goto L_0x0174;
                case 5: goto L_0x014e;
                case 6: goto L_0x0128;
                case 7: goto L_0x0102;
                case 8: goto L_0x00e0;
                case 9: goto L_0x00e0;
                default: goto L_0x00de;
            }
        L_0x00de:
            goto L_0x01cb
        L_0x00e0:
            if (r2 == 0) goto L_0x00e9
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r2.f3752g     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.a.h(r10, r11, r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x00e9:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0102:
            if (r2 == 0) goto L_0x010f
            androidx.constraintlayout.widget.d$c r0 = r2.f3749d     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.b(r10, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x010f:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0128:
            if (r2 == 0) goto L_0x0135
            androidx.constraintlayout.widget.d$b r0 = r2.f3750e     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.b(r10, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x0135:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x014e:
            if (r2 == 0) goto L_0x015b
            androidx.constraintlayout.widget.d$e r0 = r2.f3751f     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.b(r10, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x015b:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0174:
            if (r2 == 0) goto L_0x0180
            androidx.constraintlayout.widget.d$d r0 = r2.f3748c     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.b(r10, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x0180:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0199:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.d$a r0 = r9.u(r10, r0, r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.d$b r2 = r0.f3750e     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r2.f3786j0 = r3     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01c6
        L_0x01a6:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.d$a r0 = r9.u(r10, r0, r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.d$b r2 = r0.f3750e     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r2.f3767a = r3     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r2.f3769b = r3     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01c6
        L_0x01b5:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.d$a r0 = r9.u(r10, r0, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01c6
        L_0x01be:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.d$a r0 = r9.u(r10, r0, r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x01c6:
            r2 = r0
            goto L_0x01cb
        L_0x01c8:
            r11.getName()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x01cb:
            int r0 = r11.next()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x0006
        L_0x01d1:
            r10 = move-exception
            r10.printStackTrace()
            goto L_0x01da
        L_0x01d6:
            r10 = move-exception
            r10.printStackTrace()
        L_0x01da:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.d.y(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }
}
