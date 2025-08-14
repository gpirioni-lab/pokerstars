package com.urbanairship.util;

import android.content.Context;
import android.os.Build;
import android.widget.TextView;
import androidx.annotation.NonNull;

public final class ViewUtils {
    public static void applyTextStyle(@NonNull Context context, @NonNull TextView textView, int i10) {
        if (i10 == 0) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i10);
        } else {
            textView.setTextAppearance(context, i10);
        }
    }
}
