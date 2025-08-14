package j6;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import r5.j;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f11809a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f11810b = new HashMap();

    private static class a<T, R> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f11811a;

        /* renamed from: b  reason: collision with root package name */
        final Class<R> f11812b;

        /* renamed from: c  reason: collision with root package name */
        final j<T, R> f11813c;

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, j<T, R> jVar) {
            this.f11811a = cls;
            this.f11812b = cls2;
            this.f11813c = jVar;
        }

        public boolean a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            if (!this.f11811a.isAssignableFrom(cls) || !cls2.isAssignableFrom(this.f11812b)) {
                return false;
            }
            return true;
        }
    }

    @NonNull
    private synchronized List<a<?, ?>> c(@NonNull String str) {
        List<a<?, ?>> list;
        if (!this.f11809a.contains(str)) {
            this.f11809a.add(str);
        }
        list = this.f11810b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f11810b.put(str, list);
        }
        return list;
    }

    public synchronized <T, R> void a(@NonNull String str, @NonNull j<T, R> jVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        c(str).add(new a(cls, cls2, jVar));
    }

    @NonNull
    public synchronized <T, R> List<j<T, R>> b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f11809a) {
            List<a> list = this.f11810b.get(str);
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f11813c);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public synchronized <T, R> List<Class<R>> d(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f11809a) {
            List<a> list = this.f11810b.get(str);
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f11812b)) {
                        arrayList.add(aVar.f11812b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(@NonNull List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>(this.f11809a);
        this.f11809a.clear();
        this.f11809a.addAll(list);
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f11809a.add(str);
            }
        }
    }
}
