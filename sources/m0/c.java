package m0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.y1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequiresApi
public final class c extends y1<b> {

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<b> f12227a = new ArrayList();

        a(List<b> list) {
            for (b add : list) {
                this.f12227a.add(add);
            }
        }

        public void a() {
            for (b a10 : this.f12227a) {
                a10.a();
            }
        }

        @NonNull
        public List<q0> b() {
            ArrayList arrayList = new ArrayList();
            for (b b10 : this.f12227a) {
                q0 b11 = b10.b();
                if (b11 != null) {
                    arrayList.add(b11);
                }
            }
            return arrayList;
        }

        @NonNull
        public List<q0> c() {
            ArrayList arrayList = new ArrayList();
            for (b c10 : this.f12227a) {
                q0 c11 = c10.c();
                if (c11 != null) {
                    arrayList.add(c11);
                }
            }
            return arrayList;
        }

        @NonNull
        public List<q0> d() {
            ArrayList arrayList = new ArrayList();
            for (b d10 : this.f12227a) {
                q0 d11 = d10.d();
                if (d11 != null) {
                    arrayList.add(d11);
                }
            }
            return arrayList;
        }

        @NonNull
        public List<q0> e() {
            ArrayList arrayList = new ArrayList();
            for (b e10 : this.f12227a) {
                q0 e11 = e10.e();
                if (e11 != null) {
                    arrayList.add(e11);
                }
            }
            return arrayList;
        }
    }

    public c(@NonNull b... bVarArr) {
        a(Arrays.asList(bVarArr));
    }

    @NonNull
    public static c e() {
        return new c(new b[0]);
    }

    @NonNull
    /* renamed from: b */
    public y1<b> clone() {
        c e10 = e();
        e10.a(c());
        return e10;
    }

    @NonNull
    public a d() {
        return new a(c());
    }
}
