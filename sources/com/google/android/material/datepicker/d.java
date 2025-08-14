package com.google.android.material.datepicker;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.internal.ViewUtils;

public final /* synthetic */ class d<S> {
    public static /* synthetic */ void a(EditText[] editTextArr, View view, boolean z10) {
        int length = editTextArr.length;
        int i10 = 0;
        while (i10 < length) {
            if (!editTextArr[i10].hasFocus()) {
                i10++;
            } else {
                return;
            }
        }
        ViewUtils.hideKeyboard(view);
    }

    public static void b(@NonNull EditText... editTextArr) {
        if (editTextArr.length != 0) {
            c cVar = new c(editTextArr);
            for (EditText onFocusChangeListener : editTextArr) {
                onFocusChangeListener.setOnFocusChangeListener(cVar);
            }
            ViewUtils.requestFocusAndShowKeyboard(editTextArr[0]);
        }
    }
}
