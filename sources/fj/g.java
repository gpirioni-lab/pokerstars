package fj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import fj.f;
import java.util.Collections;
import java.util.List;
import java.util.Map;

abstract class g implements f {

    /* renamed from: a  reason: collision with root package name */
    final String f38428a;

    /* renamed from: b  reason: collision with root package name */
    final int f38429b;

    /* renamed from: c  reason: collision with root package name */
    final Map<String, String> f38430c;

    /* renamed from: d  reason: collision with root package name */
    int f38431d = -1;

    static class a extends g implements f.a {

        /* renamed from: e  reason: collision with root package name */
        final a f38432e;

        /* renamed from: f  reason: collision with root package name */
        List<a> f38433f;

        a(@NonNull String str, int i10, @NonNull Map<String, String> map, @Nullable a aVar) {
            super(str, i10, map);
            this.f38432e = aVar;
        }

        @NonNull
        static a h(@NonNull String str, int i10, @NonNull Map<String, String> map, @Nullable a aVar) {
            return new a(str, i10, map, aVar);
        }

        @NonNull
        static a i() {
            return new a("", 0, Collections.emptyMap(), (a) null);
        }

        @NonNull
        public f.a a() {
            return this;
        }

        public boolean b() {
            return true;
        }

        @NonNull
        public Map<String, String> c() {
            return this.f38430c;
        }

        @Nullable
        public f.a d() {
            return this.f38432e;
        }

        @NonNull
        public List<f.a> e() {
            List<a> list = this.f38433f;
            if (list == null) {
                return Collections.emptyList();
            }
            return Collections.unmodifiableList(list);
        }

        /* access modifiers changed from: package-private */
        public void g(int i10) {
            if (!isClosed()) {
                this.f38431d = i10;
                List<a> list = this.f38433f;
                if (list != null) {
                    for (a g10 : list) {
                        g10.g(i10);
                    }
                }
            }
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BlockImpl{name='");
            sb2.append(this.f38428a);
            sb2.append('\'');
            sb2.append(", start=");
            sb2.append(this.f38429b);
            sb2.append(", end=");
            sb2.append(this.f38431d);
            sb2.append(", attributes=");
            sb2.append(this.f38430c);
            sb2.append(", parent=");
            a aVar = this.f38432e;
            if (aVar != null) {
                str = aVar.f38428a;
            } else {
                str = null;
            }
            sb2.append(str);
            sb2.append(", children=");
            sb2.append(this.f38433f);
            sb2.append('}');
            return sb2.toString();
        }
    }

    static class b extends g implements f.b {
        b(@NonNull String str, int i10, @NonNull Map<String, String> map) {
            super(str, i10, map);
        }

        @NonNull
        public f.a a() {
            throw new ClassCastException("Cannot cast Inline instance to Block");
        }

        public boolean b() {
            return false;
        }

        /* access modifiers changed from: package-private */
        public void g(int i10) {
            if (!isClosed()) {
                this.f38431d = i10;
            }
        }

        public String toString() {
            return "InlineImpl{name='" + this.f38428a + '\'' + ", start=" + this.f38429b + ", end=" + this.f38431d + ", attributes=" + this.f38430c + '}';
        }
    }

    protected g(@NonNull String str, int i10, @NonNull Map<String, String> map) {
        this.f38428a = str;
        this.f38429b = i10;
        this.f38430c = map;
    }

    @NonNull
    public Map<String, String> c() {
        return this.f38430c;
    }

    public int end() {
        return this.f38431d;
    }

    public boolean f() {
        return this.f38429b == this.f38431d;
    }

    public boolean isClosed() {
        return this.f38431d > -1;
    }

    @NonNull
    public String name() {
        return this.f38428a;
    }

    public int start() {
        return this.f38429b;
    }
}
