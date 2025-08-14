package we;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class h1 implements TextWatcher {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final EditText f28678a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function0<String> f28679b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f28680c;

    public h1(@NotNull EditText editText, @NotNull Function0<String> function0) {
        this.f28678a = editText;
        this.f28679b = function0;
    }

    private final String a(CharSequence charSequence) {
        String obj = charSequence.toString();
        String invoke = this.f28679b.invoke();
        if (invoke == null) {
            return obj;
        }
        String p10 = i1.f28685a.p(obj, invoke);
        boolean z10 = false;
        if (!r.R(obj, invoke, false, 2, (Object) null)) {
            obj = invoke + p10;
        }
        if (this.f28678a.isFocused()) {
            return obj;
        }
        if (p10.length() == 0) {
            z10 = true;
        }
        if (z10) {
            return "";
        }
        return obj;
    }

    public void afterTextChanged(@NotNull Editable editable) {
    }

    public abstract void b(@NotNull String str);

    public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
    }

    public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f28680c) {
            this.f28680c = false;
            return;
        }
        this.f28680c = true;
        String a10 = a(charSequence);
        if (!Intrinsics.a(charSequence, a10)) {
            this.f28678a.setTextKeepState(a10);
            b(a10);
        }
    }
}
