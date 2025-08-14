package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.m;

public class n extends m {
    public n() {
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        return new m(getContext(), getTheme());
    }

    public void setupDialog(@NonNull Dialog dialog, int i10) {
        if (dialog instanceof m) {
            m mVar = (m) dialog;
            if (!(i10 == 1 || i10 == 2)) {
                if (i10 == 3) {
                    dialog.getWindow().addFlags(24);
                } else {
                    return;
                }
            }
            mVar.supportRequestWindowFeature(1);
            return;
        }
        super.setupDialog(dialog, i10);
    }

    public n(int i10) {
        super(i10);
    }
}
