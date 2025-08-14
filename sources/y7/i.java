package y7;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.liveperson.infra.d;
import com.liveperson.infra.r;
import k7.a;

public class i {

    /* renamed from: b  reason: collision with root package name */
    protected static i f18946b;

    /* renamed from: a  reason: collision with root package name */
    protected k f18947a;

    protected i() {
    }

    public static i b() {
        if (f18946b == null) {
            synchronized (i.class) {
                if (f18946b == null) {
                    f18946b = new i();
                }
            }
        }
        return f18946b;
    }

    private void e() {
        if (this.f18947a == null) {
            this.f18947a = new k();
        }
    }

    public Fragment a(String str, a aVar, d dVar) {
        return this.f18947a.d(str, aVar, dVar);
    }

    public k c() {
        return this.f18947a;
    }

    public synchronized void d(Context context, l lVar) {
        e();
        this.f18947a.f(context, lVar);
    }

    public boolean f() {
        k kVar = this.f18947a;
        return kVar != null && kVar.g();
    }

    public void g(Context context, l lVar, boolean z10, r rVar, l7.d dVar) {
        e();
        this.f18947a.i(context, lVar, z10, rVar, dVar);
    }

    public void h(String str) {
        this.f18947a.j(str);
    }
}
