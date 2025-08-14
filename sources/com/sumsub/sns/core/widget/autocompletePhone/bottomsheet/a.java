package com.sumsub.sns.core.widget.autocompletePhone.bottomsheet;

import com.sumsub.sns.core.widget.autocompletePhone.bottomsheet.SNSPickerDialog;
import java.util.Comparator;

public final /* synthetic */ class a implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSPickerDialog.ItemAdapter f34813a;

    public /* synthetic */ a(SNSPickerDialog.ItemAdapter itemAdapter) {
        this.f34813a = itemAdapter;
    }

    public final int compare(Object obj, Object obj2) {
        return SNSPickerDialog.ItemAdapter.m60itemComparator$lambda0(this.f34813a, (SNSPickerDialog.Item) obj, (SNSPickerDialog.Item) obj2);
    }
}
