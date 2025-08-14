package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.c1;
import ln.i;
import ln.k2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.panes.WorkflowPaneFragment$openPlaidModal$1", f = "WorkflowPaneFragment.kt", l = {198}, m = "invokeSuspend")
public final class hh extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f22313a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ fh<nh> f22314b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Common$Modal f22315c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f22316d;

    @f(c = "com.plaid.internal.workflow.panes.WorkflowPaneFragment$openPlaidModal$1$1", f = "WorkflowPaneFragment.kt", l = {201}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22317a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ fh<nh> f22318b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Common$Modal f22319c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f22320d;

        /* renamed from: com.plaid.internal.hh$a$a  reason: collision with other inner class name */
        public static final class C0329a extends t implements Function1<vc, Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ fh<nh> f22321a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ Common$Modal f22322b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ Function0<Unit> f22323c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0329a(fh<nh> fhVar, Common$Modal common$Modal, Function0<Unit> function0) {
                super(1);
                this.f22321a = fhVar;
                this.f22322b = common$Modal;
                this.f22323c = function0;
            }

            public Object invoke(Object obj) {
                vc vcVar = (vc) obj;
                this.f22321a.a(this.f22322b.getButton(), this.f22323c, (Function1<? super String, Unit>) null);
                return Unit.f39065a;
            }
        }

        public static final class b extends t implements Function1<vc, Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ fh<nh> f22324a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ Common$Modal f22325b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ Function0<Unit> f22326c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(fh<nh> fhVar, Common$Modal common$Modal, Function0<Unit> function0) {
                super(1);
                this.f22324a = fhVar;
                this.f22325b = common$Modal;
                this.f22326c = function0;
            }

            public Object invoke(Object obj) {
                vc vcVar = (vc) obj;
                this.f22324a.a(this.f22325b.getSecondaryButton(), this.f22326c, (Function1<? super String, Unit>) null);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(fh<nh> fhVar, Common$Modal common$Modal, Function0<Unit> function0, d<? super a> dVar) {
            super(2, dVar);
            this.f22318b = fhVar;
            this.f22319c = common$Modal;
            this.f22320d = function0;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f22318b, this.f22319c, this.f22320d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22318b, this.f22319c, this.f22320d, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x0047  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0049  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x006a  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x006c  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x0094  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0096  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00da  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r12.f22317a
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L_0x0018
                if (r1 != r2) goto L_0x0010
                sk.u.b(r13)
                goto L_0x0038
            L_0x0010:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L_0x0018:
                sk.u.b(r13)
                com.plaid.internal.fh<com.plaid.internal.nh> r13 = r12.f22318b
                android.content.Context r13 = r13.getContext()
                if (r13 == 0) goto L_0x003c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal r13 = r12.f22319c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance r13 = r13.getImage()
                com.plaid.internal.fh<com.plaid.internal.nh> r1 = r12.f22318b
                android.content.Context r1 = r1.requireContext()
                r12.f22317a = r2
                java.lang.Object r13 = com.plaid.internal.me.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance) r13, (android.content.Context) r1, (kotlin.coroutines.d<? super android.graphics.drawable.Drawable>) r12)
                if (r13 != r0) goto L_0x0038
                return r0
            L_0x0038:
                android.graphics.drawable.Drawable r13 = (android.graphics.drawable.Drawable) r13
                r5 = r13
                goto L_0x003d
            L_0x003c:
                r5 = r3
            L_0x003d:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal r13 = r12.f22319c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r13 = r13.getTitle()
                r0 = 4
                r1 = 0
                if (r13 != 0) goto L_0x0049
                r6 = r3
                goto L_0x0062
            L_0x0049:
                com.plaid.internal.fh<com.plaid.internal.nh> r2 = r12.f22318b
                android.content.res.Resources r2 = r2.getResources()
                com.plaid.internal.fh<com.plaid.internal.nh> r4 = r12.f22318b
                android.content.Context r4 = r4.getContext()
                if (r4 != 0) goto L_0x0059
                r4 = r3
                goto L_0x005d
            L_0x0059:
                java.lang.String r4 = r4.getPackageName()
            L_0x005d:
                java.lang.String r13 = com.plaid.internal.g9.a(r13, r2, r4, r1, r0)
                r6 = r13
            L_0x0062:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal r13 = r12.f22319c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r13 = r13.getContent()
                if (r13 != 0) goto L_0x006c
                r7 = r3
                goto L_0x0085
            L_0x006c:
                com.plaid.internal.fh<com.plaid.internal.nh> r2 = r12.f22318b
                android.content.res.Resources r2 = r2.getResources()
                com.plaid.internal.fh<com.plaid.internal.nh> r4 = r12.f22318b
                android.content.Context r4 = r4.getContext()
                if (r4 != 0) goto L_0x007c
                r4 = r3
                goto L_0x0080
            L_0x007c:
                java.lang.String r4 = r4.getPackageName()
            L_0x0080:
                java.lang.String r13 = com.plaid.internal.g9.a(r13, r2, r4, r1, r0)
                r7 = r13
            L_0x0085:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal r13 = r12.f22319c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent r13 = r13.getButton()
                if (r13 != 0) goto L_0x008e
                goto L_0x0094
            L_0x008e:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r13 = r13.getTitle()
                if (r13 != 0) goto L_0x0096
            L_0x0094:
                r8 = r3
                goto L_0x00af
            L_0x0096:
                com.plaid.internal.fh<com.plaid.internal.nh> r2 = r12.f22318b
                android.content.res.Resources r2 = r2.getResources()
                com.plaid.internal.fh<com.plaid.internal.nh> r4 = r12.f22318b
                android.content.Context r4 = r4.getContext()
                if (r4 != 0) goto L_0x00a6
                r4 = r3
                goto L_0x00aa
            L_0x00a6:
                java.lang.String r4 = r4.getPackageName()
            L_0x00aa:
                java.lang.String r13 = com.plaid.internal.g9.a(r13, r2, r4, r1, r0)
                r8 = r13
            L_0x00af:
                com.plaid.internal.hh$a$a r9 = new com.plaid.internal.hh$a$a
                com.plaid.internal.fh<com.plaid.internal.nh> r13 = r12.f22318b
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal r2 = r12.f22319c
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r12.f22320d
                r9.<init>(r13, r2, r4)
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal r13 = r12.f22319c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent r13 = r13.getSecondaryButton()
                if (r13 != 0) goto L_0x00c3
                goto L_0x00c9
            L_0x00c3:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r13 = r13.getTitle()
                if (r13 != 0) goto L_0x00cb
            L_0x00c9:
                r10 = r3
                goto L_0x00e3
            L_0x00cb:
                com.plaid.internal.fh<com.plaid.internal.nh> r2 = r12.f22318b
                android.content.res.Resources r2 = r2.getResources()
                com.plaid.internal.fh<com.plaid.internal.nh> r4 = r12.f22318b
                android.content.Context r4 = r4.getContext()
                if (r4 != 0) goto L_0x00da
                goto L_0x00de
            L_0x00da:
                java.lang.String r3 = r4.getPackageName()
            L_0x00de:
                java.lang.String r3 = com.plaid.internal.g9.a(r13, r2, r3, r1, r0)
                goto L_0x00c9
            L_0x00e3:
                com.plaid.internal.hh$a$b r11 = new com.plaid.internal.hh$a$b
                com.plaid.internal.fh<com.plaid.internal.nh> r13 = r12.f22318b
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal r0 = r12.f22319c
                kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r12.f22320d
                r11.<init>(r13, r0, r1)
                com.plaid.internal.vc$a r13 = new com.plaid.internal.vc$a
                r4 = r13
                r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                com.plaid.internal.vc r0 = new com.plaid.internal.vc
                r0.<init>(r13)
                com.plaid.internal.fh<com.plaid.internal.nh> r13 = r12.f22318b
                androidx.fragment.app.FragmentManager r13 = r13.getChildFragmentManager()
                java.lang.String r1 = "PlaidModal"
                r0.show((androidx.fragment.app.FragmentManager) r13, (java.lang.String) r1)
                kotlin.Unit r13 = kotlin.Unit.f39065a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.hh.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public hh(fh<nh> fhVar, Common$Modal common$Modal, Function0<Unit> function0, d<? super hh> dVar) {
        super(2, dVar);
        this.f22314b = fhVar;
        this.f22315c = common$Modal;
        this.f22316d = function0;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new hh(this.f22314b, this.f22315c, this.f22316d, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new hh(this.f22314b, this.f22315c, this.f22316d, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f22313a;
        if (i10 == 0) {
            u.b(obj);
            k2 c10 = c1.c();
            a aVar = new a(this.f22314b, this.f22315c, this.f22316d, (d<? super a>) null);
            this.f22313a = 1;
            if (i.g(c10, aVar, this) == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f39065a;
    }
}
