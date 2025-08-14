package gm;

import bn.n;
import gm.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.h0;
import pl.j1;
import pl.k0;
import pl.x;
import rm.a0;
import rm.g;
import rm.h;
import rm.j;
import rm.k;
import rm.m;
import rm.q;
import rm.r;
import rm.u;
import rm.y;
import rm.z;
import ym.e;

public final class d extends a<c, g<?>> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final h0 f41645c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final k0 f41646d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final e f41647e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private mm.e f41648f = mm.e.f43998i;

    private abstract class a implements s.a {

        /* renamed from: gm.d$a$a  reason: collision with other inner class name */
        public static final class C0751a implements s.a {

            /* renamed from: a  reason: collision with root package name */
            private final /* synthetic */ s.a f41650a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ s.a f41651b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ a f41652c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ f f41653d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ ArrayList<c> f41654e;

            C0751a(s.a aVar, a aVar2, f fVar, ArrayList<c> arrayList) {
                this.f41651b = aVar;
                this.f41652c = aVar2;
                this.f41653d = fVar;
                this.f41654e = arrayList;
                this.f41650a = aVar;
            }

            public void a() {
                this.f41651b.a();
                this.f41652c.h(this.f41653d, new rm.a((c) z.H0(this.f41654e)));
            }

            public void b(f fVar, @NotNull rm.f fVar2) {
                this.f41650a.b(fVar, fVar2);
            }

            public void c(f fVar, @NotNull nm.b bVar, @NotNull f fVar2) {
                this.f41650a.c(fVar, bVar, fVar2);
            }

            public s.b d(f fVar) {
                return this.f41650a.d(fVar);
            }

            public s.a e(f fVar, @NotNull nm.b bVar) {
                return this.f41650a.e(fVar, bVar);
            }

            public void f(f fVar, Object obj) {
                this.f41650a.f(fVar, obj);
            }
        }

        public static final class b implements s.b {
            /* access modifiers changed from: private */
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public final ArrayList<g<?>> f41655a = new ArrayList<>();

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ d f41656b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ f f41657c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ a f41658d;

            /* renamed from: gm.d$a$b$a  reason: collision with other inner class name */
            public static final class C0752a implements s.a {

                /* renamed from: a  reason: collision with root package name */
                private final /* synthetic */ s.a f41659a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ s.a f41660b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ b f41661c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ ArrayList<c> f41662d;

                C0752a(s.a aVar, b bVar, ArrayList<c> arrayList) {
                    this.f41660b = aVar;
                    this.f41661c = bVar;
                    this.f41662d = arrayList;
                    this.f41659a = aVar;
                }

                public void a() {
                    this.f41660b.a();
                    this.f41661c.f41655a.add(new rm.a((c) z.H0(this.f41662d)));
                }

                public void b(f fVar, @NotNull rm.f fVar2) {
                    this.f41659a.b(fVar, fVar2);
                }

                public void c(f fVar, @NotNull nm.b bVar, @NotNull f fVar2) {
                    this.f41659a.c(fVar, bVar, fVar2);
                }

                public s.b d(f fVar) {
                    return this.f41659a.d(fVar);
                }

                public s.a e(f fVar, @NotNull nm.b bVar) {
                    return this.f41659a.e(fVar, bVar);
                }

                public void f(f fVar, Object obj) {
                    this.f41659a.f(fVar, obj);
                }
            }

            b(d dVar, f fVar, a aVar) {
                this.f41656b = dVar;
                this.f41657c = fVar;
                this.f41658d = aVar;
            }

            public void a() {
                this.f41658d.g(this.f41657c, this.f41655a);
            }

            public s.a b(@NotNull nm.b bVar) {
                ArrayList arrayList = new ArrayList();
                return new C0752a(this.f41656b.w(bVar, a1.f45488a, arrayList), this, arrayList);
            }

            public void c(@NotNull rm.f fVar) {
                this.f41655a.add(new q(fVar));
            }

            public void d(Object obj) {
                this.f41655a.add(this.f41656b.J(this.f41657c, obj));
            }

            public void e(@NotNull nm.b bVar, @NotNull f fVar) {
                this.f41655a.add(new j(bVar, fVar));
            }
        }

        public a() {
        }

        public void b(f fVar, @NotNull rm.f fVar2) {
            h(fVar, new q(fVar2));
        }

        public void c(f fVar, @NotNull nm.b bVar, @NotNull f fVar2) {
            h(fVar, new j(bVar, fVar2));
        }

        public s.b d(f fVar) {
            return new b(d.this, fVar, this);
        }

        public s.a e(f fVar, @NotNull nm.b bVar) {
            ArrayList arrayList = new ArrayList();
            return new C0751a(d.this.w(bVar, a1.f45488a, arrayList), this, fVar, arrayList);
        }

        public void f(f fVar, Object obj) {
            h(fVar, d.this.J(fVar, obj));
        }

        public abstract void g(f fVar, @NotNull ArrayList<g<?>> arrayList);

        public abstract void h(f fVar, @NotNull g<?> gVar);
    }

    public static final class b extends a {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final HashMap<f, g<?>> f41663b = new HashMap<>();

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f41664c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ pl.e f41665d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ nm.b f41666e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ List<c> f41667f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ a1 f41668g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(d dVar, pl.e eVar, nm.b bVar, List<c> list, a1 a1Var) {
            super();
            this.f41664c = dVar;
            this.f41665d = eVar;
            this.f41666e = bVar;
            this.f41667f = list;
            this.f41668g = a1Var;
        }

        public void a() {
            if (!this.f41664c.D(this.f41666e, this.f41663b) && !this.f41664c.v(this.f41666e)) {
                this.f41667f.add(new kotlin.reflect.jvm.internal.impl.descriptors.annotations.d(this.f41665d.n(), this.f41663b, this.f41668g));
            }
        }

        public void g(f fVar, @NotNull ArrayList<g<?>> arrayList) {
            if (fVar != null) {
                j1 b10 = yl.a.b(fVar, this.f41665d);
                if (b10 != null) {
                    this.f41663b.put(fVar, h.f46357a.a(jn.a.c(arrayList), b10.getType()));
                } else if (this.f41664c.v(this.f41666e) && Intrinsics.a(fVar.c(), "value")) {
                    ArrayList<rm.a> arrayList2 = new ArrayList<>();
                    for (T next : arrayList) {
                        if (next instanceof rm.a) {
                            arrayList2.add(next);
                        }
                    }
                    List<c> list = this.f41667f;
                    for (rm.a b11 : arrayList2) {
                        list.add((c) b11.b());
                    }
                }
            }
        }

        public void h(f fVar, @NotNull g<?> gVar) {
            if (fVar != null) {
                this.f41663b.put(fVar, gVar);
            }
        }
    }

    public d(@NotNull h0 h0Var, @NotNull k0 k0Var, @NotNull n nVar, @NotNull q qVar) {
        super(nVar, qVar);
        this.f41645c = h0Var;
        this.f41646d = k0Var;
        this.f41647e = new e(h0Var, k0Var);
    }

    /* access modifiers changed from: private */
    public final g<?> J(f fVar, Object obj) {
        g<?> c10 = h.f46357a.c(obj, this.f41645c);
        if (c10 != null) {
            return c10;
        }
        k.a aVar = k.f46361b;
        return aVar.a("Unsupported annotation argument: " + fVar);
    }

    private final pl.e M(nm.b bVar) {
        return x.c(this.f41645c, bVar, this.f41646d);
    }

    /* access modifiers changed from: protected */
    /* renamed from: K */
    public g<?> F(@NotNull String str, @NotNull Object obj) {
        boolean z10 = false;
        if (s.W("ZBCS", str, false, 2, (Object) null)) {
            int intValue = ((Integer) obj).intValue();
            int hashCode = str.hashCode();
            if (hashCode != 66) {
                if (hashCode != 67) {
                    if (hashCode != 83) {
                        if (hashCode == 90 && str.equals("Z")) {
                            if (intValue != 0) {
                                z10 = true;
                            }
                            obj = Boolean.valueOf(z10);
                        }
                    } else if (str.equals("S")) {
                        obj = Short.valueOf((short) intValue);
                    }
                } else if (str.equals("C")) {
                    obj = Character.valueOf((char) intValue);
                }
            } else if (str.equals("B")) {
                obj = Byte.valueOf((byte) intValue);
            }
            throw new AssertionError(str);
        }
        return h.f46357a.c(obj, this.f41645c);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L */
    public c z(@NotNull im.b bVar, @NotNull km.c cVar) {
        return this.f41647e.a(bVar, cVar);
    }

    public void N(@NotNull mm.e eVar) {
        this.f41648f = eVar;
    }

    /* access modifiers changed from: protected */
    /* renamed from: O */
    public g<?> H(@NotNull g<?> gVar) {
        g<?> zVar;
        if (gVar instanceof rm.d) {
            zVar = new rm.x(((Number) ((rm.d) gVar).b()).byteValue());
        } else if (gVar instanceof u) {
            zVar = new a0(((Number) ((u) gVar).b()).shortValue());
        } else if (gVar instanceof m) {
            zVar = new y(((Number) ((m) gVar).b()).intValue());
        } else if (!(gVar instanceof r)) {
            return gVar;
        } else {
            zVar = new z(((Number) ((r) gVar).b()).longValue());
        }
        return zVar;
    }

    @NotNull
    public mm.e t() {
        return this.f41648f;
    }

    /* access modifiers changed from: protected */
    public s.a w(@NotNull nm.b bVar, @NotNull a1 a1Var, @NotNull List<c> list) {
        return new b(this, M(bVar), bVar, list, a1Var);
    }
}
