package wf;

import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.j4;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.UserInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import qe.i;
import sk.m;
import tf.q;
import tf.u;

public final class s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final s f40719a = new s();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f40720b = o.a(a.f40721l);

    static final class a extends t implements Function0<se.c> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f40721l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final se.c invoke() {
            return se.c.f28179a.c();
        }
    }

    static final class b extends t implements Function1<List<? extends ne.b>, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a1 f40722l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f40723m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ String f40724n;

        static final class a extends t implements Function1<ne.d, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f40725l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ a1 f40726m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ ne.b f40727n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, a1 a1Var, ne.b bVar) {
                super(1);
                this.f40725l = str;
                this.f40726m = a1Var;
                this.f40727n = bVar;
            }

            public final void a(ne.d dVar) {
                if (dVar != null) {
                    s sVar = s.f40719a;
                    if (Intrinsics.a(sVar.j(dVar.d()), sVar.j(this.f40725l))) {
                        sVar.d(this.f40726m, new i(this.f40727n.b(), dVar));
                    } else {
                        sVar.d(this.f40726m, new i((String) null, (ne.d) null, 2, (DefaultConstructorMarker) null));
                    }
                } else {
                    s.f40719a.d(this.f40726m, new i((String) null, (ne.d) null, 2, (DefaultConstructorMarker) null));
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ne.d) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a1 a1Var, String str, String str2) {
            super(1);
            this.f40722l = a1Var;
            this.f40723m = str;
            this.f40724n = str2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<ne.b>) (List) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull List<ne.b> list) {
            if (!list.isEmpty()) {
                ne.b bVar = list.get(0);
                boolean d10 = bVar != null ? bVar.d() : false;
                ne.b bVar2 = list.get(0);
                boolean c10 = bVar2 != null ? bVar2.c() : false;
                if (d10) {
                    ne.b bVar3 = list.get(0);
                    if (bVar3 != null) {
                        s.f40719a.e(this.f40723m, this.f40724n, bVar3.a(), this.f40722l);
                    }
                } else if (c10) {
                    ne.b bVar4 = list.get(0);
                    if (bVar4 != null) {
                        se.c.j(s.f40719a.h(), bVar4.a(), new a(this.f40724n, this.f40722l, bVar4), (Function1) null, 4, (Object) null);
                    }
                } else {
                    s.f40719a.d(this.f40722l, new i((String) null, (ne.d) null, 2, (DefaultConstructorMarker) null));
                }
            } else {
                s.f40719a.d(this.f40722l, new i((String) null, (ne.d) null, 2, (DefaultConstructorMarker) null));
            }
        }
    }

    static final class c extends t implements Function1<ne.c, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a1 f40728l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a1 a1Var) {
            super(1);
            this.f40728l = a1Var;
        }

        public final void a(ne.c cVar) {
            s.f40719a.d(this.f40728l, new i((String) null, (ne.d) null, 2, (DefaultConstructorMarker) null));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ne.c) obj);
            return Unit.f39065a;
        }
    }

    static final class d extends t implements Function1<List<? extends ne.b>, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f40729l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f40730m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ a1 f40731n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ String f40732o;

        static final class a extends t implements Function1<ne.d, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a1 f40733l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ List<ne.b> f40734m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ String f40735n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(a1 a1Var, List<ne.b> list, String str) {
                super(1);
                this.f40733l = a1Var;
                this.f40734m = list;
                this.f40735n = str;
            }

            public final void a(ne.d dVar) {
                s.f40719a.d(this.f40733l, new qe.a(this.f40734m, this.f40735n));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ne.d) obj);
                return Unit.f39065a;
            }
        }

        static final class b extends t implements Function1<ne.c, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a1 f40736l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ List<ne.b> f40737m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ String f40738n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(a1 a1Var, List<ne.b> list, String str) {
                super(1);
                this.f40736l = a1Var;
                this.f40737m = list;
                this.f40738n = str;
            }

            public final void a(ne.c cVar) {
                s.f40719a.d(this.f40736l, new qe.a(this.f40737m, this.f40738n));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ne.c) obj);
                return Unit.f39065a;
            }
        }

        static final class c extends t implements Function1<ne.d, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a1 f40739l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ List<ne.b> f40740m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ String f40741n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(a1 a1Var, List<ne.b> list, String str) {
                super(1);
                this.f40739l = a1Var;
                this.f40740m = list;
                this.f40741n = str;
            }

            public final void a(ne.d dVar) {
                s.f40719a.d(this.f40739l, new qe.a(this.f40740m, this.f40741n));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ne.d) obj);
                return Unit.f39065a;
            }
        }

        /* renamed from: wf.s$d$d  reason: collision with other inner class name */
        static final class C0717d extends t implements Function1<ne.c, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a1 f40742l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f40743m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0717d(a1 a1Var, String str) {
                super(1);
                this.f40742l = a1Var;
                this.f40743m = str;
            }

            public final void a(ne.c cVar) {
                s.f40719a.d(this.f40742l, new qe.a(r.j(), this.f40743m));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ne.c) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, boolean z10, a1 a1Var, String str2) {
            super(1);
            this.f40729l = str;
            this.f40730m = z10;
            this.f40731n = a1Var;
            this.f40732o = str2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<ne.b>) (List) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull List<ne.b> list) {
            String a10;
            String a11;
            if (list.size() == 1) {
                ne.b bVar = list.get(0);
                boolean d10 = bVar != null ? bVar.d() : false;
                ne.b bVar2 = list.get(0);
                boolean c10 = bVar2 != null ? bVar2.c() : false;
                if (d10) {
                    ne.b bVar3 = list.get(0);
                    if (bVar3 != null) {
                        s.f40719a.f(this.f40732o, this.f40729l, this.f40730m, bVar3.a(), this.f40731n);
                    }
                } else if (!c10) {
                    s.f40719a.d(this.f40731n, new qe.a(r.j(), this.f40732o));
                } else if (!(!r.E(this.f40729l)) || !this.f40730m) {
                    s.f40719a.d(this.f40731n, new qe.a(list, this.f40732o));
                } else {
                    ne.b bVar4 = list.get(0);
                    if (bVar4 != null && (a11 = bVar4.a()) != null) {
                        a1 a1Var = this.f40731n;
                        String str = this.f40732o;
                        s.f40719a.h().i(a11, new a(a1Var, list, str), new b(a1Var, list, str));
                    }
                }
            } else if (!list.isEmpty()) {
                ne.b bVar5 = list.get(0);
                if (bVar5 != null ? bVar5.d() : false) {
                    ne.b bVar6 = list.get(0);
                    if (bVar6 != null) {
                        s.f40719a.f(this.f40732o, this.f40729l, this.f40730m, bVar6.a(), this.f40731n);
                    }
                } else if (!(!r.E(this.f40729l)) || !this.f40730m) {
                    ArrayList arrayList = new ArrayList();
                    for (T next : list) {
                        ne.b bVar7 = (ne.b) next;
                        if (bVar7 != null ? bVar7.c() : false) {
                            arrayList.add(next);
                        }
                    }
                    s.f40719a.d(this.f40731n, new qe.a(arrayList, this.f40732o));
                } else {
                    ne.b bVar8 = list.get(0);
                    if (bVar8 != null && (a10 = bVar8.a()) != null) {
                        a1 a1Var2 = this.f40731n;
                        String str2 = this.f40732o;
                        s.f40719a.h().i(a10, new c(a1Var2, list, str2), new C0717d(a1Var2, str2));
                    }
                }
            } else {
                s.f40719a.d(this.f40731n, new qe.a(r.j(), this.f40732o));
            }
        }
    }

    static final class e extends t implements Function1<ne.c, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a1 f40744l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f40745m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a1 a1Var, String str) {
            super(1);
            this.f40744l = a1Var;
            this.f40745m = str;
        }

        public final void a(ne.c cVar) {
            s.f40719a.d(this.f40744l, new qe.a(r.j(), this.f40745m));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ne.c) obj);
            return Unit.f39065a;
        }
    }

    static final class f extends t implements Function1<ne.d, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a1 f40746l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(a1 a1Var) {
            super(1);
            this.f40746l = a1Var;
        }

        public final void a(ne.d dVar) {
            s.f40719a.d(this.f40746l, dVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ne.d) obj);
            return Unit.f39065a;
        }
    }

    private s() {
    }

    /* access modifiers changed from: private */
    public final void d(a1 a1Var, Object obj) {
        a1Var.a((Object) null, obj, (Error) null);
    }

    /* access modifiers changed from: private */
    public final se.c h() {
        return (se.c) f40720b.getValue();
    }

    /* access modifiers changed from: private */
    public final String j(String str) {
        return r.L(str, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, "", false, 4, (Object) null);
    }

    public final void e(@NotNull String str, @NotNull String str2, String str3, @NotNull a1 a1Var) {
        String str4;
        a1 a1Var2 = a1Var;
        String j10 = j(str);
        String obj = s.n1(j10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str2).toString();
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            str4 = F2.getCountryCode();
        } else {
            str4 = null;
        }
        se.c.g(h(), obj, (Boolean) null, str3, (String) null, str4, (Integer) null, (String) null, (Boolean) null, (String) null, (String) null, new b(a1Var2, obj, str), new c(a1Var2), 1002, (Object) null);
    }

    public final void f(@NotNull String str, @NotNull String str2, boolean z10, String str3, @NotNull a1 a1Var) {
        String str4;
        String str5;
        String str6 = str;
        boolean z11 = z10;
        a1 a1Var2 = a1Var;
        if (!j4.f31247a.E()) {
            d(a1Var2, new qe.a(r.j(), str6));
            return;
        }
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            str4 = F2.getCountryCode();
        } else {
            str4 = null;
        }
        String str7 = str4;
        se.c h10 = h();
        if (z11) {
            str5 = str2;
        } else {
            str5 = str6;
        }
        se.c.g(h10, str5, (Boolean) null, str3, (String) null, str7, (Integer) null, (String) null, (Boolean) null, (String) null, (String) null, new d(str2, z11, a1Var2, str6), new e(a1Var2, str6), 1002, (Object) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: le.k0} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String g(boolean r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            if (r7 == 0) goto L_0x0044
            java.lang.String r7 = we.p1.C(r8)
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toUpperCase(r8)
            r8 = 3
            r1 = 0
            java.util.List r8 = we.a.h(r1, r1, r8, r1)
            java.util.Iterator r8 = r8.iterator()
        L_0x0018:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L_0x0038
            java.lang.Object r2 = r8.next()
            r3 = r2
            le.k0 r3 = (le.k0) r3
            java.lang.String r3 = r3.a()
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toUpperCase(r4)
            r4 = 0
            r5 = 2
            boolean r3 = kotlin.text.s.W(r7, r3, r4, r5, r1)
            if (r3 == 0) goto L_0x0018
            r1 = r2
        L_0x0038:
            le.k0 r1 = (le.k0) r1
            if (r1 == 0) goto L_0x0044
            java.lang.String r7 = r1.b()
            if (r7 != 0) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r0 = r7
        L_0x0044:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wf.s.g(boolean, java.lang.String):java.lang.String");
    }

    public final String i() {
        q c10 = q.f39874p0.c();
        u uVar = u.f39939v0;
        if (Intrinsics.a(c10, uVar)) {
            return uVar.o().toUpperCase(Locale.ROOT);
        }
        return null;
    }

    public final void k(@NotNull String str, @NotNull a1 a1Var) {
        se.c.j(h(), str, new f(a1Var), (Function1) null, 4, (Object) null);
    }
}
