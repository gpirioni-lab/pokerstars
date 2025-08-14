package com.plaid.internal;

import android.text.Editable;
import android.text.TextWatcher;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane;

public final class ue implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ te f23394a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering f23395b;

    public ue(te teVar, SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering rendering) {
        this.f23394a = teVar;
        this.f23395b = rendering;
    }

    public void afterTextChanged(Editable editable) {
        String str;
        te teVar = this.f23394a;
        m2 searchBehavior = this.f23395b.getSearchBehavior();
        if (editable == null) {
            str = null;
        } else {
            str = editable.toString();
        }
        if (!te.a(teVar, searchBehavior, str)) {
            this.f23394a.f23334f.a(this.f23395b.getInitialItemsList());
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
