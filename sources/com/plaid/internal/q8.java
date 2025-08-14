package com.plaid.internal;

import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest;
import com.plaid.internal.workflow.persistence.database.WorkflowDatabase;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class q8 implements r8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final zg f23166a;

    @f(c = "com.plaid.internal.workflow.persistence.LinkWorkflowAnalyticsDatabaseBackedStore", f = "LinkWorkflowAnalyticsDatabaseBackedStore.kt", l = {25}, m = "retrieveAllEvents")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f23167a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ q8 f23168b;

        /* renamed from: c  reason: collision with root package name */
        public int f23169c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(q8 q8Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f23168b = q8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23167a = obj;
            this.f23169c |= Integer.MIN_VALUE;
            return this.f23168b.a(this);
        }
    }

    public q8(@NotNull WorkflowDatabase workflowDatabase) {
        this.f23166a = workflowDatabase.c();
    }

    public Object a(@NotNull Workflow$LinkWorkflowEventRequest.Event event, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = this.f23166a.a(event.getWorkflowSessionId(), String.valueOf(event.hashCode()), event.toByteArray(), dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0056 A[LOOP:0: B:16:0x0050->B:18:0x0056, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.util.Collection<com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.q8.a
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.q8$a r0 = (com.plaid.internal.q8.a) r0
            int r1 = r0.f23169c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23169c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.q8$a r0 = new com.plaid.internal.q8$a
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f23167a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23169c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r5)
            goto L_0x003f
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            sk.u.b(r5)
            com.plaid.internal.zg r5 = r4.f23166a
            r0.f23169c = r3
            java.lang.Object r5 = r5.a(r0)
            if (r5 != r1) goto L_0x003f
            return r1
        L_0x003f:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.s.u(r5, r1)
            r0.<init>(r1)
            java.util.Iterator r5 = r5.iterator()
        L_0x0050:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x0066
            java.lang.Object r1 = r5.next()
            com.plaid.internal.bh r1 = (com.plaid.internal.bh) r1
            byte[] r1 = r1.f21561c
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event r1 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event.parseFrom((byte[]) r1)
            r0.add(r1)
            goto L_0x0050
        L_0x0066:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.q8.a(kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull Collection<Workflow$LinkWorkflowEventRequest.Event> collection, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        ArrayList arrayList = new ArrayList(s.u(collection, 10));
        for (Workflow$LinkWorkflowEventRequest.Event event : collection) {
            arrayList.add(new bh(event.getWorkflowSessionId(), String.valueOf(event.hashCode()), event.toByteArray()));
        }
        Object a10 = this.f23166a.a(arrayList, dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
