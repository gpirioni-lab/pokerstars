package y5;

import androidx.annotation.NonNull;
import com.bumptech.glide.f;
import r5.h;
import s5.d;
import y5.n;

public class v<Model> implements n<Model, Model> {

    /* renamed from: a  reason: collision with root package name */
    private static final v<?> f16330a = new v<>();

    public static class a<Model> implements o<Model, Model> {

        /* renamed from: a  reason: collision with root package name */
        private static final a<?> f16331a = new a<>();

        public static <T> a<T> a() {
            return f16331a;
        }

        @NonNull
        public n<Model, Model> b(r rVar) {
            return v.c();
        }
    }

    private static class b<Model> implements d<Model> {

        /* renamed from: a  reason: collision with root package name */
        private final Model f16332a;

        b(Model model) {
            this.f16332a = model;
        }

        @NonNull
        public Class<Model> a() {
            return this.f16332a.getClass();
        }

        public void b() {
        }

        public void cancel() {
        }

        public void d(@NonNull f fVar, @NonNull d.a<? super Model> aVar) {
            aVar.f(this.f16332a);
        }

        @NonNull
        public r5.a e() {
            return r5.a.LOCAL;
        }
    }

    public static <T> v<T> c() {
        return f16330a;
    }

    public boolean a(@NonNull Model model) {
        return true;
    }

    public n.a<Model> b(@NonNull Model model, int i10, int i11, @NonNull h hVar) {
        return new n.a<>(new m6.b(model), new b(model));
    }
}
