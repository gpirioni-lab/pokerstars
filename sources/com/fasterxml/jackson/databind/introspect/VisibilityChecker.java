package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

public interface VisibilityChecker<T extends VisibilityChecker<T>> {

    public static class Std implements VisibilityChecker<Std>, Serializable {

        /* renamed from: f  reason: collision with root package name */
        protected static final Std f10074f;
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected final JsonAutoDetect.b f10075a;

        /* renamed from: b  reason: collision with root package name */
        protected final JsonAutoDetect.b f10076b;

        /* renamed from: c  reason: collision with root package name */
        protected final JsonAutoDetect.b f10077c;

        /* renamed from: d  reason: collision with root package name */
        protected final JsonAutoDetect.b f10078d;

        /* renamed from: e  reason: collision with root package name */
        protected final JsonAutoDetect.b f10079e;

        static {
            JsonAutoDetect.b bVar = JsonAutoDetect.b.PUBLIC_ONLY;
            JsonAutoDetect.b bVar2 = JsonAutoDetect.b.ANY;
            f10074f = new Std(bVar, bVar, bVar2, bVar2, bVar);
        }

        public Std(JsonAutoDetect.b bVar, JsonAutoDetect.b bVar2, JsonAutoDetect.b bVar3, JsonAutoDetect.b bVar4, JsonAutoDetect.b bVar5) {
            this.f10075a = bVar;
            this.f10076b = bVar2;
            this.f10077c = bVar3;
            this.f10078d = bVar4;
            this.f10079e = bVar5;
        }

        private JsonAutoDetect.b _defaultOrOverride(JsonAutoDetect.b bVar, JsonAutoDetect.b bVar2) {
            return bVar2 == JsonAutoDetect.b.DEFAULT ? bVar : bVar2;
        }

        public static Std m() {
            return f10074f;
        }

        /* access modifiers changed from: protected */
        public Std _with(JsonAutoDetect.b bVar, JsonAutoDetect.b bVar2, JsonAutoDetect.b bVar3, JsonAutoDetect.b bVar4, JsonAutoDetect.b bVar5) {
            if (bVar == this.f10075a && bVar2 == this.f10076b && bVar3 == this.f10077c && bVar4 == this.f10078d && bVar5 == this.f10079e) {
                return this;
            }
            return new Std(bVar, bVar2, bVar3, bVar4, bVar5);
        }

        public boolean b(e eVar) {
            return p(eVar.b());
        }

        public boolean e(d dVar) {
            return n(dVar.m());
        }

        public boolean f(e eVar) {
            return q(eVar.b());
        }

        public boolean h(c cVar) {
            return o(cVar.b());
        }

        public boolean k(e eVar) {
            return r(eVar.b());
        }

        public boolean n(Member member) {
            return this.f10078d.isVisible(member);
        }

        public boolean o(Field field) {
            return this.f10079e.isVisible(field);
        }

        public boolean p(Method method) {
            return this.f10075a.isVisible(method);
        }

        public boolean q(Method method) {
            return this.f10076b.isVisible(method);
        }

        public boolean r(Method method) {
            return this.f10077c.isVisible(method);
        }

        /* renamed from: s */
        public Std i(JsonAutoDetect jsonAutoDetect) {
            if (jsonAutoDetect == null) {
                return this;
            }
            return _with(_defaultOrOverride(this.f10075a, jsonAutoDetect.getterVisibility()), _defaultOrOverride(this.f10076b, jsonAutoDetect.isGetterVisibility()), _defaultOrOverride(this.f10077c, jsonAutoDetect.setterVisibility()), _defaultOrOverride(this.f10078d, jsonAutoDetect.creatorVisibility()), _defaultOrOverride(this.f10079e, jsonAutoDetect.fieldVisibility()));
        }

        /* renamed from: t */
        public Std g(JsonAutoDetect.b bVar) {
            if (bVar == JsonAutoDetect.b.DEFAULT) {
                bVar = f10074f.f10078d;
            }
            JsonAutoDetect.b bVar2 = bVar;
            if (this.f10078d == bVar2) {
                return this;
            }
            return new Std(this.f10075a, this.f10076b, this.f10077c, bVar2, this.f10079e);
        }

        public String toString() {
            return String.format("[Visibility: getter=%s,isGetter=%s,setter=%s,creator=%s,field=%s]", new Object[]{this.f10075a, this.f10076b, this.f10077c, this.f10078d, this.f10079e});
        }

        /* renamed from: u */
        public Std c(JsonAutoDetect.b bVar) {
            if (bVar == JsonAutoDetect.b.DEFAULT) {
                bVar = f10074f.f10079e;
            }
            JsonAutoDetect.b bVar2 = bVar;
            if (this.f10079e == bVar2) {
                return this;
            }
            return new Std(this.f10075a, this.f10076b, this.f10077c, this.f10078d, bVar2);
        }

        /* renamed from: v */
        public Std a(JsonAutoDetect.b bVar) {
            if (bVar == JsonAutoDetect.b.DEFAULT) {
                bVar = f10074f.f10075a;
            }
            JsonAutoDetect.b bVar2 = bVar;
            if (this.f10075a == bVar2) {
                return this;
            }
            return new Std(bVar2, this.f10076b, this.f10077c, this.f10078d, this.f10079e);
        }

        /* renamed from: w */
        public Std j(JsonAutoDetect.b bVar) {
            if (bVar == JsonAutoDetect.b.DEFAULT) {
                bVar = f10074f.f10076b;
            }
            JsonAutoDetect.b bVar2 = bVar;
            if (this.f10076b == bVar2) {
                return this;
            }
            return new Std(this.f10075a, bVar2, this.f10077c, this.f10078d, this.f10079e);
        }

        /* renamed from: x */
        public Std d(JsonAutoDetect.Value value) {
            if (value == null) {
                return this;
            }
            return _with(_defaultOrOverride(this.f10075a, value.c()), _defaultOrOverride(this.f10076b, value.d()), _defaultOrOverride(this.f10077c, value.e()), _defaultOrOverride(this.f10078d, value.a()), _defaultOrOverride(this.f10079e, value.b()));
        }

        /* renamed from: y */
        public Std l(JsonAutoDetect.b bVar) {
            if (bVar == JsonAutoDetect.b.DEFAULT) {
                bVar = f10074f.f10077c;
            }
            JsonAutoDetect.b bVar2 = bVar;
            if (this.f10077c == bVar2) {
                return this;
            }
            return new Std(this.f10075a, this.f10076b, bVar2, this.f10078d, this.f10079e);
        }
    }

    T a(JsonAutoDetect.b bVar);

    boolean b(e eVar);

    T c(JsonAutoDetect.b bVar);

    T d(JsonAutoDetect.Value value);

    boolean e(d dVar);

    boolean f(e eVar);

    T g(JsonAutoDetect.b bVar);

    boolean h(c cVar);

    T i(JsonAutoDetect jsonAutoDetect);

    T j(JsonAutoDetect.b bVar);

    boolean k(e eVar);

    T l(JsonAutoDetect.b bVar);
}
