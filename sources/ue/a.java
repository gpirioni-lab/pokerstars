package ue;

import android.text.Editable;
import android.text.TextWatcher;
import org.jetbrains.annotations.NotNull;

public abstract class a implements TextWatcher {
    public abstract void a(@NotNull String str);

    public final void afterTextChanged(@NotNull Editable editable) {
        a(editable.toString());
    }

    public final void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
    }

    public final void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
    }
}
