package lm;

import im.l;
import im.n;
import im.q;
import im.s;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.j;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final i.f<im.d, c> f43630a;

    /* renamed from: b  reason: collision with root package name */
    public static final i.f<im.i, c> f43631b;

    /* renamed from: c  reason: collision with root package name */
    public static final i.f<im.i, Integer> f43632c;

    /* renamed from: d  reason: collision with root package name */
    public static final i.f<n, d> f43633d;

    /* renamed from: e  reason: collision with root package name */
    public static final i.f<n, Integer> f43634e;

    /* renamed from: f  reason: collision with root package name */
    public static final i.f<q, List<im.b>> f43635f;

    /* renamed from: g  reason: collision with root package name */
    public static final i.f<q, Boolean> f43636g = i.j(q.S(), Boolean.FALSE, (kotlin.reflect.jvm.internal.impl.protobuf.q) null, (j.b<?>) null, 101, z.b.BOOL, Boolean.class);

    /* renamed from: h  reason: collision with root package name */
    public static final i.f<s, List<im.b>> f43637h;

    /* renamed from: i  reason: collision with root package name */
    public static final i.f<im.c, Integer> f43638i;

    /* renamed from: j  reason: collision with root package name */
    public static final i.f<im.c, List<n>> f43639j;

    /* renamed from: k  reason: collision with root package name */
    public static final i.f<im.c, Integer> f43640k;

    /* renamed from: l  reason: collision with root package name */
    public static final i.f<im.c, Integer> f43641l;

    /* renamed from: m  reason: collision with root package name */
    public static final i.f<l, Integer> f43642m;

    /* renamed from: n  reason: collision with root package name */
    public static final i.f<l, List<n>> f43643n;

    public static final class e extends i implements r {

        /* renamed from: h  reason: collision with root package name */
        private static final e f43683h;

        /* renamed from: i  reason: collision with root package name */
        public static kotlin.reflect.jvm.internal.impl.protobuf.s<e> f43684i = new C0811a();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final kotlin.reflect.jvm.internal.impl.protobuf.d f43685b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public List<c> f43686c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public List<Integer> f43687d;

        /* renamed from: e  reason: collision with root package name */
        private int f43688e;

        /* renamed from: f  reason: collision with root package name */
        private byte f43689f;

        /* renamed from: g  reason: collision with root package name */
        private int f43690g;

        /* renamed from: lm.a$e$a  reason: collision with other inner class name */
        static class C0811a extends kotlin.reflect.jvm.internal.impl.protobuf.b<e> {
            C0811a() {
            }

            /* renamed from: m */
            public e c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
                return new e(eVar, gVar);
            }
        }

        public static final class b extends i.b<e, b> implements r {

            /* renamed from: b  reason: collision with root package name */
            private int f43691b;

            /* renamed from: c  reason: collision with root package name */
            private List<c> f43692c = Collections.emptyList();

            /* renamed from: d  reason: collision with root package name */
            private List<Integer> f43693d = Collections.emptyList();

            private b() {
                q();
            }

            /* access modifiers changed from: private */
            public static b n() {
                return new b();
            }

            private void o() {
                if ((this.f43691b & 2) != 2) {
                    this.f43693d = new ArrayList(this.f43693d);
                    this.f43691b |= 2;
                }
            }

            private void p() {
                if ((this.f43691b & 1) != 1) {
                    this.f43692c = new ArrayList(this.f43692c);
                    this.f43691b |= 1;
                }
            }

            private void q() {
            }

            /* renamed from: k */
            public e build() {
                e l10 = l();
                if (l10.isInitialized()) {
                    return l10;
                }
                throw a.C0781a.c(l10);
            }

            public e l() {
                e eVar = new e((i.b) this);
                if ((this.f43691b & 1) == 1) {
                    this.f43692c = Collections.unmodifiableList(this.f43692c);
                    this.f43691b &= -2;
                }
                List unused = eVar.f43686c = this.f43692c;
                if ((this.f43691b & 2) == 2) {
                    this.f43693d = Collections.unmodifiableList(this.f43693d);
                    this.f43691b &= -3;
                }
                List unused2 = eVar.f43687d = this.f43693d;
                return eVar;
            }

            /* renamed from: m */
            public b e() {
                return n().h(l());
            }

            /* renamed from: r */
            public b g(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws IOException {
                e eVar2;
                e eVar3 = null;
                try {
                    e c10 = e.f43684i.c(eVar, gVar);
                    if (c10 != null) {
                        h(c10);
                    }
                    return this;
                } catch (k e10) {
                    eVar2 = (e) e10.a();
                    throw e10;
                } catch (Throwable th2) {
                    th = th2;
                    eVar3 = eVar2;
                }
                if (eVar3 != null) {
                    h(eVar3);
                }
                throw th;
            }

            /* renamed from: s */
            public b h(e eVar) {
                if (eVar == e.r()) {
                    return this;
                }
                if (!eVar.f43686c.isEmpty()) {
                    if (this.f43692c.isEmpty()) {
                        this.f43692c = eVar.f43686c;
                        this.f43691b &= -2;
                    } else {
                        p();
                        this.f43692c.addAll(eVar.f43686c);
                    }
                }
                if (!eVar.f43687d.isEmpty()) {
                    if (this.f43693d.isEmpty()) {
                        this.f43693d = eVar.f43687d;
                        this.f43691b &= -3;
                    } else {
                        o();
                        this.f43693d.addAll(eVar.f43687d);
                    }
                }
                i(f().c(eVar.f43685b));
                return this;
            }
        }

        static {
            e eVar = new e(true);
            f43683h = eVar;
            eVar.u();
        }

        public static e r() {
            return f43683h;
        }

        private void u() {
            this.f43686c = Collections.emptyList();
            this.f43687d = Collections.emptyList();
        }

        public static b v() {
            return b.n();
        }

        public static b w(e eVar) {
            return v().h(eVar);
        }

        public static e y(InputStream inputStream, g gVar) throws IOException {
            return f43684i.d(inputStream, gVar);
        }

        public void a(f fVar) throws IOException {
            getSerializedSize();
            for (int i10 = 0; i10 < this.f43686c.size(); i10++) {
                fVar.d0(1, this.f43686c.get(i10));
            }
            if (s().size() > 0) {
                fVar.o0(42);
                fVar.o0(this.f43688e);
            }
            for (int i11 = 0; i11 < this.f43687d.size(); i11++) {
                fVar.b0(this.f43687d.get(i11).intValue());
            }
            fVar.i0(this.f43685b);
        }

        public kotlin.reflect.jvm.internal.impl.protobuf.s<e> getParserForType() {
            return f43684i;
        }

        public int getSerializedSize() {
            int i10 = this.f43690g;
            if (i10 != -1) {
                return i10;
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.f43686c.size(); i12++) {
                i11 += f.s(1, this.f43686c.get(i12));
            }
            int i13 = 0;
            for (int i14 = 0; i14 < this.f43687d.size(); i14++) {
                i13 += f.p(this.f43687d.get(i14).intValue());
            }
            int i15 = i11 + i13;
            if (!s().isEmpty()) {
                i15 = i15 + 1 + f.p(i13);
            }
            this.f43688e = i13;
            int size = i15 + this.f43685b.size();
            this.f43690g = size;
            return size;
        }

        public final boolean isInitialized() {
            byte b10 = this.f43689f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f43689f = 1;
            return true;
        }

        public List<Integer> s() {
            return this.f43687d;
        }

        public List<c> t() {
            return this.f43686c;
        }

        /* renamed from: x */
        public b newBuilderForType() {
            return v();
        }

        /* renamed from: z */
        public b toBuilder() {
            return w(this);
        }

        public static final class c extends i implements r {

            /* renamed from: n  reason: collision with root package name */
            private static final c f43694n;

            /* renamed from: o  reason: collision with root package name */
            public static kotlin.reflect.jvm.internal.impl.protobuf.s<c> f43695o = new C0812a();
            /* access modifiers changed from: private */

            /* renamed from: b  reason: collision with root package name */
            public final kotlin.reflect.jvm.internal.impl.protobuf.d f43696b;
            /* access modifiers changed from: private */

            /* renamed from: c  reason: collision with root package name */
            public int f43697c;
            /* access modifiers changed from: private */

            /* renamed from: d  reason: collision with root package name */
            public int f43698d;
            /* access modifiers changed from: private */

            /* renamed from: e  reason: collision with root package name */
            public int f43699e;
            /* access modifiers changed from: private */

            /* renamed from: f  reason: collision with root package name */
            public Object f43700f;
            /* access modifiers changed from: private */

            /* renamed from: g  reason: collision with root package name */
            public C0813c f43701g;
            /* access modifiers changed from: private */

            /* renamed from: h  reason: collision with root package name */
            public List<Integer> f43702h;

            /* renamed from: i  reason: collision with root package name */
            private int f43703i;
            /* access modifiers changed from: private */

            /* renamed from: j  reason: collision with root package name */
            public List<Integer> f43704j;

            /* renamed from: k  reason: collision with root package name */
            private int f43705k;

            /* renamed from: l  reason: collision with root package name */
            private byte f43706l;

            /* renamed from: m  reason: collision with root package name */
            private int f43707m;

            /* renamed from: lm.a$e$c$a  reason: collision with other inner class name */
            static class C0812a extends kotlin.reflect.jvm.internal.impl.protobuf.b<c> {
                C0812a() {
                }

                /* renamed from: m */
                public c c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
                    return new c(eVar, gVar);
                }
            }

            public static final class b extends i.b<c, b> implements r {

                /* renamed from: b  reason: collision with root package name */
                private int f43708b;

                /* renamed from: c  reason: collision with root package name */
                private int f43709c = 1;

                /* renamed from: d  reason: collision with root package name */
                private int f43710d;

                /* renamed from: e  reason: collision with root package name */
                private Object f43711e = "";

                /* renamed from: f  reason: collision with root package name */
                private C0813c f43712f = C0813c.NONE;

                /* renamed from: g  reason: collision with root package name */
                private List<Integer> f43713g = Collections.emptyList();

                /* renamed from: h  reason: collision with root package name */
                private List<Integer> f43714h = Collections.emptyList();

                private b() {
                    q();
                }

                /* access modifiers changed from: private */
                public static b n() {
                    return new b();
                }

                private void o() {
                    if ((this.f43708b & 32) != 32) {
                        this.f43714h = new ArrayList(this.f43714h);
                        this.f43708b |= 32;
                    }
                }

                private void p() {
                    if ((this.f43708b & 16) != 16) {
                        this.f43713g = new ArrayList(this.f43713g);
                        this.f43708b |= 16;
                    }
                }

                private void q() {
                }

                /* renamed from: k */
                public c build() {
                    c l10 = l();
                    if (l10.isInitialized()) {
                        return l10;
                    }
                    throw a.C0781a.c(l10);
                }

                public c l() {
                    c cVar = new c((i.b) this);
                    int i10 = this.f43708b;
                    int i11 = 1;
                    if ((i10 & 1) != 1) {
                        i11 = 0;
                    }
                    int unused = cVar.f43698d = this.f43709c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    int unused2 = cVar.f43699e = this.f43710d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    Object unused3 = cVar.f43700f = this.f43711e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    C0813c unused4 = cVar.f43701g = this.f43712f;
                    if ((this.f43708b & 16) == 16) {
                        this.f43713g = Collections.unmodifiableList(this.f43713g);
                        this.f43708b &= -17;
                    }
                    List unused5 = cVar.f43702h = this.f43713g;
                    if ((this.f43708b & 32) == 32) {
                        this.f43714h = Collections.unmodifiableList(this.f43714h);
                        this.f43708b &= -33;
                    }
                    List unused6 = cVar.f43704j = this.f43714h;
                    int unused7 = cVar.f43697c = i11;
                    return cVar;
                }

                /* renamed from: m */
                public b e() {
                    return n().h(l());
                }

                /* renamed from: r */
                public b g(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws IOException {
                    c cVar;
                    c cVar2 = null;
                    try {
                        c c10 = c.f43695o.c(eVar, gVar);
                        if (c10 != null) {
                            h(c10);
                        }
                        return this;
                    } catch (k e10) {
                        cVar = (c) e10.a();
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        cVar2 = cVar;
                    }
                    if (cVar2 != null) {
                        h(cVar2);
                    }
                    throw th;
                }

                /* renamed from: s */
                public b h(c cVar) {
                    if (cVar == c.x()) {
                        return this;
                    }
                    if (cVar.J()) {
                        v(cVar.A());
                    }
                    if (cVar.I()) {
                        u(cVar.z());
                    }
                    if (cVar.K()) {
                        this.f43708b |= 4;
                        this.f43711e = cVar.f43700f;
                    }
                    if (cVar.H()) {
                        t(cVar.y());
                    }
                    if (!cVar.f43702h.isEmpty()) {
                        if (this.f43713g.isEmpty()) {
                            this.f43713g = cVar.f43702h;
                            this.f43708b &= -17;
                        } else {
                            p();
                            this.f43713g.addAll(cVar.f43702h);
                        }
                    }
                    if (!cVar.f43704j.isEmpty()) {
                        if (this.f43714h.isEmpty()) {
                            this.f43714h = cVar.f43704j;
                            this.f43708b &= -33;
                        } else {
                            o();
                            this.f43714h.addAll(cVar.f43704j);
                        }
                    }
                    i(f().c(cVar.f43696b));
                    return this;
                }

                public b t(C0813c cVar) {
                    cVar.getClass();
                    this.f43708b |= 8;
                    this.f43712f = cVar;
                    return this;
                }

                public b u(int i10) {
                    this.f43708b |= 2;
                    this.f43710d = i10;
                    return this;
                }

                public b v(int i10) {
                    this.f43708b |= 1;
                    this.f43709c = i10;
                    return this;
                }
            }

            /* renamed from: lm.a$e$c$c  reason: collision with other inner class name */
            public enum C0813c implements j.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);
                
                private static j.b<C0813c> internalValueMap;
                private final int value;

                /* renamed from: lm.a$e$c$c$a  reason: collision with other inner class name */
                static class C0814a implements j.b<C0813c> {
                    C0814a() {
                    }

                    /* renamed from: a */
                    public C0813c findValueByNumber(int i10) {
                        return C0813c.valueOf(i10);
                    }
                }

                static {
                    internalValueMap = new C0814a();
                }

                private C0813c(int i10, int i11) {
                    this.value = i11;
                }

                public final int getNumber() {
                    return this.value;
                }

                public static C0813c valueOf(int i10) {
                    if (i10 == 0) {
                        return NONE;
                    }
                    if (i10 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }
            }

            static {
                c cVar = new c(true);
                f43694n = cVar;
                cVar.L();
            }

            private void L() {
                this.f43698d = 1;
                this.f43699e = 0;
                this.f43700f = "";
                this.f43701g = C0813c.NONE;
                this.f43702h = Collections.emptyList();
                this.f43704j = Collections.emptyList();
            }

            public static b M() {
                return b.n();
            }

            public static b N(c cVar) {
                return M().h(cVar);
            }

            public static c x() {
                return f43694n;
            }

            public int A() {
                return this.f43698d;
            }

            public int B() {
                return this.f43704j.size();
            }

            public List<Integer> C() {
                return this.f43704j;
            }

            public String D() {
                Object obj = this.f43700f;
                if (obj instanceof String) {
                    return (String) obj;
                }
                kotlin.reflect.jvm.internal.impl.protobuf.d dVar = (kotlin.reflect.jvm.internal.impl.protobuf.d) obj;
                String w10 = dVar.w();
                if (dVar.l()) {
                    this.f43700f = w10;
                }
                return w10;
            }

            public kotlin.reflect.jvm.internal.impl.protobuf.d E() {
                Object obj = this.f43700f;
                if (!(obj instanceof String)) {
                    return (kotlin.reflect.jvm.internal.impl.protobuf.d) obj;
                }
                kotlin.reflect.jvm.internal.impl.protobuf.d g10 = kotlin.reflect.jvm.internal.impl.protobuf.d.g((String) obj);
                this.f43700f = g10;
                return g10;
            }

            public int F() {
                return this.f43702h.size();
            }

            public List<Integer> G() {
                return this.f43702h;
            }

            public boolean H() {
                return (this.f43697c & 8) == 8;
            }

            public boolean I() {
                return (this.f43697c & 2) == 2;
            }

            public boolean J() {
                return (this.f43697c & 1) == 1;
            }

            public boolean K() {
                return (this.f43697c & 4) == 4;
            }

            /* renamed from: O */
            public b newBuilderForType() {
                return M();
            }

            /* renamed from: P */
            public b toBuilder() {
                return N(this);
            }

            public void a(f fVar) throws IOException {
                getSerializedSize();
                if ((this.f43697c & 1) == 1) {
                    fVar.a0(1, this.f43698d);
                }
                if ((this.f43697c & 2) == 2) {
                    fVar.a0(2, this.f43699e);
                }
                if ((this.f43697c & 8) == 8) {
                    fVar.S(3, this.f43701g.getNumber());
                }
                if (G().size() > 0) {
                    fVar.o0(34);
                    fVar.o0(this.f43703i);
                }
                for (int i10 = 0; i10 < this.f43702h.size(); i10++) {
                    fVar.b0(this.f43702h.get(i10).intValue());
                }
                if (C().size() > 0) {
                    fVar.o0(42);
                    fVar.o0(this.f43705k);
                }
                for (int i11 = 0; i11 < this.f43704j.size(); i11++) {
                    fVar.b0(this.f43704j.get(i11).intValue());
                }
                if ((this.f43697c & 4) == 4) {
                    fVar.O(6, E());
                }
                fVar.i0(this.f43696b);
            }

            public kotlin.reflect.jvm.internal.impl.protobuf.s<c> getParserForType() {
                return f43695o;
            }

            public int getSerializedSize() {
                int i10;
                int i11 = this.f43707m;
                if (i11 != -1) {
                    return i11;
                }
                if ((this.f43697c & 1) == 1) {
                    i10 = f.o(1, this.f43698d) + 0;
                } else {
                    i10 = 0;
                }
                if ((this.f43697c & 2) == 2) {
                    i10 += f.o(2, this.f43699e);
                }
                if ((this.f43697c & 8) == 8) {
                    i10 += f.h(3, this.f43701g.getNumber());
                }
                int i12 = 0;
                for (int i13 = 0; i13 < this.f43702h.size(); i13++) {
                    i12 += f.p(this.f43702h.get(i13).intValue());
                }
                int i14 = i10 + i12;
                if (!G().isEmpty()) {
                    i14 = i14 + 1 + f.p(i12);
                }
                this.f43703i = i12;
                int i15 = 0;
                for (int i16 = 0; i16 < this.f43704j.size(); i16++) {
                    i15 += f.p(this.f43704j.get(i16).intValue());
                }
                int i17 = i14 + i15;
                if (!C().isEmpty()) {
                    i17 = i17 + 1 + f.p(i15);
                }
                this.f43705k = i15;
                if ((this.f43697c & 4) == 4) {
                    i17 += f.d(6, E());
                }
                int size = i17 + this.f43696b.size();
                this.f43707m = size;
                return size;
            }

            public final boolean isInitialized() {
                byte b10 = this.f43706l;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f43706l = 1;
                return true;
            }

            public C0813c y() {
                return this.f43701g;
            }

            public int z() {
                return this.f43699e;
            }

            private c(i.b bVar) {
                super(bVar);
                this.f43703i = -1;
                this.f43705k = -1;
                this.f43706l = -1;
                this.f43707m = -1;
                this.f43696b = bVar.f();
            }

            private c(boolean z10) {
                this.f43703i = -1;
                this.f43705k = -1;
                this.f43706l = -1;
                this.f43707m = -1;
                this.f43696b = kotlin.reflect.jvm.internal.impl.protobuf.d.f42670a;
            }

            private c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
                this.f43703i = -1;
                this.f43705k = -1;
                this.f43706l = -1;
                this.f43707m = -1;
                L();
                d.b q10 = kotlin.reflect.jvm.internal.impl.protobuf.d.q();
                f J = f.J(q10, 1);
                boolean z10 = false;
                boolean z11 = false;
                while (!z10) {
                    try {
                        int K = eVar.K();
                        if (K != 0) {
                            if (K == 8) {
                                this.f43697c |= 1;
                                this.f43698d = eVar.s();
                            } else if (K == 16) {
                                this.f43697c |= 2;
                                this.f43699e = eVar.s();
                            } else if (K == 24) {
                                int n10 = eVar.n();
                                C0813c valueOf = C0813c.valueOf(n10);
                                if (valueOf == null) {
                                    J.o0(K);
                                    J.o0(n10);
                                } else {
                                    this.f43697c |= 8;
                                    this.f43701g = valueOf;
                                }
                            } else if (K == 32) {
                                if (!(z11 & true)) {
                                    this.f43702h = new ArrayList();
                                    z11 |= true;
                                }
                                this.f43702h.add(Integer.valueOf(eVar.s()));
                            } else if (K == 34) {
                                int j10 = eVar.j(eVar.A());
                                if (!(z11 & true) && eVar.e() > 0) {
                                    this.f43702h = new ArrayList();
                                    z11 |= true;
                                }
                                while (eVar.e() > 0) {
                                    this.f43702h.add(Integer.valueOf(eVar.s()));
                                }
                                eVar.i(j10);
                            } else if (K == 40) {
                                if (!(z11 & true)) {
                                    this.f43704j = new ArrayList();
                                    z11 |= true;
                                }
                                this.f43704j.add(Integer.valueOf(eVar.s()));
                            } else if (K == 42) {
                                int j11 = eVar.j(eVar.A());
                                if (!(z11 & true) && eVar.e() > 0) {
                                    this.f43704j = new ArrayList();
                                    z11 |= true;
                                }
                                while (eVar.e() > 0) {
                                    this.f43704j.add(Integer.valueOf(eVar.s()));
                                }
                                eVar.i(j11);
                            } else if (K == 50) {
                                kotlin.reflect.jvm.internal.impl.protobuf.d l10 = eVar.l();
                                this.f43697c |= 4;
                                this.f43700f = l10;
                            } else if (!k(eVar, J, gVar, K)) {
                            }
                        }
                        z10 = true;
                    } catch (k e10) {
                        throw e10.i(this);
                    } catch (IOException e11) {
                        throw new k(e11.getMessage()).i(this);
                    } catch (Throwable th2) {
                        if (z11 & true) {
                            this.f43702h = Collections.unmodifiableList(this.f43702h);
                        }
                        if (z11 & true) {
                            this.f43704j = Collections.unmodifiableList(this.f43704j);
                        }
                        try {
                            J.I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.f43696b = q10.m();
                            throw th3;
                        }
                        this.f43696b = q10.m();
                        h();
                        throw th2;
                    }
                }
                if (z11 & true) {
                    this.f43702h = Collections.unmodifiableList(this.f43702h);
                }
                if (z11 & true) {
                    this.f43704j = Collections.unmodifiableList(this.f43704j);
                }
                try {
                    J.I();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f43696b = q10.m();
                    throw th4;
                }
                this.f43696b = q10.m();
                h();
            }
        }

        private e(i.b bVar) {
            super(bVar);
            this.f43688e = -1;
            this.f43689f = -1;
            this.f43690g = -1;
            this.f43685b = bVar.f();
        }

        private e(boolean z10) {
            this.f43688e = -1;
            this.f43689f = -1;
            this.f43690g = -1;
            this.f43685b = kotlin.reflect.jvm.internal.impl.protobuf.d.f42670a;
        }

        private e(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
            this.f43688e = -1;
            this.f43689f = -1;
            this.f43690g = -1;
            u();
            d.b q10 = kotlin.reflect.jvm.internal.impl.protobuf.d.q();
            f J = f.J(q10, 1);
            boolean z10 = false;
            boolean z11 = false;
            while (!z10) {
                try {
                    int K = eVar.K();
                    if (K != 0) {
                        if (K == 10) {
                            if (!z11 || !true) {
                                this.f43686c = new ArrayList();
                                z11 |= true;
                            }
                            this.f43686c.add(eVar.u(c.f43695o, gVar));
                        } else if (K == 40) {
                            if (!(z11 & true)) {
                                this.f43687d = new ArrayList();
                                z11 |= true;
                            }
                            this.f43687d.add(Integer.valueOf(eVar.s()));
                        } else if (K == 42) {
                            int j10 = eVar.j(eVar.A());
                            if (!(z11 & true) && eVar.e() > 0) {
                                this.f43687d = new ArrayList();
                                z11 |= true;
                            }
                            while (eVar.e() > 0) {
                                this.f43687d.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(j10);
                        } else if (!k(eVar, J, gVar, K)) {
                        }
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                } catch (Throwable th2) {
                    if (z11 && true) {
                        this.f43686c = Collections.unmodifiableList(this.f43686c);
                    }
                    if (z11 & true) {
                        this.f43687d = Collections.unmodifiableList(this.f43687d);
                    }
                    try {
                        J.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f43685b = q10.m();
                        throw th3;
                    }
                    this.f43685b = q10.m();
                    h();
                    throw th2;
                }
            }
            if (z11 && true) {
                this.f43686c = Collections.unmodifiableList(this.f43686c);
            }
            if (z11 & true) {
                this.f43687d = Collections.unmodifiableList(this.f43687d);
            }
            try {
                J.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f43685b = q10.m();
                throw th4;
            }
            this.f43685b = q10.m();
            h();
        }
    }

    static {
        im.d C = im.d.C();
        c q10 = c.q();
        c q11 = c.q();
        z.b bVar = z.b.MESSAGE;
        f43630a = i.j(C, q10, q11, (j.b<?>) null, 100, bVar, c.class);
        z.b bVar2 = bVar;
        f43631b = i.j(im.i.V(), c.q(), c.q(), (j.b<?>) null, 100, bVar2, c.class);
        im.i V = im.i.V();
        z.b bVar3 = z.b.INT32;
        f43632c = i.j(V, null, (kotlin.reflect.jvm.internal.impl.protobuf.q) null, (j.b<?>) null, 101, bVar3, Integer.class);
        f43633d = i.j(n.T(), d.t(), d.t(), (j.b<?>) null, 100, bVar2, d.class);
        f43634e = i.j(n.T(), null, (kotlin.reflect.jvm.internal.impl.protobuf.q) null, (j.b<?>) null, 101, bVar3, Integer.class);
        f43635f = i.i(q.S(), im.b.u(), (j.b<?>) null, 100, bVar, false, im.b.class);
        f43637h = i.i(s.F(), im.b.u(), (j.b<?>) null, 100, bVar, false, im.b.class);
        f43638i = i.j(im.c.t0(), null, (kotlin.reflect.jvm.internal.impl.protobuf.q) null, (j.b<?>) null, 101, bVar3, Integer.class);
        f43639j = i.i(im.c.t0(), n.T(), (j.b<?>) null, 102, bVar, false, n.class);
        z.b bVar4 = bVar3;
        f43640k = i.j(im.c.t0(), null, (kotlin.reflect.jvm.internal.impl.protobuf.q) null, (j.b<?>) null, 103, bVar4, Integer.class);
        f43641l = i.j(im.c.t0(), null, (kotlin.reflect.jvm.internal.impl.protobuf.q) null, (j.b<?>) null, 104, bVar4, Integer.class);
        f43642m = i.j(l.F(), null, (kotlin.reflect.jvm.internal.impl.protobuf.q) null, (j.b<?>) null, 101, bVar4, Integer.class);
        f43643n = i.i(l.F(), n.T(), (j.b<?>) null, 102, bVar, false, n.class);
    }

    public static void a(g gVar) {
        gVar.a(f43630a);
        gVar.a(f43631b);
        gVar.a(f43632c);
        gVar.a(f43633d);
        gVar.a(f43634e);
        gVar.a(f43635f);
        gVar.a(f43636g);
        gVar.a(f43637h);
        gVar.a(f43638i);
        gVar.a(f43639j);
        gVar.a(f43640k);
        gVar.a(f43641l);
        gVar.a(f43642m);
        gVar.a(f43643n);
    }

    public static final class b extends i implements r {

        /* renamed from: h  reason: collision with root package name */
        private static final b f43644h;

        /* renamed from: i  reason: collision with root package name */
        public static kotlin.reflect.jvm.internal.impl.protobuf.s<b> f43645i = new C0807a();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final kotlin.reflect.jvm.internal.impl.protobuf.d f43646b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f43647c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f43648d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f43649e;

        /* renamed from: f  reason: collision with root package name */
        private byte f43650f;

        /* renamed from: g  reason: collision with root package name */
        private int f43651g;

        /* renamed from: lm.a$b$a  reason: collision with other inner class name */
        static class C0807a extends kotlin.reflect.jvm.internal.impl.protobuf.b<b> {
            C0807a() {
            }

            /* renamed from: m */
            public b c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
                return new b(eVar, gVar);
            }
        }

        /* renamed from: lm.a$b$b  reason: collision with other inner class name */
        public static final class C0808b extends i.b<b, C0808b> implements r {

            /* renamed from: b  reason: collision with root package name */
            private int f43652b;

            /* renamed from: c  reason: collision with root package name */
            private int f43653c;

            /* renamed from: d  reason: collision with root package name */
            private int f43654d;

            private C0808b() {
                o();
            }

            /* access modifiers changed from: private */
            public static C0808b n() {
                return new C0808b();
            }

            private void o() {
            }

            /* renamed from: k */
            public b build() {
                b l10 = l();
                if (l10.isInitialized()) {
                    return l10;
                }
                throw a.C0781a.c(l10);
            }

            public b l() {
                b bVar = new b((i.b) this);
                int i10 = this.f43652b;
                int i11 = 1;
                if ((i10 & 1) != 1) {
                    i11 = 0;
                }
                int unused = bVar.f43648d = this.f43653c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                int unused2 = bVar.f43649e = this.f43654d;
                int unused3 = bVar.f43647c = i11;
                return bVar;
            }

            /* renamed from: m */
            public C0808b e() {
                return n().h(l());
            }

            /* renamed from: p */
            public C0808b g(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws IOException {
                b bVar;
                b bVar2 = null;
                try {
                    b c10 = b.f43645i.c(eVar, gVar);
                    if (c10 != null) {
                        h(c10);
                    }
                    return this;
                } catch (k e10) {
                    bVar = (b) e10.a();
                    throw e10;
                } catch (Throwable th2) {
                    th = th2;
                    bVar2 = bVar;
                }
                if (bVar2 != null) {
                    h(bVar2);
                }
                throw th;
            }

            /* renamed from: q */
            public C0808b h(b bVar) {
                if (bVar == b.q()) {
                    return this;
                }
                if (bVar.u()) {
                    s(bVar.s());
                }
                if (bVar.t()) {
                    r(bVar.r());
                }
                i(f().c(bVar.f43646b));
                return this;
            }

            public C0808b r(int i10) {
                this.f43652b |= 2;
                this.f43654d = i10;
                return this;
            }

            public C0808b s(int i10) {
                this.f43652b |= 1;
                this.f43653c = i10;
                return this;
            }
        }

        static {
            b bVar = new b(true);
            f43644h = bVar;
            bVar.v();
        }

        public static b q() {
            return f43644h;
        }

        private void v() {
            this.f43648d = 0;
            this.f43649e = 0;
        }

        public static C0808b w() {
            return C0808b.n();
        }

        public static C0808b x(b bVar) {
            return w().h(bVar);
        }

        public void a(f fVar) throws IOException {
            getSerializedSize();
            if ((this.f43647c & 1) == 1) {
                fVar.a0(1, this.f43648d);
            }
            if ((this.f43647c & 2) == 2) {
                fVar.a0(2, this.f43649e);
            }
            fVar.i0(this.f43646b);
        }

        public kotlin.reflect.jvm.internal.impl.protobuf.s<b> getParserForType() {
            return f43645i;
        }

        public int getSerializedSize() {
            int i10 = this.f43651g;
            if (i10 != -1) {
                return i10;
            }
            int i11 = 0;
            if ((this.f43647c & 1) == 1) {
                i11 = 0 + f.o(1, this.f43648d);
            }
            if ((this.f43647c & 2) == 2) {
                i11 += f.o(2, this.f43649e);
            }
            int size = i11 + this.f43646b.size();
            this.f43651g = size;
            return size;
        }

        public final boolean isInitialized() {
            byte b10 = this.f43650f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f43650f = 1;
            return true;
        }

        public int r() {
            return this.f43649e;
        }

        public int s() {
            return this.f43648d;
        }

        public boolean t() {
            return (this.f43647c & 2) == 2;
        }

        public boolean u() {
            return (this.f43647c & 1) == 1;
        }

        /* renamed from: y */
        public C0808b newBuilderForType() {
            return w();
        }

        /* renamed from: z */
        public C0808b toBuilder() {
            return x(this);
        }

        private b(i.b bVar) {
            super(bVar);
            this.f43650f = -1;
            this.f43651g = -1;
            this.f43646b = bVar.f();
        }

        private b(boolean z10) {
            this.f43650f = -1;
            this.f43651g = -1;
            this.f43646b = kotlin.reflect.jvm.internal.impl.protobuf.d.f42670a;
        }

        private b(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
            this.f43650f = -1;
            this.f43651g = -1;
            v();
            d.b q10 = kotlin.reflect.jvm.internal.impl.protobuf.d.q();
            f J = f.J(q10, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    int K = eVar.K();
                    if (K != 0) {
                        if (K == 8) {
                            this.f43647c |= 1;
                            this.f43648d = eVar.s();
                        } else if (K == 16) {
                            this.f43647c |= 2;
                            this.f43649e = eVar.s();
                        } else if (!k(eVar, J, gVar, K)) {
                        }
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                } catch (Throwable th2) {
                    try {
                        J.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f43646b = q10.m();
                        throw th3;
                    }
                    this.f43646b = q10.m();
                    h();
                    throw th2;
                }
            }
            try {
                J.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f43646b = q10.m();
                throw th4;
            }
            this.f43646b = q10.m();
            h();
        }
    }

    public static final class c extends i implements r {

        /* renamed from: h  reason: collision with root package name */
        private static final c f43655h;

        /* renamed from: i  reason: collision with root package name */
        public static kotlin.reflect.jvm.internal.impl.protobuf.s<c> f43656i = new C0809a();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final kotlin.reflect.jvm.internal.impl.protobuf.d f43657b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f43658c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f43659d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f43660e;

        /* renamed from: f  reason: collision with root package name */
        private byte f43661f;

        /* renamed from: g  reason: collision with root package name */
        private int f43662g;

        /* renamed from: lm.a$c$a  reason: collision with other inner class name */
        static class C0809a extends kotlin.reflect.jvm.internal.impl.protobuf.b<c> {
            C0809a() {
            }

            /* renamed from: m */
            public c c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
                return new c(eVar, gVar);
            }
        }

        public static final class b extends i.b<c, b> implements r {

            /* renamed from: b  reason: collision with root package name */
            private int f43663b;

            /* renamed from: c  reason: collision with root package name */
            private int f43664c;

            /* renamed from: d  reason: collision with root package name */
            private int f43665d;

            private b() {
                o();
            }

            /* access modifiers changed from: private */
            public static b n() {
                return new b();
            }

            private void o() {
            }

            /* renamed from: k */
            public c build() {
                c l10 = l();
                if (l10.isInitialized()) {
                    return l10;
                }
                throw a.C0781a.c(l10);
            }

            public c l() {
                c cVar = new c((i.b) this);
                int i10 = this.f43663b;
                int i11 = 1;
                if ((i10 & 1) != 1) {
                    i11 = 0;
                }
                int unused = cVar.f43659d = this.f43664c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                int unused2 = cVar.f43660e = this.f43665d;
                int unused3 = cVar.f43658c = i11;
                return cVar;
            }

            /* renamed from: m */
            public b e() {
                return n().h(l());
            }

            /* renamed from: p */
            public b g(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws IOException {
                c cVar;
                c cVar2 = null;
                try {
                    c c10 = c.f43656i.c(eVar, gVar);
                    if (c10 != null) {
                        h(c10);
                    }
                    return this;
                } catch (k e10) {
                    cVar = (c) e10.a();
                    throw e10;
                } catch (Throwable th2) {
                    th = th2;
                    cVar2 = cVar;
                }
                if (cVar2 != null) {
                    h(cVar2);
                }
                throw th;
            }

            /* renamed from: q */
            public b h(c cVar) {
                if (cVar == c.q()) {
                    return this;
                }
                if (cVar.u()) {
                    s(cVar.s());
                }
                if (cVar.t()) {
                    r(cVar.r());
                }
                i(f().c(cVar.f43657b));
                return this;
            }

            public b r(int i10) {
                this.f43663b |= 2;
                this.f43665d = i10;
                return this;
            }

            public b s(int i10) {
                this.f43663b |= 1;
                this.f43664c = i10;
                return this;
            }
        }

        static {
            c cVar = new c(true);
            f43655h = cVar;
            cVar.v();
        }

        public static c q() {
            return f43655h;
        }

        private void v() {
            this.f43659d = 0;
            this.f43660e = 0;
        }

        public static b w() {
            return b.n();
        }

        public static b x(c cVar) {
            return w().h(cVar);
        }

        public void a(f fVar) throws IOException {
            getSerializedSize();
            if ((this.f43658c & 1) == 1) {
                fVar.a0(1, this.f43659d);
            }
            if ((this.f43658c & 2) == 2) {
                fVar.a0(2, this.f43660e);
            }
            fVar.i0(this.f43657b);
        }

        public kotlin.reflect.jvm.internal.impl.protobuf.s<c> getParserForType() {
            return f43656i;
        }

        public int getSerializedSize() {
            int i10 = this.f43662g;
            if (i10 != -1) {
                return i10;
            }
            int i11 = 0;
            if ((this.f43658c & 1) == 1) {
                i11 = 0 + f.o(1, this.f43659d);
            }
            if ((this.f43658c & 2) == 2) {
                i11 += f.o(2, this.f43660e);
            }
            int size = i11 + this.f43657b.size();
            this.f43662g = size;
            return size;
        }

        public final boolean isInitialized() {
            byte b10 = this.f43661f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f43661f = 1;
            return true;
        }

        public int r() {
            return this.f43660e;
        }

        public int s() {
            return this.f43659d;
        }

        public boolean t() {
            return (this.f43658c & 2) == 2;
        }

        public boolean u() {
            return (this.f43658c & 1) == 1;
        }

        /* renamed from: y */
        public b newBuilderForType() {
            return w();
        }

        /* renamed from: z */
        public b toBuilder() {
            return x(this);
        }

        private c(i.b bVar) {
            super(bVar);
            this.f43661f = -1;
            this.f43662g = -1;
            this.f43657b = bVar.f();
        }

        private c(boolean z10) {
            this.f43661f = -1;
            this.f43662g = -1;
            this.f43657b = kotlin.reflect.jvm.internal.impl.protobuf.d.f42670a;
        }

        private c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
            this.f43661f = -1;
            this.f43662g = -1;
            v();
            d.b q10 = kotlin.reflect.jvm.internal.impl.protobuf.d.q();
            f J = f.J(q10, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    int K = eVar.K();
                    if (K != 0) {
                        if (K == 8) {
                            this.f43658c |= 1;
                            this.f43659d = eVar.s();
                        } else if (K == 16) {
                            this.f43658c |= 2;
                            this.f43660e = eVar.s();
                        } else if (!k(eVar, J, gVar, K)) {
                        }
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                } catch (Throwable th2) {
                    try {
                        J.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f43657b = q10.m();
                        throw th3;
                    }
                    this.f43657b = q10.m();
                    h();
                    throw th2;
                }
            }
            try {
                J.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f43657b = q10.m();
                throw th4;
            }
            this.f43657b = q10.m();
            h();
        }
    }

    public static final class d extends i implements r {

        /* renamed from: k  reason: collision with root package name */
        private static final d f43666k;

        /* renamed from: l  reason: collision with root package name */
        public static kotlin.reflect.jvm.internal.impl.protobuf.s<d> f43667l = new C0810a();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final kotlin.reflect.jvm.internal.impl.protobuf.d f43668b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f43669c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public b f43670d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public c f43671e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public c f43672f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public c f43673g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public c f43674h;

        /* renamed from: i  reason: collision with root package name */
        private byte f43675i;

        /* renamed from: j  reason: collision with root package name */
        private int f43676j;

        /* renamed from: lm.a$d$a  reason: collision with other inner class name */
        static class C0810a extends kotlin.reflect.jvm.internal.impl.protobuf.b<d> {
            C0810a() {
            }

            /* renamed from: m */
            public d c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
                return new d(eVar, gVar);
            }
        }

        public static final class b extends i.b<d, b> implements r {

            /* renamed from: b  reason: collision with root package name */
            private int f43677b;

            /* renamed from: c  reason: collision with root package name */
            private b f43678c = b.q();

            /* renamed from: d  reason: collision with root package name */
            private c f43679d = c.q();

            /* renamed from: e  reason: collision with root package name */
            private c f43680e = c.q();

            /* renamed from: f  reason: collision with root package name */
            private c f43681f = c.q();

            /* renamed from: g  reason: collision with root package name */
            private c f43682g = c.q();

            private b() {
                o();
            }

            /* access modifiers changed from: private */
            public static b n() {
                return new b();
            }

            private void o() {
            }

            /* renamed from: k */
            public d build() {
                d l10 = l();
                if (l10.isInitialized()) {
                    return l10;
                }
                throw a.C0781a.c(l10);
            }

            public d l() {
                d dVar = new d((i.b) this);
                int i10 = this.f43677b;
                int i11 = 1;
                if ((i10 & 1) != 1) {
                    i11 = 0;
                }
                b unused = dVar.f43670d = this.f43678c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                c unused2 = dVar.f43671e = this.f43679d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                c unused3 = dVar.f43672f = this.f43680e;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                c unused4 = dVar.f43673g = this.f43681f;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                c unused5 = dVar.f43674h = this.f43682g;
                int unused6 = dVar.f43669c = i11;
                return dVar;
            }

            /* renamed from: m */
            public b e() {
                return n().h(l());
            }

            public b p(c cVar) {
                if ((this.f43677b & 16) != 16 || this.f43682g == c.q()) {
                    this.f43682g = cVar;
                } else {
                    this.f43682g = c.x(this.f43682g).h(cVar).l();
                }
                this.f43677b |= 16;
                return this;
            }

            public b q(b bVar) {
                if ((this.f43677b & 1) != 1 || this.f43678c == b.q()) {
                    this.f43678c = bVar;
                } else {
                    this.f43678c = b.x(this.f43678c).h(bVar).l();
                }
                this.f43677b |= 1;
                return this;
            }

            /* renamed from: r */
            public b g(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws IOException {
                d dVar;
                d dVar2 = null;
                try {
                    d c10 = d.f43667l.c(eVar, gVar);
                    if (c10 != null) {
                        h(c10);
                    }
                    return this;
                } catch (k e10) {
                    dVar = (d) e10.a();
                    throw e10;
                } catch (Throwable th2) {
                    th = th2;
                    dVar2 = dVar;
                }
                if (dVar2 != null) {
                    h(dVar2);
                }
                throw th;
            }

            /* renamed from: s */
            public b h(d dVar) {
                if (dVar == d.t()) {
                    return this;
                }
                if (dVar.A()) {
                    q(dVar.v());
                }
                if (dVar.D()) {
                    v(dVar.y());
                }
                if (dVar.B()) {
                    t(dVar.w());
                }
                if (dVar.C()) {
                    u(dVar.x());
                }
                if (dVar.z()) {
                    p(dVar.u());
                }
                i(f().c(dVar.f43668b));
                return this;
            }

            public b t(c cVar) {
                if ((this.f43677b & 4) != 4 || this.f43680e == c.q()) {
                    this.f43680e = cVar;
                } else {
                    this.f43680e = c.x(this.f43680e).h(cVar).l();
                }
                this.f43677b |= 4;
                return this;
            }

            public b u(c cVar) {
                if ((this.f43677b & 8) != 8 || this.f43681f == c.q()) {
                    this.f43681f = cVar;
                } else {
                    this.f43681f = c.x(this.f43681f).h(cVar).l();
                }
                this.f43677b |= 8;
                return this;
            }

            public b v(c cVar) {
                if ((this.f43677b & 2) != 2 || this.f43679d == c.q()) {
                    this.f43679d = cVar;
                } else {
                    this.f43679d = c.x(this.f43679d).h(cVar).l();
                }
                this.f43677b |= 2;
                return this;
            }
        }

        static {
            d dVar = new d(true);
            f43666k = dVar;
            dVar.E();
        }

        private void E() {
            this.f43670d = b.q();
            this.f43671e = c.q();
            this.f43672f = c.q();
            this.f43673g = c.q();
            this.f43674h = c.q();
        }

        public static b F() {
            return b.n();
        }

        public static b G(d dVar) {
            return F().h(dVar);
        }

        public static d t() {
            return f43666k;
        }

        public boolean A() {
            return (this.f43669c & 1) == 1;
        }

        public boolean B() {
            return (this.f43669c & 4) == 4;
        }

        public boolean C() {
            return (this.f43669c & 8) == 8;
        }

        public boolean D() {
            return (this.f43669c & 2) == 2;
        }

        /* renamed from: H */
        public b newBuilderForType() {
            return F();
        }

        /* renamed from: I */
        public b toBuilder() {
            return G(this);
        }

        public void a(f fVar) throws IOException {
            getSerializedSize();
            if ((this.f43669c & 1) == 1) {
                fVar.d0(1, this.f43670d);
            }
            if ((this.f43669c & 2) == 2) {
                fVar.d0(2, this.f43671e);
            }
            if ((this.f43669c & 4) == 4) {
                fVar.d0(3, this.f43672f);
            }
            if ((this.f43669c & 8) == 8) {
                fVar.d0(4, this.f43673g);
            }
            if ((this.f43669c & 16) == 16) {
                fVar.d0(5, this.f43674h);
            }
            fVar.i0(this.f43668b);
        }

        public kotlin.reflect.jvm.internal.impl.protobuf.s<d> getParserForType() {
            return f43667l;
        }

        public int getSerializedSize() {
            int i10 = this.f43676j;
            if (i10 != -1) {
                return i10;
            }
            int i11 = 0;
            if ((this.f43669c & 1) == 1) {
                i11 = 0 + f.s(1, this.f43670d);
            }
            if ((this.f43669c & 2) == 2) {
                i11 += f.s(2, this.f43671e);
            }
            if ((this.f43669c & 4) == 4) {
                i11 += f.s(3, this.f43672f);
            }
            if ((this.f43669c & 8) == 8) {
                i11 += f.s(4, this.f43673g);
            }
            if ((this.f43669c & 16) == 16) {
                i11 += f.s(5, this.f43674h);
            }
            int size = i11 + this.f43668b.size();
            this.f43676j = size;
            return size;
        }

        public final boolean isInitialized() {
            byte b10 = this.f43675i;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f43675i = 1;
            return true;
        }

        public c u() {
            return this.f43674h;
        }

        public b v() {
            return this.f43670d;
        }

        public c w() {
            return this.f43672f;
        }

        public c x() {
            return this.f43673g;
        }

        public c y() {
            return this.f43671e;
        }

        public boolean z() {
            return (this.f43669c & 16) == 16;
        }

        private d(i.b bVar) {
            super(bVar);
            this.f43675i = -1;
            this.f43676j = -1;
            this.f43668b = bVar.f();
        }

        private d(boolean z10) {
            this.f43675i = -1;
            this.f43676j = -1;
            this.f43668b = kotlin.reflect.jvm.internal.impl.protobuf.d.f42670a;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: lm.a$b$b} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: lm.a$c$b} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: lm.a$c$b} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: lm.a$c$b} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: lm.a$c$b} */
        /* JADX WARNING: type inference failed for: r6v0 */
        /* JADX WARNING: type inference failed for: r6v11 */
        /* JADX WARNING: type inference failed for: r6v12 */
        /* JADX WARNING: type inference failed for: r6v13 */
        /* JADX WARNING: type inference failed for: r6v14 */
        /* JADX WARNING: type inference failed for: r6v15 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private d(kotlin.reflect.jvm.internal.impl.protobuf.e r8, kotlin.reflect.jvm.internal.impl.protobuf.g r9) throws kotlin.reflect.jvm.internal.impl.protobuf.k {
            /*
                r7 = this;
                r7.<init>()
                r0 = -1
                r7.f43675i = r0
                r7.f43676j = r0
                r7.E()
                kotlin.reflect.jvm.internal.impl.protobuf.d$b r0 = kotlin.reflect.jvm.internal.impl.protobuf.d.q()
                r1 = 1
                kotlin.reflect.jvm.internal.impl.protobuf.f r2 = kotlin.reflect.jvm.internal.impl.protobuf.f.J(r0, r1)
                r3 = 0
            L_0x0015:
                if (r3 != 0) goto L_0x0131
                int r4 = r8.K()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                if (r4 == 0) goto L_0x0101
                r5 = 10
                r6 = 0
                if (r4 == r5) goto L_0x00da
                r5 = 18
                if (r4 == r5) goto L_0x00b2
                r5 = 26
                if (r4 == r5) goto L_0x008a
                r5 = 34
                if (r4 == r5) goto L_0x0062
                r5 = 42
                if (r4 == r5) goto L_0x003a
                boolean r4 = r7.k(r8, r2, r9, r4)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                if (r4 != 0) goto L_0x0015
                goto L_0x0101
            L_0x003a:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r5 = 16
                r4 = r4 & r5
                if (r4 != r5) goto L_0x0047
                lm.a$c r4 = r7.f43674h     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c$b r6 = r4.toBuilder()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x0047:
                kotlin.reflect.jvm.internal.impl.protobuf.s<lm.a$c> r4 = lm.a.c.f43656i     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                kotlin.reflect.jvm.internal.impl.protobuf.q r4 = r8.u(r4, r9)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c r4 = (lm.a.c) r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43674h = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                if (r6 == 0) goto L_0x005c
                r6.h(r4)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c r4 = r6.l()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43674h = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x005c:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r4 = r4 | r5
                r7.f43669c = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                goto L_0x0015
            L_0x0062:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r5 = 8
                r4 = r4 & r5
                if (r4 != r5) goto L_0x006f
                lm.a$c r4 = r7.f43673g     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c$b r6 = r4.toBuilder()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x006f:
                kotlin.reflect.jvm.internal.impl.protobuf.s<lm.a$c> r4 = lm.a.c.f43656i     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                kotlin.reflect.jvm.internal.impl.protobuf.q r4 = r8.u(r4, r9)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c r4 = (lm.a.c) r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43673g = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                if (r6 == 0) goto L_0x0084
                r6.h(r4)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c r4 = r6.l()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43673g = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x0084:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r4 = r4 | r5
                r7.f43669c = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                goto L_0x0015
            L_0x008a:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r5 = 4
                r4 = r4 & r5
                if (r4 != r5) goto L_0x0096
                lm.a$c r4 = r7.f43672f     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c$b r6 = r4.toBuilder()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x0096:
                kotlin.reflect.jvm.internal.impl.protobuf.s<lm.a$c> r4 = lm.a.c.f43656i     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                kotlin.reflect.jvm.internal.impl.protobuf.q r4 = r8.u(r4, r9)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c r4 = (lm.a.c) r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43672f = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                if (r6 == 0) goto L_0x00ab
                r6.h(r4)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c r4 = r6.l()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43672f = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x00ab:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r4 = r4 | r5
                r7.f43669c = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                goto L_0x0015
            L_0x00b2:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r5 = 2
                r4 = r4 & r5
                if (r4 != r5) goto L_0x00be
                lm.a$c r4 = r7.f43671e     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c$b r6 = r4.toBuilder()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x00be:
                kotlin.reflect.jvm.internal.impl.protobuf.s<lm.a$c> r4 = lm.a.c.f43656i     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                kotlin.reflect.jvm.internal.impl.protobuf.q r4 = r8.u(r4, r9)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c r4 = (lm.a.c) r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43671e = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                if (r6 == 0) goto L_0x00d3
                r6.h(r4)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$c r4 = r6.l()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43671e = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x00d3:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r4 = r4 | r5
                r7.f43669c = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                goto L_0x0015
            L_0x00da:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r4 = r4 & r1
                if (r4 != r1) goto L_0x00e5
                lm.a$b r4 = r7.f43670d     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$b$b r6 = r4.toBuilder()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x00e5:
                kotlin.reflect.jvm.internal.impl.protobuf.s<lm.a$b> r4 = lm.a.b.f43645i     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                kotlin.reflect.jvm.internal.impl.protobuf.q r4 = r8.u(r4, r9)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$b r4 = (lm.a.b) r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43670d = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                if (r6 == 0) goto L_0x00fa
                r6.h(r4)     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                lm.a$b r4 = r6.l()     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r7.f43670d = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
            L_0x00fa:
                int r4 = r7.f43669c     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                r4 = r4 | r1
                r7.f43669c = r4     // Catch:{ k -> 0x0115, IOException -> 0x0106 }
                goto L_0x0015
            L_0x0101:
                r3 = 1
                goto L_0x0015
            L_0x0104:
                r8 = move-exception
                goto L_0x011b
            L_0x0106:
                r8 = move-exception
                kotlin.reflect.jvm.internal.impl.protobuf.k r9 = new kotlin.reflect.jvm.internal.impl.protobuf.k     // Catch:{ all -> 0x0104 }
                java.lang.String r8 = r8.getMessage()     // Catch:{ all -> 0x0104 }
                r9.<init>(r8)     // Catch:{ all -> 0x0104 }
                kotlin.reflect.jvm.internal.impl.protobuf.k r8 = r9.i(r7)     // Catch:{ all -> 0x0104 }
                throw r8     // Catch:{ all -> 0x0104 }
            L_0x0115:
                r8 = move-exception
                kotlin.reflect.jvm.internal.impl.protobuf.k r8 = r8.i(r7)     // Catch:{ all -> 0x0104 }
                throw r8     // Catch:{ all -> 0x0104 }
            L_0x011b:
                r2.I()     // Catch:{ IOException -> 0x011e, all -> 0x0125 }
            L_0x011e:
                kotlin.reflect.jvm.internal.impl.protobuf.d r9 = r0.m()
                r7.f43668b = r9
                goto L_0x012d
            L_0x0125:
                r8 = move-exception
                kotlin.reflect.jvm.internal.impl.protobuf.d r9 = r0.m()
                r7.f43668b = r9
                throw r8
            L_0x012d:
                r7.h()
                throw r8
            L_0x0131:
                r2.I()     // Catch:{ IOException -> 0x0134, all -> 0x013b }
            L_0x0134:
                kotlin.reflect.jvm.internal.impl.protobuf.d r8 = r0.m()
                r7.f43668b = r8
                goto L_0x0143
            L_0x013b:
                r8 = move-exception
                kotlin.reflect.jvm.internal.impl.protobuf.d r9 = r0.m()
                r7.f43668b = r9
                throw r8
            L_0x0143:
                r7.h()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: lm.a.d.<init>(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.g):void");
        }
    }
}
