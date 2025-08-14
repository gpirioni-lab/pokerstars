package yo;

import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;
import rj.m;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private m f47091a;

    /* renamed from: b  reason: collision with root package name */
    private int f47092b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f47093c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f47094d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f47095e = 0;

    /* renamed from: f  reason: collision with root package name */
    private transient long f47096f = 0;

    /* renamed from: g  reason: collision with root package name */
    private transient uj.b f47097g;

    /* renamed from: h  reason: collision with root package name */
    private transient uj.b f47098h;

    /* renamed from: i  reason: collision with root package name */
    private a f47099i;

    /* renamed from: j  reason: collision with root package name */
    private b f47100j;

    public interface a {
        void a();
    }

    public interface b {
        void a(String str);
    }

    public c(b bVar, @Nullable a aVar) {
        this.f47099i = aVar;
        this.f47100j = bVar;
    }

    private void c() {
        uj.b bVar = this.f47097g;
        if (bVar != null) {
            bVar.dispose();
        }
        j();
    }

    private void d() {
        this.f47096f = System.currentTimeMillis();
        uj.b bVar = this.f47098h;
        if (bVar != null) {
            bVar.dispose();
        }
        k();
    }

    /* access modifiers changed from: private */
    public void e() {
        if (this.f47092b > 0) {
            if (this.f47096f < System.currentTimeMillis() - ((long) (this.f47092b * 3))) {
                a aVar = this.f47099i;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            }
            this.f47096f = System.currentTimeMillis();
        }
    }

    private void i(String str) {
        if (str != null) {
            String[] split = str.split(",");
            int i10 = this.f47095e;
            if (i10 > 0) {
                this.f47093c = Math.max(i10, Integer.parseInt(split[1]));
            }
            int i11 = this.f47094d;
            if (i11 > 0) {
                this.f47092b = Math.max(i11, Integer.parseInt(split[0]));
            }
        }
        if (this.f47093c > 0 || this.f47092b > 0) {
            this.f47091a = ok.a.b();
            if (this.f47093c > 0) {
                j();
            }
            if (this.f47092b > 0) {
                k();
                this.f47096f = System.currentTimeMillis();
            }
        }
    }

    private void j() {
        m mVar;
        if (this.f47093c > 0 && (mVar = this.f47091a) != null) {
            this.f47097g = mVar.c(new a(this), (long) this.f47093c, TimeUnit.MILLISECONDS);
        }
    }

    private void k() {
        if (this.f47092b > 0 && this.f47091a != null) {
            System.currentTimeMillis();
            this.f47098h = this.f47091a.c(new b(this), (long) this.f47092b, TimeUnit.MILLISECONDS);
        }
    }

    /* access modifiers changed from: private */
    public void l() {
        this.f47100j.a("\r\n");
        j();
    }

    public boolean f(zo.c cVar) {
        String e10 = cVar.e();
        e10.hashCode();
        char c10 = 65535;
        switch (e10.hashCode()) {
            case -2087582999:
                if (e10.equals("CONNECTED")) {
                    c10 = 0;
                    break;
                }
                break;
            case 2541448:
                if (e10.equals("SEND")) {
                    c10 = 1;
                    break;
                }
                break;
            case 433141802:
                if (e10.equals("UNKNOWN")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1672907751:
                if (e10.equals("MESSAGE")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i(cVar.b("heart-beat"));
                break;
            case 1:
                c();
                break;
            case 2:
                if ("\n".equals(cVar.d())) {
                    d();
                    return false;
                }
                break;
            case 3:
                d();
                break;
        }
        return true;
    }

    public int g() {
        return this.f47095e;
    }

    public int h() {
        return this.f47094d;
    }

    public void m(int i10) {
        this.f47095e = i10;
    }

    public void n(int i10) {
        this.f47094d = i10;
    }

    public void o() {
        uj.b bVar = this.f47097g;
        if (bVar != null) {
            bVar.dispose();
        }
        uj.b bVar2 = this.f47098h;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        this.f47096f = 0;
    }
}
