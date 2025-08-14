package s9;

import com.liveperson.infra.i;
import java.util.ArrayList;

public class n0<T> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public boolean f27918a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f27919b = 0;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final c<T> f27920c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<T> f27921d;

    public class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f27922a;

        /* access modifiers changed from: private */
        public /* synthetic */ void b(Object obj) {
            d(obj, true);
        }

        private void d(T t10, boolean z10) {
            if (n0.this.f27918a || this.f27922a) {
                return;
            }
            if (n0.this.f27919b != 1 || z10) {
                this.f27922a = true;
                n0.this.f27921d.add(t10);
                n0.c(n0.this);
                if (n0.this.f27919b == 0) {
                    n0.this.f27920c.a(n0.this.f27921d);
                    return;
                }
                return;
            }
            i.instance.getApplicationHandler().postDelayed(new o0(this, t10), 100);
        }

        public void c(T t10) {
            d(t10, false);
        }

        private b() {
            this.f27922a = false;
        }
    }

    public interface c<T> {
        void a(ArrayList<T> arrayList);
    }

    public n0(c<T> cVar) {
        this.f27920c = cVar;
        this.f27921d = new ArrayList<>();
        this.f27918a = false;
    }

    static /* synthetic */ int c(n0 n0Var) {
        int i10 = n0Var.f27919b;
        n0Var.f27919b = i10 - 1;
        return i10;
    }

    public n0<T>.b f() {
        this.f27919b++;
        return new b();
    }
}
