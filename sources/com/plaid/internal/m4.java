package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.workflow.persistence.database.WorkflowDatabase;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class m4 implements za {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final k1<String, Pane$PaneRendering> f22803a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final ua f22804b;

    @f(c = "com.plaid.internal.workflow.persistence.DatabaseBackedPaneStore", f = "DatabaseBackedPaneStore.kt", l = {19}, m = "getPane")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22805a;

        /* renamed from: b  reason: collision with root package name */
        public Object f22806b;

        /* renamed from: c  reason: collision with root package name */
        public /* synthetic */ Object f22807c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ m4 f22808d;

        /* renamed from: e  reason: collision with root package name */
        public int f22809e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(m4 m4Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f22808d = m4Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22807c = obj;
            this.f22809e |= Integer.MIN_VALUE;
            return this.f22808d.a((lh) null, this);
        }
    }

    public m4(@NotNull WorkflowDatabase workflowDatabase, @NotNull k1<String, Pane$PaneRendering> k1Var) {
        this.f22803a = k1Var;
        this.f22804b = workflowDatabase.b();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.plaid.internal.lh r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.plaid.internal.m4.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.plaid.internal.m4$a r0 = (com.plaid.internal.m4.a) r0
            int r1 = r0.f22809e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22809e = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.m4$a r0 = new com.plaid.internal.m4$a
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f22807c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22809e
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r6 = r0.f22806b
            com.plaid.internal.lh r6 = (com.plaid.internal.lh) r6
            java.lang.Object r0 = r0.f22805a
            com.plaid.internal.m4 r0 = (com.plaid.internal.m4) r0
            sk.u.b(r7)
            goto L_0x005e
        L_0x0031:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0039:
            sk.u.b(r7)
            com.plaid.internal.k1<java.lang.String, com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering> r7 = r5.f22803a
            java.lang.String r2 = r6.a()
            java.lang.Object r7 = r7.a(r2)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r7 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r7
            if (r7 != 0) goto L_0x006e
            com.plaid.internal.ua r7 = r5.f22804b
            java.lang.String r2 = r6.f22774a
            java.lang.String r4 = r6.f22775b
            r0.f22805a = r5
            r0.f22806b = r6
            r0.f22809e = r3
            java.lang.Object r7 = r7.a(r2, r4, r0)
            if (r7 != r1) goto L_0x005d
            return r1
        L_0x005d:
            r0 = r5
        L_0x005e:
            com.plaid.internal.wa r7 = (com.plaid.internal.wa) r7
            if (r7 != 0) goto L_0x0063
            goto L_0x0067
        L_0x0063:
            byte[] r7 = r7.f23535c
            if (r7 != 0) goto L_0x0069
        L_0x0067:
            r7 = 0
            goto L_0x006f
        L_0x0069:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r7 = com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering.parseFrom((byte[]) r7)
            goto L_0x006f
        L_0x006e:
            r0 = r5
        L_0x006f:
            if (r7 != 0) goto L_0x0072
            goto L_0x007b
        L_0x0072:
            com.plaid.internal.k1<java.lang.String, com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering> r0 = r0.f22803a
            java.lang.String r6 = r6.a()
            r0.a(r6, r7)
        L_0x007b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.m4.a(com.plaid.internal.lh, kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull lh lhVar, @NotNull Pane$PaneRendering pane$PaneRendering, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        this.f22803a.a(lhVar.a(), pane$PaneRendering);
        Object a10 = this.f22804b.a(lhVar.f22774a, lhVar.f22775b, pane$PaneRendering.toByteArray(), dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
