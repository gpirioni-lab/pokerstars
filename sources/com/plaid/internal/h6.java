package com.plaid.internal;

import aj.b;
import aj.d;
import com.plaid.internal.workflow.persistence.database.WorkflowDatabase;
import qk.a;

public final class h6 implements b<d9> {

    /* renamed from: a  reason: collision with root package name */
    public final a6 f22243a;

    /* renamed from: b  reason: collision with root package name */
    public final a<WorkflowDatabase> f22244b;

    public h6(a6 a6Var, a<WorkflowDatabase> aVar) {
        this.f22243a = a6Var;
        this.f22244b = aVar;
    }

    public Object get() {
        this.f22243a.getClass();
        return (d9) d.e(new c9(this.f22244b.get(), new j9()));
    }
}
