package y5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n6.j;
import r5.h;
import s5.d;
import y5.n;

class q<Model, Data> implements n<Model, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final List<n<Model, Data>> f16304a;

    /* renamed from: b  reason: collision with root package name */
    private final f<List<Throwable>> f16305b;

    static class a<Data> implements d<Data>, d.a<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final List<d<Data>> f16306a;

        /* renamed from: b  reason: collision with root package name */
        private final f<List<Throwable>> f16307b;

        /* renamed from: c  reason: collision with root package name */
        private int f16308c = 0;

        /* renamed from: d  reason: collision with root package name */
        private com.bumptech.glide.f f16309d;

        /* renamed from: e  reason: collision with root package name */
        private d.a<? super Data> f16310e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private List<Throwable> f16311f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f16312g;

        a(@NonNull List<d<Data>> list, @NonNull f<List<Throwable>> fVar) {
            this.f16307b = fVar;
            j.c(list);
            this.f16306a = list;
        }

        private void g() {
            if (!this.f16312g) {
                if (this.f16308c < this.f16306a.size() - 1) {
                    this.f16308c++;
                    d(this.f16309d, this.f16310e);
                    return;
                }
                j.d(this.f16311f);
                this.f16310e.c(new u5.q("Fetch failed", (List<Throwable>) new ArrayList(this.f16311f)));
            }
        }

        @NonNull
        public Class<Data> a() {
            return this.f16306a.get(0).a();
        }

        public void b() {
            List<Throwable> list = this.f16311f;
            if (list != null) {
                this.f16307b.a(list);
            }
            this.f16311f = null;
            for (d<Data> b10 : this.f16306a) {
                b10.b();
            }
        }

        public void c(@NonNull Exception exc) {
            ((List) j.d(this.f16311f)).add(exc);
            g();
        }

        public void cancel() {
            this.f16312g = true;
            for (d<Data> cancel : this.f16306a) {
                cancel.cancel();
            }
        }

        public void d(@NonNull com.bumptech.glide.f fVar, @NonNull d.a<? super Data> aVar) {
            this.f16309d = fVar;
            this.f16310e = aVar;
            this.f16311f = this.f16307b.acquire();
            this.f16306a.get(this.f16308c).d(fVar, this);
            if (this.f16312g) {
                cancel();
            }
        }

        @NonNull
        public r5.a e() {
            return this.f16306a.get(0).e();
        }

        public void f(@Nullable Data data) {
            if (data != null) {
                this.f16310e.f(data);
            } else {
                g();
            }
        }
    }

    q(@NonNull List<n<Model, Data>> list, @NonNull f<List<Throwable>> fVar) {
        this.f16304a = list;
        this.f16305b = fVar;
    }

    public boolean a(@NonNull Model model) {
        for (n<Model, Data> a10 : this.f16304a) {
            if (a10.a(model)) {
                return true;
            }
        }
        return false;
    }

    public n.a<Data> b(@NonNull Model model, int i10, int i11, @NonNull h hVar) {
        n.a b10;
        int size = this.f16304a.size();
        ArrayList arrayList = new ArrayList(size);
        r5.f fVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            n nVar = this.f16304a.get(i12);
            if (nVar.a(model) && (b10 = nVar.b(model, i10, i11, hVar)) != null) {
                fVar = b10.f16297a;
                arrayList.add(b10.f16299c);
            }
        }
        if (arrayList.isEmpty() || fVar == null) {
            return null;
        }
        return new n.a<>(fVar, new a(arrayList, this.f16305b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f16304a.toArray()) + '}';
    }
}
