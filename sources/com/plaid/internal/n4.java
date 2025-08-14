package com.plaid.internal;

import com.plaid.internal.fh;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkSuccess;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class n4 {

    public static final class a extends n4 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final String f22884a;

        public a(@NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f22884a = str;
        }
    }

    public static final class b extends n4 {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f22885a;

        public b(boolean z10) {
            super((DefaultConstructorMarker) null);
            this.f22885a = z10;
        }
    }

    public static final class c extends n4 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final LinkExit f22886a;

        public c(@NotNull LinkExit linkExit) {
            super((DefaultConstructorMarker) null);
            this.f22886a = linkExit;
        }
    }

    public static final class d extends n4 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final d f22887a = new d();

        public d() {
            super((DefaultConstructorMarker) null);
        }
    }

    public static final class e extends n4 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final String f22888a;

        public e(@NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f22888a = str;
        }
    }

    public static final class f extends n4 {
        public f(@NotNull String str, @NotNull String str2, @NotNull String str3, long j10, @NotNull String str4) {
            super((DefaultConstructorMarker) null);
        }
    }

    public static abstract class g<F extends fh<?>> extends n4 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Function1<lh, F> f22889a;

        public static final class a extends g<e0> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22890b;

            /* renamed from: com.plaid.internal.n4$g$a$a  reason: collision with other inner class name */
            public /* synthetic */ class C0333a extends kotlin.jvm.internal.p implements Function1<lh, e0> {
                public C0333a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (e0) e0.class.newInstance().a((lh) obj);
                }
            }

            public a(@NotNull lh lhVar) {
                super(new C0333a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22890b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22890b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof a) && Intrinsics.a(this.f22890b, ((a) obj).f22890b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22890b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("Button(pane=");
                a10.append(this.f22890b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class b extends g<g0> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22891b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, g0> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (g0) g0.class.newInstance().a((lh) obj);
                }
            }

            public b(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22891b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22891b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof b) && Intrinsics.a(this.f22891b, ((b) obj).f22891b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22891b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("ButtonList(pane=");
                a10.append(this.f22891b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class c extends g<n0> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22892b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, n0> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (n0) n0.class.newInstance().a((lh) obj);
                }
            }

            public c(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22892b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22892b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && Intrinsics.a(this.f22892b, ((c) obj).f22892b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22892b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("ButtonWithAccordion(pane=");
                a10.append(this.f22892b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class d extends g<t0> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22893b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, t0> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (t0) t0.class.newInstance().a((lh) obj);
                }
            }

            public d(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22893b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22893b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof d) && Intrinsics.a(this.f22893b, ((d) obj).f22893b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22893b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("ButtonWithCards(pane=");
                a10.append(this.f22893b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class e extends g<y0> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22894b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, y0> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (y0) y0.class.newInstance().a((lh) obj);
                }
            }

            public e(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22894b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22894b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof e) && Intrinsics.a(this.f22894b, ((e) obj).f22894b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22894b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("ButtonWithTable(pane=");
                a10.append(this.f22894b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class f extends g<e1> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22895b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, e1> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (e1) e1.class.newInstance().a((lh) obj);
                }
            }

            public f(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22895b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22895b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof f) && Intrinsics.a(this.f22895b, ((f) obj).f22895b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22895b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("ButtonWithWebview(pane=");
                a10.append(this.f22895b);
                a10.append(')');
                return a10.toString();
            }
        }

        /* renamed from: com.plaid.internal.n4$g$g  reason: collision with other inner class name */
        public static final class C0334g extends g<p1> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22896b;

            /* renamed from: com.plaid.internal.n4$g$g$a */
            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, p1> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (p1) p1.class.newInstance().a((lh) obj);
                }
            }

            public C0334g(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22896b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22896b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0334g) && Intrinsics.a(this.f22896b, ((C0334g) obj).f22896b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22896b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("Challenge(pane=");
                a10.append(this.f22896b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class h extends g<f3> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22897b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, f3> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (f3) f3.class.newInstance().a((lh) obj);
                }
            }

            public h(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22897b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22897b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof h) && Intrinsics.a(this.f22897b, ((h) obj).f22897b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22897b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("Consent(pane=");
                a10.append(this.f22897b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class i extends g<f4> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22898b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, f4> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (f4) f4.class.newInstance().a((lh) obj);
                }
            }

            public i(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22898b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22898b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof i) && Intrinsics.a(this.f22898b, ((i) obj).f22898b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22898b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("Credentials(pane=");
                a10.append(this.f22898b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class j extends g<c5> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22899b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, c5> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (c5) c5.class.newInstance().a((lh) obj);
                }
            }

            public j(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22899b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22899b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof j) && Intrinsics.a(this.f22899b, ((j) obj).f22899b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22899b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("GridSelection(pane=");
                a10.append(this.f22899b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class k extends g<h5> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22900b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, h5> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (h5) h5.class.newInstance().a((lh) obj);
                }
            }

            public k(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22900b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22900b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof k) && Intrinsics.a(this.f22900b, ((k) obj).f22900b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22900b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("HeadlessOAuth(pane=");
                a10.append(this.f22900b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class l extends g<p9> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22901b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, p9> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (p9) p9.class.newInstance().a((lh) obj);
                }
            }

            public l(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22901b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22901b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof l) && Intrinsics.a(this.f22901b, ((l) obj).f22901b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22901b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("OAuth(pane=");
                a10.append(this.f22901b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class m extends g<x9> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22902b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, x9> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (x9) x9.class.newInstance().a((lh) obj);
                }
            }

            public m(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22902b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22902b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof m) && Intrinsics.a(this.f22902b, ((m) obj).f22902b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22902b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("OrderedList(pane=");
                a10.append(this.f22902b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class n extends g<te> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22903b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, te> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (te) te.class.newInstance().a((lh) obj);
                }
            }

            public n(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22903b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22903b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof n) && Intrinsics.a(this.f22903b, ((n) obj).f22903b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22903b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("SearchAndSelect(pane=");
                a10.append(this.f22903b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class o extends g<wf> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22904b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, wf> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (wf) wf.class.newInstance().a((lh) obj);
                }
            }

            public o(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22904b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22904b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof o) && Intrinsics.a(this.f22904b, ((o) obj).f22904b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22904b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("UserInput(pane=");
                a10.append(this.f22904b);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class p extends g<dg> {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final lh f22905b;

            public /* synthetic */ class a extends kotlin.jvm.internal.p implements Function1<lh, dg> {
                public a(Object obj) {
                    super(1, obj, jh.class, "createWorkflowPaneFragment", "createWorkflowPaneFragment(Lcom/plaid/internal/workflow/model/WorkflowPaneId;)Lcom/plaid/internal/workflow/panes/WorkflowPaneFragment;", 0);
                }

                public Object invoke(Object obj) {
                    jh jhVar = (jh) this.receiver;
                    fh.a aVar = fh.f22167d;
                    return (dg) dg.class.newInstance().a((lh) obj);
                }
            }

            public p(@NotNull lh lhVar) {
                super(new a(jh.f22598a), (DefaultConstructorMarker) null);
                this.f22905b = lhVar;
            }

            @NotNull
            public lh a() {
                return this.f22905b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof p) && Intrinsics.a(this.f22905b, ((p) obj).f22905b)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f22905b.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("UserSelection(pane=");
                a10.append(this.f22905b);
                a10.append(')');
                return a10.toString();
            }
        }

        public g(Function1<? super lh, ? extends F> function1) {
            super((DefaultConstructorMarker) null);
            this.f22889a = function1;
        }

        public /* synthetic */ g(Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
            this(function1);
        }

        @NotNull
        public abstract lh a();
    }

    public static final class h extends n4 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final LinkSuccess f22906a;

        public h(@NotNull LinkSuccess linkSuccess) {
            super((DefaultConstructorMarker) null);
            this.f22906a = linkSuccess;
        }
    }

    public static final class i extends n4 {
        public i(@NotNull String str, @NotNull String str2) {
            super((DefaultConstructorMarker) null);
        }
    }

    public n4() {
    }

    public /* synthetic */ n4(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
