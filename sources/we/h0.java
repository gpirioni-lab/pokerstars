package we;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.util.LinkedList;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public final class h0 implements TextWatcher {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final EditText f28675a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f28676b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f28677c;

    public h0(@NotNull EditText editText, @NotNull String str) {
        this.f28675a = editText;
        this.f28676b = str;
    }

    private final String a(int i10, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        LinkedList linkedList = (LinkedList) z.Q0(u.E1(new Regex("\\s+").replace(this.f28675a.getText().toString().substring(0, i10), "")), new LinkedList());
        String str = this.f28676b;
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (CharsKt__CharJVMKt.b(charAt)) {
                if (linkedList.isEmpty() && z10) {
                    break;
                }
                sb2.append(charAt);
            } else if (linkedList.isEmpty()) {
                break;
            } else {
                sb2.append(((Character) linkedList.pop()).charValue());
            }
        }
        return sb2.toString();
    }

    public void afterTextChanged(@NotNull Editable editable) {
    }

    public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
    }

    public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
        boolean z10 = false;
        if (this.f28677c) {
            this.f28677c = false;
            return;
        }
        this.f28677c = true;
        int i13 = i10 + i12;
        if (i11 != 0) {
            z10 = true;
        }
        String a10 = a(i13, z10);
        this.f28675a.setText(a10);
        this.f28675a.setSelection(a10.length());
    }
}
