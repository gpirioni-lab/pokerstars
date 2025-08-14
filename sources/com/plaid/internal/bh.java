package com.plaid.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class bh {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f21559a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f21560b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f21561c;

    public bh(@NotNull String str, @NotNull String str2, @NotNull byte[] bArr) {
        this.f21559a = str;
        this.f21560b = str2;
        this.f21561c = bArr;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<bh> cls2 = bh.class;
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        if (!Intrinsics.a(cls2, cls)) {
            return false;
        }
        if (obj != null) {
            bh bhVar = (bh) obj;
            if (Intrinsics.a(this.f21559a, bhVar.f21559a) && Intrinsics.a(this.f21560b, bhVar.f21560b) && Arrays.equals(this.f21561c, bhVar.f21561c)) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.plaid.internal.workflow.persistence.database.model.WorkflowAnalyticsEntity");
    }

    public int hashCode() {
        return Arrays.hashCode(this.f21561c) + b0.a(this.f21560b, this.f21559a.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("WorkflowAnalyticsEntity(workflowId=");
        a10.append(this.f21559a);
        a10.append(", id=");
        a10.append(this.f21560b);
        a10.append(", model=");
        a10.append(Arrays.toString(this.f21561c));
        a10.append(')');
        return a10.toString();
    }
}
