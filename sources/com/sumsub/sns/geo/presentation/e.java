package com.sumsub.sns.geo.presentation;

import android.os.Bundle;
import androidx.lifecycle.a;
import androidx.lifecycle.n0;
import androidx.lifecycle.u0;
import b3.d;
import com.sumsub.sns.core.SNSCoreModule;
import com.sumsub.sns.core.SNSModule;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.geo.domain.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/geo/presentation/e;", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/u0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/n0;", "handle", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/n0;)Landroidx/lifecycle/u0;", "Lcom/sumsub/sns/core/a;", "a", "Lcom/sumsub/sns/core/a;", "serviceLocator", "Lb3/d;", "owner", "Landroid/os/Bundle;", "args", "<init>", "(Lb3/d;Lcom/sumsub/sns/core/a;Landroid/os/Bundle;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class e extends a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.a f35154a;

    public e(@NotNull d dVar, @NotNull com.sumsub.sns.core.a aVar, Bundle bundle) {
        super(dVar, bundle);
        this.f35154a = aVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public <T extends u0> T create(@NotNull String str, @NotNull Class<T> cls, @NotNull n0 n0Var) {
        SNSCoreModule sNSCoreModule;
        boolean z10;
        com.sumsub.sns.core.data.source.common.a k10 = this.f35154a.k();
        b m10 = this.f35154a.m();
        com.sumsub.sns.geo.domain.b bVar = new com.sumsub.sns.geo.domain.b(this.f35154a.e(), this.f35154a.k(), this.f35154a.m(), this.f35154a.p());
        c cVar = new c(this.f35154a.e(), this.f35154a.w(), this.f35154a.k());
        SNSModule pluggedModule = b0.f33428a.getPluggedModule(SNSCoreModule.class.getName());
        if (pluggedModule instanceof SNSCoreModule) {
            sNSCoreModule = (SNSCoreModule) pluggedModule;
        } else {
            sNSCoreModule = null;
        }
        if (sNSCoreModule == null || !sNSCoreModule.isSkipGeolocationForm()) {
            z10 = false;
        } else {
            z10 = true;
        }
        return new d(n0Var, k10, m10, bVar, cVar, z10, new com.sumsub.sns.core.domain.a(this.f35154a.k(), this.f35154a.m()));
    }
}
