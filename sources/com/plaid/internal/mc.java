package com.plaid.internal;

import android.view.View;
import androidx.annotation.NonNull;
import com.plaid.internal.core.ui_components.PlaidListItemInstitution;
import j3.a;

public final class mc implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final PlaidListItemInstitution f22856a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final PlaidListItemInstitution f22857b;

    public mc(@NonNull PlaidListItemInstitution plaidListItemInstitution, @NonNull PlaidListItemInstitution plaidListItemInstitution2) {
        this.f22856a = plaidListItemInstitution;
        this.f22857b = plaidListItemInstitution2;
    }

    @NonNull
    public PlaidListItemInstitution a() {
        return this.f22856a;
    }

    @NonNull
    public View getRoot() {
        return this.f22856a;
    }
}
