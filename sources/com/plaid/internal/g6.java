package com.plaid.internal;

import aj.b;
import aj.d;
import com.plaid.internal.workflow.persistence.database.WorkflowDatabase;
import qk.a;

public final class g6 implements b<r8> {

    /* renamed from: a  reason: collision with root package name */
    public final a6 f22205a;

    /* renamed from: b  reason: collision with root package name */
    public final a<WorkflowDatabase> f22206b;

    public g6(a6 a6Var, a<WorkflowDatabase> aVar) {
        this.f22205a = a6Var;
        this.f22206b = aVar;
    }

    public Object get() {
        this.f22205a.getClass();
        return (r8) d.e(new q8(this.f22206b.get()));
    }
}
