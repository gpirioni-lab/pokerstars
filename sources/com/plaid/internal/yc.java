package com.plaid.internal;

import aj.b;
import aj.d;
import android.app.Application;
import androidx.room.l0;
import com.plaid.internal.workflow.persistence.database.WorkflowDatabase;
import qk.a;

public final class yc implements b<WorkflowDatabase> {

    /* renamed from: a  reason: collision with root package name */
    public final wc f23658a;

    /* renamed from: b  reason: collision with root package name */
    public final a<Application> f23659b;

    public yc(wc wcVar, a<Application> aVar) {
        this.f23658a = wcVar;
        this.f23659b = aVar;
    }

    public Object get() {
        this.f23658a.getClass();
        return (WorkflowDatabase) d.e(l0.a(this.f23659b.get(), WorkflowDatabase.class, "plaid_workflow_database").e().d());
    }
}
