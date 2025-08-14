package bj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.j;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import ko.s;

class k implements j {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<? extends s>, s> f29296a;

    static class a implements j.a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<Class<? extends s>, s> f29297a = new HashMap(3);

        a() {
        }

        @NonNull
        public <N extends s> j.a a(@NonNull Class<N> cls, @Nullable s sVar) {
            if (sVar == null) {
                this.f29297a.remove(cls);
            } else {
                this.f29297a.put(cls, sVar);
            }
            return this;
        }

        @NonNull
        public j build() {
            return new k(Collections.unmodifiableMap(this.f29297a));
        }
    }

    k(@NonNull Map<Class<? extends s>, s> map) {
        this.f29296a = map;
    }

    @Nullable
    public <N extends s> s get(@NonNull Class<N> cls) {
        return this.f29296a.get(cls);
    }
}
