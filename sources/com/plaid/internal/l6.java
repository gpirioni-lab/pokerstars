package com.plaid.internal;

import aj.b;
import aj.d;
import com.plaid.internal.workflow.persistence.database.WorkflowDatabase;
import qk.a;

public final class l6 implements b<za> {

    /* renamed from: a  reason: collision with root package name */
    public final a6 f22680a;

    /* renamed from: b  reason: collision with root package name */
    public final a<WorkflowDatabase> f22681b;

    public l6(a6 a6Var, a<WorkflowDatabase> aVar) {
        this.f22680a = a6Var;
        this.f22681b = aVar;
    }

    public Object get() {
        this.f22680a.getClass();
        return (za) d.e(new m4(this.f22681b.get(), new j9()));
    }
}
