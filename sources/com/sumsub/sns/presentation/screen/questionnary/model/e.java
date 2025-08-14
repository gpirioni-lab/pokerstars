package com.sumsub.sns.presentation.screen.questionnary.model;

import android.os.Bundle;
import androidx.lifecycle.a;
import androidx.lifecycle.n0;
import androidx.lifecycle.u0;
import b3.d;
import com.sumsub.sns.core.data.source.applicant.remote.r;
import com.sumsub.sns.core.data.source.applicant.remote.t;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.presentation.form.model.CountriesData;
import com.sumsub.sns.domain.h;
import com.sumsub.sns.domain.i;
import com.sumsub.sns.domain.m;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/presentation/screen/questionnary/model/e;", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/u0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/n0;", "state", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/n0;)Landroidx/lifecycle/u0;", "Lcom/sumsub/sns/core/a;", "a", "Lcom/sumsub/sns/core/a;", "serviceLocator", "Landroid/os/Bundle;", "b", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "args", "Lb3/d;", "owner", "<init>", "(Lb3/d;Lcom/sumsub/sns/core/a;Landroid/os/Bundle;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class e extends a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.a f36062a;

    /* renamed from: b  reason: collision with root package name */
    private final Bundle f36063b;

    public e(@NotNull d dVar, @NotNull com.sumsub.sns.core.a aVar, Bundle bundle) {
        super(dVar, bundle);
        this.f36062a = aVar;
        this.f36063b = bundle;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public <T extends u0> T create(@NotNull String str, @NotNull Class<T> cls, @NotNull n0 n0Var) {
        r rVar;
        t tVar;
        CountriesData countriesData;
        h hVar = new h(this.f36062a);
        i iVar = new i(this.f36062a.e());
        com.sumsub.sns.core.data.source.common.a k10 = this.f36062a.k();
        b m10 = this.f36062a.m();
        com.sumsub.sns.core.domain.a aVar = new com.sumsub.sns.core.domain.a(this.f36062a.k(), this.f36062a.m());
        m mVar = new m(this.f36062a);
        com.sumsub.sns.domain.d dVar = new com.sumsub.sns.domain.d(this.f36062a.m(), this.f36062a.k(), this.f36062a.e());
        Bundle bundle = this.f36063b;
        if (bundle != null) {
            rVar = (r) bundle.getParcelable("QUESTIONNAIRE");
        } else {
            rVar = null;
        }
        Bundle bundle2 = this.f36063b;
        if (bundle2 != null) {
            tVar = (t) bundle2.getParcelable("QUESTIONNAIRE_SUMMARY");
        } else {
            tVar = null;
        }
        Bundle bundle3 = this.f36063b;
        if (bundle3 != null) {
            countriesData = (CountriesData) bundle3.getParcelable("COUNTRIES_DATA");
        } else {
            countriesData = null;
        }
        return new d(n0Var, hVar, iVar, mVar, dVar, k10, m10, aVar, rVar, tVar, countriesData);
    }
}
