package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

@RequiresApi
public final class v {
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public static final v f2784b = new a().d(0).b();
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public static final v f2785c = new a().d(1).b();

    /* renamed from: a  reason: collision with root package name */
    private LinkedHashSet<s> f2786a;

    v(LinkedHashSet<s> linkedHashSet) {
        this.f2786a = linkedHashSet;
    }

    @NonNull
    public LinkedHashSet<j0> a(@NonNull LinkedHashSet<j0> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<j0> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        List<t> b10 = b(arrayList);
        LinkedHashSet<j0> linkedHashSet2 = new LinkedHashSet<>();
        Iterator<j0> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            j0 next = it2.next();
            if (b10.contains(next.a())) {
                linkedHashSet2.add(next);
            }
        }
        return linkedHashSet2;
    }

    @NonNull
    public List<t> b(@NonNull List<t> list) {
        List<t> arrayList = new ArrayList<>(list);
        Iterator<s> it = this.f2786a.iterator();
        while (it.hasNext()) {
            arrayList = it.next().b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    @NonNull
    public LinkedHashSet<s> c() {
        return this.f2786a;
    }

    @Nullable
    public Integer d() {
        Iterator<s> it = this.f2786a.iterator();
        Integer num = null;
        while (it.hasNext()) {
            s next = it.next();
            if (next instanceof r1) {
                Integer valueOf = Integer.valueOf(((r1) next).c());
                if (num == null) {
                    num = valueOf;
                } else if (!num.equals(valueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    @NonNull
    public j0 e(@NonNull LinkedHashSet<j0> linkedHashSet) {
        Iterator<j0> it = a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final LinkedHashSet<s> f2787a;

        public a() {
            this.f2787a = new LinkedHashSet<>();
        }

        @NonNull
        public static a c(@NonNull v vVar) {
            return new a(vVar.c());
        }

        @NonNull
        public a a(@NonNull s sVar) {
            this.f2787a.add(sVar);
            return this;
        }

        @NonNull
        public v b() {
            return new v(this.f2787a);
        }

        @NonNull
        public a d(int i10) {
            this.f2787a.add(new r1(i10));
            return this;
        }

        private a(@NonNull LinkedHashSet<s> linkedHashSet) {
            this.f2787a = new LinkedHashSet<>(linkedHashSet);
        }
    }
}
