package r1;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.p;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class b extends n1.e {

    static class a extends b {
        a() {
        }

        public void i(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    /* renamed from: r1.b$b  reason: collision with other inner class name */
    static class C0194b extends b {

        /* renamed from: h  reason: collision with root package name */
        float[] f14191h = new float[1];

        /* renamed from: i  reason: collision with root package name */
        protected androidx.constraintlayout.widget.a f14192i;

        C0194b() {
        }

        /* access modifiers changed from: protected */
        public void b(Object obj) {
            this.f14192i = (androidx.constraintlayout.widget.a) obj;
        }

        public void i(View view, float f10) {
            this.f14191h[0] = a(f10);
            a.b(this.f14192i, view, this.f14191h);
        }
    }

    static class c extends b {
        c() {
        }

        public void i(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    public static class d extends b {
        public void i(View view, float f10) {
        }

        public void j(View view, float f10, double d10, double d11) {
            view.setRotation(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }
    }

    static class e extends b {

        /* renamed from: h  reason: collision with root package name */
        boolean f14193h = false;

        e() {
        }

        public void i(View view, float f10) {
            if (view instanceof p) {
                ((p) view).setProgress(a(f10));
            } else if (!this.f14193h) {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", new Class[]{Float.TYPE});
                } catch (NoSuchMethodException unused) {
                    this.f14193h = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, new Object[]{Float.valueOf(a(f10))});
                    } catch (IllegalAccessException e10) {
                        Log.e("ViewOscillator", "unable to setProgress", e10);
                    } catch (InvocationTargetException e11) {
                        Log.e("ViewOscillator", "unable to setProgress", e11);
                    }
                }
            }
        }
    }

    static class f extends b {
        f() {
        }

        public void i(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    static class g extends b {
        g() {
        }

        public void i(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    static class h extends b {
        h() {
        }

        public void i(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    static class i extends b {
        i() {
        }

        public void i(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    static class j extends b {
        j() {
        }

        public void i(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    static class k extends b {
        k() {
        }

        public void i(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    static class l extends b {
        l() {
        }

        public void i(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    static class m extends b {
        m() {
        }

        public void i(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public static b h(String str) {
        if (str.startsWith("CUSTOM")) {
            return new C0194b();
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c10 = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c10 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c10 = 7;
                    break;
                }
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c10 = 8;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c10 = 9;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c10 = 10;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c10 = 11;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c10 = 12;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c10 = 13;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new g();
            case 1:
                return new h();
            case 2:
                return new k();
            case 3:
                return new l();
            case 4:
                return new m();
            case 5:
                return new e();
            case 6:
                return new i();
            case 7:
                return new j();
            case 8:
                return new a();
            case 9:
                return new f();
            case 10:
                return new c();
            case 11:
                return new d();
            case 12:
                return new a();
            case 13:
                return new a();
            default:
                return null;
        }
    }

    public abstract void i(View view, float f10);
}
